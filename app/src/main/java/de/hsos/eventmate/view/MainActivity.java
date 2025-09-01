package de.hsos.eventmate.view;
/**
 * Aufgaben dieser Klasse:
 * - Initialisiert die UI-Grundstruktur (Toolbar, BottomNavigation, FloatingActionButton).
 * - Verwaltet die Navigation zwischen den Haupt-Fragmenten (Home, Kalender, Aufgaben, Profil).
 * - Reagiert auf globale UI-Elemente wie den FloatingActionButton (FAB).
 * - Stellt Methoden zur Aktualisierung der Toolbar bereit.
 *
 * -Verantwortliche Person: Lisa Addai und Leon Schlender
 */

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
import de.hsos.eventmate.view.navigation.AppNavigator;
import de.hsos.eventmate.view.navigation.Navigator;
import de.hsos.eventmate.view.navigation.UIController;
import de.hsos.eventmate.view.task.TaskFragment;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.UserViewModel;

public class MainActivity extends AppCompatActivity implements UIController {
    private UserViewModel userViewModel;
    private EventViewModel eventViewModel;

    TaskViewModel taskViewModel;

    private ImageView toolBarIconRight;
    private ImageView toolBarIconLeft;
    private TextView toolBarTitle;
    private FloatingActionButton newEventButton;
    private Navigator navigator;

    /**
     * onCreate
     * Initialisiert die Activity, setzt die View, Toolbar, BottomNavigation und den FloatingActionButton auf.
     * Lädt das HomeFragment als Standardfragment.
     *
     * @param savedInstanceState Gespeicherter Zustand der Activity
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        initalizeViews();
        initalizeNavigator();
        initalizeBottomNavigation();


        if (savedInstanceState == null) {
            loadFragment(new HomeFragment(), "Home", 0, R.drawable.icon_profile_placeholder2);
        }


        onNewEventButtonClick();


    }


    /**
     * Initialisiert die Toolbar-Elemente und den FloatingActionButton.
     */
    private void initalizeViews() {
        toolBarIconRight = findViewById(R.id.icon_right);
        toolBarTitle = findViewById(R.id.toolbarTitle);
        toolBarIconLeft = findViewById(R.id.icon_left);
        newEventButton = findViewById(R.id.floatingActionButton);
    }

    /**
     * Initialisiert den App-Navigator für die Navigation zwischen Fragmenten.
     */
    private void initalizeNavigator() {
        navigator = new AppNavigator(getSupportFragmentManager());
    }

    /**
     * Setzt den Listener für die BottomNavigationView.
     * Je nach Auswahl wird das entsprechende Fragment geladen.
     */
    private void initalizeBottomNavigation() {
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            String toolbarTitle = "";
            int toolbarIconright = 0;
            int toolbarIconleft = 0;
            View.OnClickListener leftIconClickListener = null;
            View.OnClickListener rightIconClickListener = null;

            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new HomeFragment();
                toolbarTitle = "Home";
                toolbarIconright = 0;
                toolbarIconleft = R.drawable.icon_profile_placeholder2;
                showFab(true);
            } else if (item.getItemId() == R.id.nav_calender) {
                selectedFragment = new CalenderFragment();
                toolbarTitle = "Kalender";
                toolbarIconright = 0;
                toolbarIconleft = 0;
                showFab(true);
            } else if (item.getItemId() == R.id.nav_tasks) {
                selectedFragment = new TaskFragment();
                toolbarTitle = "Aufgaben";
                toolbarIconright = 0;
                toolbarIconleft = 0;
                showFab(true);
            } else if (item.getItemId() == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
                toolbarTitle = "Profil";
                toolbarIconright = 0;
                toolbarIconleft = 0;
                showFab(false);
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment, toolbarTitle, toolbarIconright, toolbarIconleft);
                setToolBarLeftIcon(leftIconClickListener);
                setToolBarRightIcon(rightIconClickListener);
                return true;
            }
            return false;
        });

    }

    /**
     * Lädt ein Fragment in den Container und aktualisiert die Toolbar.
     *
     * @param fragment  Das Fragment, das angezeigt werden soll.
     * @param title     Titel für die Toolbar.
     * @param iconRight Icon rechts in der Toolbar.
     * @param iconLeft  Icon links in der Toolbar.
     */
    private void loadFragment(Fragment fragment, String title, int iconRight, int iconLeft) {
//Fragmentmanager ist für die Verwaltung von Fragmenten innerhalb einer activity zuständig
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.addToBackStack(null);// um zum borherigen  fragment zurück zu navigieren
        fragmentTransaction.commit();

        updateToolbar(title, iconRight, iconLeft);
    }

    public void setToolBarLeftIcon(View.OnClickListener leftIconClickListener) {
        if (toolBarIconLeft != null) {
            toolBarIconLeft.setOnClickListener(leftIconClickListener);
        }
    }

    public void setToolBarRightIcon(View.OnClickListener rightIconClickListener) {
        if (toolBarIconRight != null) {
            toolBarIconRight.setOnClickListener(rightIconClickListener);
        }
    }

    /**
     * Aktualisiert die Toolbar mit Titel und Icons.
     */
    public void updateToolbar(String title, int iconRight, int iconLeft) {
        if (toolBarTitle != null) {
            toolBarTitle.setText(title);
        }

        if (toolBarIconRight != null) {
            toolBarIconRight.setImageResource(iconRight);
        }
        if (toolBarIconLeft != null) {
            toolBarIconLeft.setImageResource(iconLeft);
        }

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.event_options_menu, menu);
        return true;

    }


    /**
     * Zeigt oder versteckt den FloatingActionButton.
     *
     * @param show true, wenn der Button sichtbar sein soll.
     */
    public void showFab(boolean show) {
        if (newEventButton != null) {
            newEventButton.setVisibility(show ? View.VISIBLE : View.GONE);
        }
    }


    /**
     * Setzt den Klicklistener für den FloatingActionButton.
     */
    private void onNewEventButtonClick() {
        newEventButton.setOnClickListener(v -> {
            Log.d("MainActivity", "Button wurde geklickt");
            Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
            handleFabClick(currentFragment);

        });

    }

    /**
     * Handhabt die Klick-Logik für den FloatingActionButton.
     * Ruft je nach aktuellem Fragment die passende Navigator-Methode auf.
     *
     * @param currentFragment Das aktuell sichtbare Fragment.
     */
    private void handleFabClick(Fragment currentFragment) {
        if (currentFragment instanceof TaskFragment) {
            navigator.openTaskCreation(taskViewModel);
        } else {
            navigator.openEventCreation(eventViewModel);
        }
    }


}