package com.arnaud.onyx;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;

public class SlaveActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private View punishmentBanner;
    private FirebaseFirestore db;
    private String userId;
    private String currentStatus = "NORMAL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slave);

        bottomNav = findViewById(R.id.bottom_navigation);
        punishmentBanner = findViewById(R.id.punishment_banner);
        db = FirebaseFirestore.getInstance();

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            userId = FirebaseAuth.getInstance().getCurrentUser().getEmail();
            listenToUserStatus();
        }

        bottomNav.setOnItemSelectedListener(item -> {
            if ("CODE_BLANC".equals(currentStatus)) return false;
            
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (id == R.id.nav_tasks) {
                selectedFragment = new TasksFragment();
            } else if (id == R.id.nav_agenda) {
                selectedFragment = new AgendaFragment();
            } else if (id == R.id.nav_shop) {
                if ("PUNI".equals(currentStatus)) {
                    showShopBlockedMessage();
                    return false;
                }
                selectedFragment = new ShopFragment();
            } else if (id == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        }
    }

    private void showShopBlockedMessage() {
        android.widget.Toast.makeText(this, "MAGASIN BLOQUÉ EN MODE PUNI", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void listenToUserStatus() {
        db.collection("users").document(userId)
                .addSnapshotListener(new EventListener<DocumentSnapshot>() {
                    @Override
                    public void onEvent(@Nullable DocumentSnapshot snapshot, @Nullable FirebaseFirestoreException e) {
                        if (e != null || snapshot == null || !snapshot.exists()) return;

                        String status = snapshot.getString("status");
                        if (status == null) status = "NORMAL";
                        
                        if (!status.equals(currentStatus)) {
                            currentStatus = status;
                            applyStatusTheme(status);
                        }
                    }
                });
    }

    private void applyStatusTheme(String status) {
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);

        switch (status) {
            case "PUNI":
                punishmentBanner.setVisibility(View.VISIBLE);
                bottomNav.setVisibility(View.VISIBLE);
                bottomNav.getMenu().findItem(R.id.nav_shop).setEnabled(false);
                window.setStatusBarColor(ContextCompat.getColor(this, R.color.punish_red_dark));
                if (bottomNav.getSelectedItemId() == R.id.nav_shop) {
                    bottomNav.setSelectedItemId(R.id.nav_home);
                }
                break;

            case "CODE_BLANC":
                punishmentBanner.setVisibility(View.GONE);
                bottomNav.setVisibility(View.GONE);
                window.setStatusBarColor(ContextCompat.getColor(this, R.color.safety_white));
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new SafetyFragment())
                        .commit();
                break;

            default: // NORMAL
                punishmentBanner.setVisibility(View.GONE);
                bottomNav.setVisibility(View.VISIBLE);
                bottomNav.getMenu().findItem(R.id.nav_shop).setEnabled(true);
                window.setStatusBarColor(ContextCompat.getColor(this, R.color.onyx_black));
                // Si on sort du code blanc, on recharge le home
                if (getSupportFragmentManager().findFragmentById(R.id.fragment_container) instanceof SafetyFragment) {
                    bottomNav.setSelectedItemId(R.id.nav_home);
                }
                break;
        }
    }
}