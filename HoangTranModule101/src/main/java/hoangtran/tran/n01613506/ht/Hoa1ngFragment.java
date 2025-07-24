// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Toast;

import com.squareup.picasso.Picasso;

public class Hoa1ngFragment extends Fragment { private Spinner spinner;
    private ImageView imageView;
    private ProgressBar progressBar;

    private String[] IMAGES;
    private String[] IMAGE_URLS;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.hoa1ng_fragment, container, false);

        IMAGES = getResources().getStringArray(R.array.images_array);
        IMAGE_URLS = getResources().getStringArray(R.array.image_urls_array);
        spinner = rootView.findViewById(R.id.hoa_spinner);
        Button button = rootView.findViewById(R.id.hoa_button);
        imageView = rootView.findViewById(R.id.hoa_imageView);
        progressBar = rootView.findViewById(R.id.hoa_progressBar);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, IMAGES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        button.setOnClickListener(v -> {
            String selectedImage = spinner.getSelectedItem().toString();

            if (getString(R.string.select_image).equals(selectedImage)) {
                Toast.makeText(getContext(), R.string.please_select_a_valid_image, Toast.LENGTH_SHORT).show();
            } else {
                int index = java.util.Arrays.asList(IMAGES).indexOf(selectedImage);
                String url = IMAGE_URLS[index];

                progressBar.setVisibility(View.VISIBLE);
                imageView.setVisibility(View.GONE);

                Picasso.get().load(url)
                        .into(imageView, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        progressBar.postDelayed(() -> {
                            progressBar.setVisibility(View.GONE);
                            imageView.setVisibility(View.VISIBLE);
                        }, 5000);
                    }

                    @Override
                    public void onError(Exception e) {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(getContext(), getString(R.string.error_downloading_image) + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
            }
        });

        return rootView;
    }
}