package hoangtran.tran.n01613506.ht;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.Locale;

public class Tr2anFragment extends Fragment { private TextView textViewCity, textViewLat, textViewLon, textViewTemp, textViewHumidity, textViewCountry, textViewDescription;
    private Spinner spinnerCities;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "WeatherPrefs";
    private static final String UNIT_KEY = "unit_preference";
    private static final String API_KEY = "fa24a02e46917d0f953962920d1f6600";
    private final double[][] cityCoordinates = {
            {43.777702, -79.233238},  // Toronto
            {40.712776, -74.005974},  // New York
            {51.507351, -0.127758},   // London
            {35.689487, 139.691711},  // Tokyo
            {-33.868820, 151.209290}  // Sydney
    };

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.tr2an_fragment, container, false);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initializeViews(view);
        setupSharedPreferences();
        setupCitySpinner();
        setupUnitSelection(view);
    }
    private void initializeViews(View view) {
        textViewCity = view.findViewById(R.id.hoa_textView_city);
        textViewLat = view.findViewById(R.id.hoa_textView_lat);
        textViewLon = view.findViewById(R.id.hoa_textView_lon);
        textViewTemp = view.findViewById(R.id.hoa_temperature);
        textViewHumidity = view.findViewById(R.id.hoa_humidity);
        textViewCountry = view.findViewById(R.id.hoa_country);
        textViewDescription = view.findViewById(R.id.hoa_description);
        spinnerCities = view.findViewById(R.id.hoa_city_spinner);
    }
    private void setupSharedPreferences() {
        sharedPreferences = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }
    private void setupCitySpinner() {
        String[] cityNames = getResources().getStringArray(R.array.city_names);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, cityNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCities.setAdapter(adapter);

        spinnerCities.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    clearWeatherInfo();
                    Toast.makeText(requireContext(), R.string.please_select_a_valid_city, Toast.LENGTH_SHORT).show();
                } else {
                    textViewCity.setText(getString(R.string.selected_city, cityNames[position]));
                    fetchWeatherData(cityCoordinates[position - 1][0], cityCoordinates[position - 1][1]);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                textViewCity.setText(R.string.no_city_selected);
            }
        });
    }

    private void setupUnitSelection(View view) {
        RadioGroup radioGroup = view.findViewById(R.id.hoa_temperature_unit_group);
        RadioButton radioCelsius = view.findViewById(R.id.hoa_radio_celsius);
        RadioButton radioFahrenheit = view.findViewById(R.id.hoa_radio_fahrenheit);
        String savedUnit = sharedPreferences.getString(UNIT_KEY, getString(R.string.celsius1));
        if (savedUnit.equals(getString(R.string.celsius1))) {
            radioCelsius.setChecked(true);
        } else {
            radioFahrenheit.setChecked(true);
        }

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String unit = (checkedId == R.id.hoa_radio_celsius) ? getString(R.string.celsius1) : getString(R.string.fahrenheit1);
            sharedPreferences.edit().putString(UNIT_KEY, unit).apply();

            int position = spinnerCities.getSelectedItemPosition();
            if (position > 0) {
                fetchWeatherData(cityCoordinates[position - 1][0], cityCoordinates[position - 1][1]);
            }
        });
    }

    private void clearWeatherInfo() {
        textViewTemp.setText(getString(R.string.temperature));
        textViewLon.setText(getString(R.string.lon));
        textViewLat.setText(getString(R.string.latitude));
        textViewHumidity.setText(getString(R.string.humidity));
        textViewCountry.setText(getString(R.string.country));
        textViewDescription.setText(getString(R.string.description));
    }

    private void fetchWeatherData(double lat, double lon) {
        String unit = sharedPreferences.getString(UNIT_KEY, getString(R.string.celsius1));
        String url = getString(R.string.link) + lat + getString(R.string.lon1) + lon + getString(R.string.appid) + API_KEY + getString(R.string.units) + unit;

        RequestQueue queue = Volley.newRequestQueue(requireContext());
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> parseWeatherData(response, unit),
                error -> Toast.makeText(requireContext(), getString(R.string.error) + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }

    private void parseWeatherData(JSONObject response, String unit) {
        try {
            JSONObject coord = response.getJSONObject(getString(R.string.coord));
            JSONObject sys = response.getJSONObject(getString(R.string.sys));
            JSONObject main = response.getJSONObject(getString(R.string.main));
            String country = sys.getString(getString(R.string.country2));
            double lat = coord.getDouble(getString(R.string.lat1));
            double lon = coord.getDouble(getString(R.string.lon3));
            int humidity = main.getInt(getString(R.string.humidity2));
            double temp = main.getDouble(getString(R.string.temp));
            String description = response.getJSONArray(getString(R.string.weather)).getJSONObject(0).getString(getString(R.string.description2));

            textViewLat.setText(getString(R.string.latitude1, lat));
            textViewLon.setText(getString(R.string.lon2, lon));
            textViewCountry.setText(getString(R.string.country1, country));
            textViewHumidity.setText(getString(R.string.humidity1, humidity, getString(R.string.percentage)));
            textViewDescription.setText(getString(R.string.description1, description));

            String tempUnit = unit.equals(getString(R.string.celsius1)) ? getString(R.string.c) : getString(R.string.f);
            textViewTemp.setText(String.format(Locale.getDefault(), getString(R.string.temperature_1f_s), temp, tempUnit));

        } catch (JSONException e) {
            Log.e(getString(R.string.app_name), getString(R.string.error_parsing_weather_data), e);
            Toast.makeText(requireContext(), R.string.error_parsing_data, Toast.LENGTH_SHORT).show();
        }
    }
}
