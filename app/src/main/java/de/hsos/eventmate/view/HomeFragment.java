package de.hsos.eventmate.view;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

import de.hsos.eventmate.R;
import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.view.event.EventAdapter;
import de.hsos.eventmate.view.event.EventClickListener;
import de.hsos.eventmate.view.navigation.AppNavigator;
import de.hsos.eventmate.view.navigation.Navigator;
import de.hsos.eventmate.view.task.TaskAdapter;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.GenericViewModelFactory;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModelFactory;


/**
 * Home Fragment zeigt eine Liste der anstehenden Events an: Es ermöglicht dem Benutzer
 * die Events zu sehen und ein neues Event zu erstellen
 * Verantwortliche Person: Lisa Addai und Leon Schlender
 */


public class HomeFragment extends Fragment implements EventClickListener {

    private EventViewModel eventViewModel;
    private TaskViewModel taskViewModel;

    private RecyclerView eventList;
    private RecyclerView taskList;
    private FloatingActionButton newEventButton;


    private EventAdapter eventAdapter;
    private TaskAdapter taskAdapter;

    private Repository repository;

    private Integer currentUserId = 1;
    private Navigator navigator;


    /**
     * Konstruktor
     */

    public HomeFragment() {
    }


    /**
     * onCreate
     * Initialisiert die View des Fragments, setzt die ViewModel, RecyclerView, Listener und Observer auf
     *
     * @param savedInstanceState Gespeicherter Zustand
     **/

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        navigator = new AppNavigator(this);

    }

    /**
     * onCreateView
     * Initialisiert die View des Fragments, setzt die ViewModel, RecyclerView, Listener und Observer auf
     *
     * @param inflater           LayoutInflater zum Inflaten der View
     * @param container          Container ViewGroup
     * @param savedInstanceState Gespeicherter Zustand
     * @return Die erstellte View
     **/
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.home_fragment, container, false);
        setUpEventViewModel();


        setUpViews(view);
        setUpRecyclerView();
        observeEvents();
        observeTasks();


        return view;
    }


    /**
     * listener für den Button um ein neues Event zu erstellen
     */
    public void observeEvents() {

        eventViewModel.getUpcomingEventsForUser().observe(getViewLifecycleOwner(), events -> {
            Log.d("HomeFragment", "Events geladen: " + events.size());

            eventAdapter.setEvents(events);

        });

    }

    /**
     * Listener für den Button um ein neues Event zu erstellen
     */
    public void observeTasks() {
        taskAdapter = new TaskAdapter(new ArrayList<>(), TaskAdapter.Mode.TODAY);
        taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
        taskList.setAdapter(taskAdapter);
        taskViewModel.getUserTasks().observe(getViewLifecycleOwner(), tasks -> {
            Log.d("HomeFragment", "Tasks geladen: " + tasks.size());


            taskAdapter.setTasks(tasks);

        });
    }


    /**
     * Listener für den Button um ein neues Event zu erstellen
     *
     * @param event
     */
    public void onDetailsButtonClick(Event event) {
        navigator.openEventDetails(event.getEventId());
        Log.d("HomeFragment", "Button wurde geklickt");


    }


    /**
     * Setzt das ViewModel für Events und Tasks auf
     */
    private void setUpEventViewModel() {

        AppDataBase dataBase = AppDataBase.getDatabase(requireContext());
        repository = new Repository(dataBase);

        ViewModelProvider.Factory factory = new GenericViewModelFactory(requireActivity().getApplication(), repository, currentUserId);

        eventViewModel = new ViewModelProvider(this, factory).get(EventViewModel.class);

        TaskViewModelFactory taskFactory = new TaskViewModelFactory(requireActivity().getApplication(), currentUserId);
        taskViewModel = new ViewModelProvider(this, taskFactory).get(TaskViewModel.class);
    }


    /**
     * Setzt den RecyclerView für die Event-Liste auf
     */
    private void setUpRecyclerView() {

        eventAdapter = new EventAdapter(new ArrayList<>(), this);
        eventList.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        eventList.setAdapter(eventAdapter);


   /*taskAdapter = new TaskAdapter(new ArrayList<>(), TaskAdapter.Mode.TODAY);
    taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
    taskList.setAdapter(taskAdapter);
*/
    /*taskViewModel.getTodayTasks().observe(getViewLifecycleOwner(), tasks -> {
        taskAdapter.setTasks(tasks);
    });*/
    }

    /**
     * Initialisiert die Views des Fragments
     *
     * @param view Die erstellte View
     */

    private void setUpViews(View view) {

        eventList = view.findViewById(R.id.eventList);
        newEventButton = view.findViewById(R.id.floatingActionButton);
        taskList = view.findViewById(R.id.taskList);
    }

}
