package com.arnaud.onyx;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

public class AgendaFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // On lie ce code au design (qu'on vérifiera plus tard)
        return inflater.inflate(R.layout.fragment_home, container, false);
    }
}