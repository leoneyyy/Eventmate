package de.hsos.eventmate.view;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import de.hsos.eventmate.R;
import de.hsos.eventmate.view.event.EventCreationFragment;
import de.hsos.eventmate.view.task.TaskCreationFragment;
import de.hsos.eventmate.view.task.TaskFragment;
import de.hsos.eventmate.viewmodel.ChatViewModel;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.UserViewModel;

public class MainActivity extends AppCompatActivity {
 private UserViewModel userViewModel;
 private EventViewModel eventViewModel;

 TaskViewModel taskViewModel;

 ChatViewModel chatViewModel;

 //GroupViewModel groupViewModel;

 private ImageView toolBarIconRight;
 private ImageView toolBarIconLeft;
 private TextView toolBarTitle;
 private FloatingActionButton newEventButton;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
       setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);


        //Toolbar
    toolBarIconRight = findViewById(R.id.icon_right);
    toolBarTitle = findViewById(R.id.toolbarTitle);
        toolBarIconLeft = findViewById(R.id.icon_left);
        newEventButton=findViewById(R.id.floatingActionButton);


        if(savedInstanceState == null){
            //Lade erstes Fragment, wenn die activity gestartet wird
            loadFragment(new HomeFragment(),"Home",0,R.drawable.icon_profile_placeholder2);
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
            String toolbarTitle = "";
            int toolbarIconright = 0;
            int toolbarIconleft = 0;
            View.OnClickListener leftIconClickListener = null;
            View.OnClickListener rightIconClickListener = null;

            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new HomeFragment();
                toolbarTitle="Home";
                toolbarIconright=0;
                toolbarIconleft=R.drawable.icon_profile_placeholder2;
                showFab(true);
            } else if (item.getItemId() == R.id.nav_calender) {
               selectedFragment = new CalenderFragment();
               toolbarTitle="Kalender";
                toolbarIconright=0;
                toolbarIconleft=0;
               showFab(true);
            } else if (item.getItemId() == R.id.nav_tasks) {
                selectedFragment = new TaskFragment();
                toolbarTitle="Aufgaben";
                toolbarIconright=0;
                toolbarIconleft=0;
                showFab(true);
            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
                toolbarTitle="Profil";
                toolbarIconright=0;
                toolbarIconleft=0;
              showFab(false);
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment,toolbarTitle,toolbarIconright, toolbarIconleft);
                setToolBarLeftIcon(leftIconClickListener);
                setToolBarRightIcon(rightIconClickListener);
                return true;
            }
            return false;
        });
        onNewEventButtonClick();


    }







                         private void loadFragment(Fragment fragment, String title, int iconRight, int iconLeft) {
//Fragmentmanager ist für die Verwaltung von Fragmenten innerhalb einer activity zuständig
     FragmentManager fragmentManager= getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.fragment_container, fragment);
                fragmentTransaction.addToBackStack(null);// um zum borherigen  fragment zurück zu navigieren
                fragmentTransaction.commit();

                updateToolbar(title,iconRight,iconLeft);
    }

  public void setToolBarLeftIcon(View.OnClickListener leftIconClickListener) {
        if(toolBarIconLeft != null) {
            toolBarIconLeft.setOnClickListener(leftIconClickListener);
        }
    }
  public  void setToolBarRightIcon(View.OnClickListener rightIconClickListener) {
        if(toolBarIconRight != null) {
            toolBarIconRight.setOnClickListener(rightIconClickListener);
        }
    }

   public void updateToolbar(String title, int iconRight, int iconLeft) {
        if(toolBarTitle != null) {
            toolBarTitle.setText(title);
        }

        if(toolBarIconRight != null) {
            toolBarIconRight.setImageResource(iconRight);
        }
        if(toolBarIconLeft != null) {
            toolBarIconLeft.setImageResource(iconLeft);
        }

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.event_options_menu, menu);
        return true;

    }

    public void showFab(boolean show) {
        if (newEventButton != null) {
            newEventButton.setVisibility(show ? View.VISIBLE : View.GONE);
        }
    }


    public void setUpNavigation(){

    }

    private void onNewEventButtonClick(){
        newEventButton.setOnClickListener(v-> {
            Log.d("MainActivity", "Button wurde geklickt");
            Fragment currentFragment=getSupportFragmentManager().findFragmentById(R.id.fragment_container);

            if(currentFragment instanceof TaskFragment) {

                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
               TaskCreationFragment taskCreationFragment = new TaskCreationFragment(taskViewModel);
                fragmentTransaction.replace(R.id.fragment_container, taskCreationFragment);
                fragmentTransaction.addToBackStack(null);
                fragmentTransaction.commit();

            }
            else{

                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                EventCreationFragment eventCreationFragment = new EventCreationFragment(eventViewModel);
                fragmentTransaction.replace(R.id.fragment_container, eventCreationFragment);
                fragmentTransaction.addToBackStack(null);
                fragmentTransaction.commit();

            }

        });

    }

}