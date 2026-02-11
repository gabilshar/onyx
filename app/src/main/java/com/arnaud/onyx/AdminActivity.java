package com.arnaud.onyx;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.badge.BadgeDrawable;
import com.google.firebase.firestore.FirebaseFirestore;

public class AdminActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        db = FirebaseFirestore.getInstance();
        bottomNav = findViewById(R.id.bottom_navigation_admin);

        setupBadge();

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_admin_dash) selectedFragment = new AdminDashboardFragment();
            else if (id == R.id.nav_admin_val) selectedFragment = new ValidationFragment();
            else if (id == R.id.nav_admin_agenda) selectedFragment = new AgendaFragment();
            else if (id == R.id.nav_admin_punishments) selectedFragment = new PunishmentsAdminFragment();
            else if (id == R.id.nav_admin_config) selectedFragment = new ManagementFragment();

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container_admin, selectedFragment)
                        .commit();
            }
            return true;
        });

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_admin, new AdminDashboardFragment())
                    .commit();
        }
    }

    private void setupBadge() {
        db.collection("tasks")
                .whereEqualTo("status", "waiting_approval")
                .addSnapshotListener((tasks, te) -> {
                    db.collection("purchases")
                            .whereEqualTo("status", "WAITING_APPROVAL")
                            .addSnapshotListener((purchases, pe) -> {
                                int total = 0;
                                if (tasks != null) total += tasks.size();
                                if (purchases != null) total += purchases.size();

                                BadgeDrawable badge = bottomNav.getOrCreateBadge(R.id.nav_admin_val);
                                if (total > 0) {
                                    badge.setVisible(true);
                                    badge.setNumber(total);
                                    badge.setBackgroundColor(getResources().getColor(R.color.punish_red));
                                } else {
                                    badge.setVisible(false);
                                }
                            });
                });
    }
}
