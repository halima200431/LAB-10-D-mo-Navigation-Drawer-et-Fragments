package com.example.lab10dmonavigationdraweretfragments;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

// Activité principale contenant le Navigation Drawer
public class MainActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les composants graphiques
        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        // La Toolbar devient la barre d'action principale
        setSupportActionBar(toolbar);

        // Ajout du bouton hamburger pour ouvrir/fermer le Drawer
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // On écoute les clics sur les éléments du menu
        navigationView.setNavigationItemSelectedListener(this);

        // Gestion moderne du bouton retour avec OnBackPressedDispatcher
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Si le menu latéral est ouvert, on le ferme au lieu de quitter
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    // Sinon, on laisse le comportement par défaut s'exécuter
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
            }
        });

        // Fragment affiché par défaut au lancement
        if (savedInstanceState == null) {
            afficherFragment(new HomeFragment(), "Accueil");
            navigationView.setCheckedItem(R.id.nav_home);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        // Selon l'élément choisi, on affiche le fragment correspondant
        if (id == R.id.nav_home) {
            afficherFragment(new HomeFragment(), "Accueil");

        } else if (id == R.id.nav_stats) {
            afficherFragment(new StatsFragment(), "Statistiques");

        } else if (id == R.id.nav_modules) {
            afficherFragment(new ModulesListFragment(), "Modules");
        }

        // Après le clic, on ferme automatiquement le menu latéral
        drawerLayout.closeDrawer(GravityCompat.START);

        return true;
    }

    // Méthode réutilisable pour remplacer le fragment affiché
    private void afficherFragment(Fragment fragment, String titre) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.contenu, fragment)
                .commit();

        // Changer le titre affiché dans la Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(titre);
        }
    }
}