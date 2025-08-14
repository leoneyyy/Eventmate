package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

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

        if(savedInstanceState == null){
            //Lade erstes Fragment, wenn die activity gestartet wird
            loadFragment(new HomeFragment());
        }

        //Listener für Buttomnavigation
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment=null;
         /*   switch (item.getItemId()) {
                case R.id.nav_home:
                    selectedFragment = new HomeFragment();
                    break;
                case R.id.nav_calender:
                    selectedFragment = new CalenderFragment();
                    break;
                case R.id.nav_tasks:
                    selectedFragment = new TaskFragment();
                    break;
                case R.id.nav_profile:
                    selectedFragment = new ProfileFragment();
                    break;
            }
                    if(selectedFragment != null){

                    loadFragment(selectedFragment);
                    return true;
                    }
*/

            return false;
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