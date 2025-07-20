package hoangtran.tran.n01613506.ht;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.widget.Toolbar;

public class TranActivity1011 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Install splash screen before super.onCreate()
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Keep splash screen visible while we load the app
        splashScreen.setKeepOnScreenCondition(() -> true);

        // Initialize UI components
        Toolbar toolbar = findViewById(R.id.hoa_toolbar);
        setSupportActionBar(toolbar);

        BottomNavigationView bottomNav = findViewById(R.id.hoa_bottom_navigation);
        bottomNav.setOnItemSelectedListener(navListener);

        // Delay for 5 seconds before proceeding
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Load initial fragment after splash screen
            if (savedInstanceState == null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.hoa_fragment_container, new Hoa1ngFragment())
                        .commit();
            }

            // Allow splash screen to be removed
            splashScreen.setKeepOnScreenCondition(() -> false);
        }, 5000); // 5000ms = 5 seconds
    }

    private final BottomNavigationView.OnItemSelectedListener navListener =
            item -> {
                Fragment selectedFragment = null;
                if (item.getItemId() == R.id.hoa_home) {
                    selectedFragment = new Hoa1ngFragment();
                } else if (item.getItemId() == R.id.hoa_about) {
                    selectedFragment = new Tr2anFragment();
                }
                else if (item.getItemId() == R.id.hoa_person) {
                    selectedFragment = new N01613506Fragment();
                } else if (item.getItemId() == R.id.hoa_settings) {
                    selectedFragment = new ht4tFragment();
                } else if (item.getItemId() == R.id.hoahtthFragment) {
                    selectedFragment = new HTTHFragment();
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.hoa_fragment_container, selectedFragment)
                            .commit();
                }
                return true;
            };
}