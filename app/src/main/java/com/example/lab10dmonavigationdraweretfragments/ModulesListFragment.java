package com.example.lab10dmonavigationdraweretfragments;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;

// Fragment de type ListFragment pour afficher une liste simple
public class ModulesListFragment extends ListFragment {

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // Données affichées dans la liste
        String[] modules = {
                "Programmation Mobile",
                "Développement Java",
                "Bases de données",
                "Réseaux informatiques",
                "Cybersécurité",
                "Cloud Computing",
                "DevSecOps",
                "Systèmes embarqués"
        };

        // Adapter : transforme le tableau en éléments visuels de liste
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireActivity(),
                android.R.layout.simple_list_item_1,
                modules
        );

        // Association de l'adapter au ListFragment
        setListAdapter(adapter);
    }

    @Override
    public void onListItemClick(
            @NonNull android.widget.ListView listView,
            @NonNull View view,
            int position,
            long id) {

        super.onListItemClick(listView, view, position, id);

        // Message affiché lorsqu'on clique sur un élément de la liste
        String module = (String) listView.getItemAtPosition(position);
        Toast.makeText(requireActivity(), "Module sélectionné : " + module, Toast.LENGTH_SHORT).show();
    }
}