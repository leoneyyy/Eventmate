package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import de.hsos.eventmate.R;
import de.hsos.eventmate.viewmodel.ChatViewModel;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.GroupViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.UserViewModel;

public class MainActivity extends AppCompatActivity {
 UserViewModel userViewModel;
 EventViewModel eventViewModel;

 TaskViewModel taskViewModel;

 ChatViewModel chatViewModel;

 GroupViewModel groupViewModel;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        ImageView ivProfile = findViewById(R.id.imageView);


        if(savedInstanceState == null){
            //Lade erstes Fragment, wenn die activity gestartet wird
            loadFragment(new HomeFragment());
        }

        //Listener für Buttomnavigation Alternative zu switch-case
        //onItemSelectedListener wird aufgerufen, wenn ein Element ausgewählt wird
        //item.getItemId() gibt die ID des ausgewählten Elements zurück
        //R.id.nav_home, R.id.nav_calender, R.id.nav_tasks, R.id.nav_profile sind die IDs der Menüelemente in der BottomNavigationView
        //je nach ausgewähltem Element wird das entsprechende Fragment geladen
        //loadFragment() ist eine Methode, die ein Fragment lädt und anzeigt
        //FragmentManager verwaltet die Fragments in der Activity
        //FragmentTransaction wird verwendet, um die Fragments zu ersetzen oder hinzuzufügen
        //addToBackStack(null) fügt die Transaktion zum Backstack hinzu, damit der Benutzer zurück navigieren kann
        //commit() führt die Transaktion aus und zeigt das Fragment
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (item.getItemId() == R.id.nav_calender) {
                selectedFragment = new CalenderFragment();
            } else if (item.getItemId() == R.id.nav_tasks) {
                selectedFragment = new TaskFragment();
            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }
            return false;
        });

        ivProfile.setOnClickListener(v -> {

            bottomNavigationView.setSelectedItemId(R.id.nav_profile);
        });


    }






    private void loadFragment(Fragment fragment) {
//Fragmentmanager ist für die Verwaltung von Fragmenten innerhalb einer activity zuständig
     FragmentManager fragmentManager= getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.fragment_container, fragment);
                fragmentTransaction.addToBackStack(null);// um zum borherigen  fragment zurück zu navigieren
                fragmentTransaction.commit();
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_icons, menu);
        return true;

    }

    public void setUpNavigation(){

    }
}