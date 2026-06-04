package com.example.lab10dmonavigationdraweretfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

// Ce fragment représente un petit tableau de bord
public class StatsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // Chargement du layout du fragment Statistiques
        return inflater.inflate(R.layout.fragment_stats, container, false);
    }
}