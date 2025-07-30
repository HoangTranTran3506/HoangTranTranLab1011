// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.ContactsContract;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.splashscreen.SplashScreen;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.widget.Toolbar;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TranActivity1011 extends AppCompatActivity {
    private static final int CONTACTS_PERMISSION_REQUEST = 1;
    private static final int CONTACTS_PICK_REQUEST = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // Install splash screen before super.onCreate()
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        splashScreen.setKeepOnScreenCondition(() -> true);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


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
                } else if (item.getItemId() == R.id.hoa_person) {
                    selectedFragment = new N01313506Fragment();
                } else if (item.getItemId() == R.id.hoa_settings) {
                    selectedFragment = new ht4tFragment();
                } else if (item.getItemId() == R.id.hoahtthFragment) {
                    selectedFragment = new HTNJFragment();
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.hoa_fragment_container, selectedFragment)
                            .commit();
                }
                return true;
            };

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_contacts) {
            checkContactsPermission();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void checkContactsPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.READ_CONTACTS},
                    CONTACTS_PERMISSION_REQUEST);
        } else {
            countContactsAndShowToast();
            launchContacts();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CONTACTS_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                launchContacts();
                countContactsAndShowToast();
            } else {
                Toast.makeText(this, getString(R.string.contact_permission_denied), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void launchContacts() {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(getString(R.string.content_contacts_people)));
        startActivity(intent);
    }

    private void countContactsAndShowToast() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            // Background work
            int count = getContactsCount();

            handler.post(() -> {
                // UI Thread work
                Toast.makeText(TranActivity1011.this,
                        getString(R.string.count) + count,
                        Toast.LENGTH_LONG).show();
            });
        });
    }

    private int getContactsCount() {
        int count = 0;
        Cursor cursor = null;

        try {
            cursor = getContentResolver().query(
                    ContactsContract.Contacts.CONTENT_URI,
                    null, null, null, null);

            if (cursor != null) {
                count = cursor.getCount();
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        return count;
    }
}