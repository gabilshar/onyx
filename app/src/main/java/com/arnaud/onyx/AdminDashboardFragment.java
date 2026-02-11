package com.arnaud.onyx;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class AdminDashboardFragment extends Fragment implements OnMapReadyCallback {

    private TextView textName, textPhase, textPoints, textStatus, textBattery, textLocation, textNoAlerts;
    private FirebaseFirestore db;
    private String subjectId = "amelie@onyx.com";
    private GoogleMap mMap;
    private Marker subjectMarker;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_dashboard, container, false);

        textName = view.findViewById(R.id.adminTextName);
        textPhase = view.findViewById(R.id.adminTextPhase);
        textPoints = view.findViewById(R.id.adminTextPoints);
        textStatus = view.findViewById(R.id.adminTextStatus);
        textBattery = view.findViewById(R.id.adminTextBattery);
        textLocation = view.findViewById(R.id.adminTextLocation);
        textNoAlerts = view.findViewById(R.id.textNoAlerts);

        db = FirebaseFirestore.getInstance();

        // Initialiser la carte
        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.adminMap);
        if (mapFragment != null) mapFragment.getMapAsync(this);

        listenToSubject();
        listenToAlerts();

        view.findViewById(R.id.btnQuickPoints).setOnClickListener(v -> adjustPoints(50));
        view.findViewById(R.id.btnQuickSanction).setOnClickListener(v -> triggerSanction());
        view.findViewById(R.id.btnQuickSafety).setOnClickListener(v -> toggleSafetyMode());

        return view;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        try {
            boolean success = mMap.setMapStyle(MapStyleOptions.loadRawResourceStyle(getContext(), R.raw.map_style_dark));
        } catch (Resources.NotFoundException e) {
            Log.e("MAP", "Can't find style. Error: ", e);
        }
    }

    private void listenToSubject() {
        db.collection("users").document(subjectId)
                .addSnapshotListener((snapshot, e) -> {
                    if (snapshot == null || !snapshot.exists()) return;

                    textName.setText(snapshot.getString("pseudo"));
                    textPhase.setText("PHASE " + snapshot.getLong("phase"));
                    textPoints.setText(snapshot.getLong("points") + " PTS");
                    
                    String status = snapshot.getString("status");
                    textStatus.setText(status);
                    if ("PUNI".equals(status)) textStatus.setTextColor(getResources().getColor(R.color.punish_red));
                    else if ("CODE_BLANC".equals(status)) textStatus.setTextColor(getResources().getColor(R.color.safety_blue));
                    else textStatus.setTextColor(getResources().getColor(R.color.safety_green));

                    if (snapshot.contains("battery")) textBattery.setText("🔋 " + snapshot.getLong("battery") + "%");
                    
                    // GPS
                    Double lat = snapshot.getDouble("lastLat");
                    Double lng = snapshot.getDouble("lastLng");
                    if (lat != null && lng != null && mMap != null) {
                        LatLng pos = new LatLng(lat, lng);
                        if (subjectMarker == null) {
                            subjectMarker = mMap.addMarker(new MarkerOptions().position(pos).title("Sujet"));
                            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15f));
                        } else {
                            subjectMarker.setPosition(pos);
                        }
                        textLocation.setText("📍 " + snapshot.getString("lastAddress"));
                    }
                });
    }

    private void listenToAlerts() {
        // Compteur Inbox (Tâches + Achats)
        db.collection("tasks").whereEqualTo("userId", subjectId).whereEqualTo("status", "waiting_approval")
                .addSnapshotListener((tasks, te) -> {
                    db.collection("purchases").whereEqualTo("userId", subjectId).whereEqualTo("status", "WAITING_APPROVAL")
                            .addSnapshotListener((purchases, pe) -> {
                                int total = (tasks != null ? tasks.size() : 0) + (purchases != null ? purchases.size() : 0);
                                if (total > 0) {
                                    textNoAlerts.setText(total + " ALERTES EN ATTENTE");
                                    textNoAlerts.setTextColor(getResources().getColor(R.color.onyx_gold));
                                    textNoAlerts.setBackgroundResource(R.drawable.circle_border_gold);
                                } else {
                                    textNoAlerts.setText("R.A.S - Sujet en attente d'ordres");
                                    textNoAlerts.setTextColor(getResources().getColor(R.color.onyx_grey));
                                    textNoAlerts.setBackgroundResource(R.drawable.circle_button_neutral);
                                }
                            });
                });
    }

    private void adjustPoints(int amount) {
        db.collection("users").document(subjectId).update("points", com.google.firebase.firestore.FieldValue.increment(amount));
        Toast.makeText(getContext(), "Bonus Good Girl appliqué", Toast.LENGTH_SHORT).show();
    }

    private void triggerSanction() {
        // Rediriger ou déclencher via arsenal (ici action rapide)
        db.collection("users").document(subjectId).update("status", "PUNI", "activePunishmentName", "Action Manuelle");
    }

    private void toggleSafetyMode() {
        db.collection("users").document(subjectId).get().addOnSuccessListener(doc -> {
            String status = doc.getString("status");
            db.collection("users").document(subjectId).update("status", "CODE_BLANC".equals(status) ? "NORMAL" : "CODE_BLANC");
        });
    }
}
