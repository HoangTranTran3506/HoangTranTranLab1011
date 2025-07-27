// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.snackbar.Snackbar;
public class ht4tFragment extends Fragment {
    private AdView adView;
    private int adClickCounter = 0;
    private FusedLocationProviderClient fusedLocationClient;
    private int locationPermissionDeniedCount = 0;
    private static final int MAX_PERMISSION_DENIALS = 2;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.ht4t_fragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity());
        adView = view.findViewById(R.id.hoa_adView);
        setupAdBanner();

        view.findViewById(R.id.hoa_locationButton).setOnClickListener(v -> checkLocationPermission());
    }

    private void setupAdBanner() {
        MobileAds.initialize(requireContext(), initializationStatus -> {
            // Ads SDK initialized, now load the ad
            AdRequest adRequest = new AdRequest.Builder().build();
            adView.loadAd(adRequest);
        });

        adView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                // Ad loaded callback
                Toast.makeText(getContext(), "Ad loaded successfully", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                // Ad failed to load callback
                Toast.makeText(getContext(),
                        "Ad failed to load: " + loadAdError.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAdOpened() {
                // Track ad clicks
                adClickCounter++;
                Toast.makeText(getContext(),
                        "Ad clicked " + adClickCounter + " times",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adView != null) {
            adView.resume();
        }
    }

    @Override
    public void onPause() {
        if (adView != null) {
            adView.pause();
        }
        super.onPause();
    }

    @Override
    public void onDestroy() {
        if (adView != null) {
            adView.destroy();
        }
        super.onDestroy();
    }


    private void checkLocationPermission() {
        if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            getLastLocation();
        } else {
            requestLocationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION);
        }

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestNotificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }
    }

    private final ActivityResultLauncher<String> requestLocationPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    getLastLocation();
                } else {
                    locationPermissionDeniedCount++;
                    if (locationPermissionDeniedCount > MAX_PERMISSION_DENIALS) {
                        openAppSettings();
                    } else {
                        showErrorSnackbar(getString(R.string.location_permission_denied));
                    }
                }
            });

    private final ActivityResultLauncher<String> requestNotificationPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (!isGranted) {
                    showErrorSnackbar(getString(R.string.notification_permission_denied));
                }
            });


    @SuppressLint("MissingPermission")
    private void getLastLocation() {
        fusedLocationClient.getLastLocation().addOnSuccessListener(requireActivity(), location -> {
            if (location != null) {
                showLocationSnackbar(location.getLatitude(), location.getLongitude());
                showLocationNotification(location.getLatitude(), location.getLongitude());
            } else {
                showErrorSnackbar(getString(R.string.location_not_available));
            }
        }).addOnFailureListener(e -> showErrorSnackbar(e.getMessage()));
    }

    private void showLocationSnackbar(double latitude, double longitude) {
        Snackbar snackbar = Snackbar.make(requireView(), getString(R.string.latitude4) + latitude + getString(R.string.longitude4) + longitude, Snackbar.LENGTH_INDEFINITE);
        snackbar.setAction(R.string.dismiss, v -> snackbar.dismiss());
        snackbar.show();
    }

    private void showErrorSnackbar(String message) {
        Snackbar snackbar = Snackbar.make(requireView(), getString(R.string.error1) + message, Snackbar.LENGTH_INDEFINITE);
        snackbar.setAction(R.string.dismiss, v -> snackbar.dismiss());
        snackbar.show();
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    private void showLocationNotification(double latitude, double longitude) {
        NotificationHelper.showNotification(requireContext(), getString(R.string.full_name), getString(R.string.location1) + latitude + getString(R.string.comma) + longitude);
    }
    private void openAppSettings() {
        Intent intent = new Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        intent.setData(Uri.parse(getString(R.string.package1) + requireContext().getPackageName()));
        startActivity(intent);
    }
}
