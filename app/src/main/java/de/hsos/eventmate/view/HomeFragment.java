package de.hsos.eventmate.view;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import de.hsos.eventmate.R;
import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.GenericViewModelFactory;
import de.hsos.eventmate.viewmodel.TaskViewModel;


/**
 * Home Fragment zeigt eine Liste der anstehenden Events an: Es ermöglicht dem Benutzer
 * die Events zu sehen und ein neues Event zu erstellen
 * */
/*Lisa*/
public class HomeFragment extends Fragment implements EventClickListener {

    private EventViewModel eventViewModel;
    private TaskViewModel taskViewModel;

    private RecyclerView eventList;
   private FloatingActionButton newEventButton;


    private EventAdapter eventAdapter;
    private TaskAdapter taskAdapter;

    private Repository repository;

    private Integer currentUserId=1;


    /*
    * Container=übergenordnetes Layout, in das Fragment eingefügt wird
    * */

    public HomeFragment() {

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // erstellt view
        View view = inflater.inflate(R.layout.home_fragment, container, false);
        setUpEventViewModel();



    setUpViews(view);

    setUpRecyclerView();


     observeEvents();

    //observeTasks(); //hat noch nen fehler

       //onNewEventButtonClick();


        return view;
    }

    public void observeEvents() {

        eventViewModel.getUpcomingEventsForUser().observe(getViewLifecycleOwner(), events -> {
            Log.d("HomeFragment", "Events geladen: " + events.size());
            // Wenn liste sihc ändert wird der Adapter benschrichtig und die RecyclerView aktualisiert
            eventAdapter.setEvents(events);

        });

    }

    public void observeTasks() {
        taskViewModel.getEventTasks().observe(getViewLifecycleOwner(), tasks -> {
            Log.d("HomeFragment", "Tasks geladen: " + tasks.size());
            // Wenn liste sich ändert wird der Adapter benschrichtig und die RecyclerView aktualisiert
            taskAdapter.setTasks(tasks);

        });
    }

    public void onDetailsButtonClick(Event event) {
        int selectedEventId = event.getEventId();
        FragmentManager fragmentManager=getParentFragmentManager();
        FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
      EventDetailFragment eventDetailFragment= EventDetailFragment.newInstance(selectedEventId);

        Log.d("HomeFragment", "onDetailsButtonClick: "+event.getEventId());
       fragmentTransaction.replace(R.id.fragment_container,eventDetailFragment);
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();

    }



//new event button
private void setUpEventViewModel(){

    AppDataBase dataBase=AppDataBase.getDatabase(requireContext());
    repository=new Repository(dataBase);

    ViewModelProvider.Factory factory=new GenericViewModelFactory(requireActivity().getApplication(),repository,currentUserId);
    //Daten überleben Lebenszyklus des fragmentes
    eventViewModel=new ViewModelProvider(this,factory).get(EventViewModel.class);
}
private void setUpRecyclerView(){
    //RecylcerView- Adapter initialisieren und setzen
    eventAdapter=new EventAdapter(new ArrayList<>(),this); //New ArrayList
    eventList.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false));
    eventList.setAdapter(eventAdapter);

}
/*
    private void onNewEventButtonClick(){
        newEventButton.setOnClickListener(v-> {
            Log.d("HomeFragment", "Button wurde geklickt");

            FragmentManager fragmentManager=getParentFragmentManager();
            FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
            EventCreationFragment eventCreationFragment=new EventCreationFragment(eventViewModel);
            fragmentTransaction.replace(R.id.fragment_container,eventCreationFragment);
            fragmentTransaction.addToBackStack(null);
            fragmentTransaction.commit();


      /*  EventCreationFragment eventCreationFragment=new EventCreationFragment(eventViewModel);
        eventCreationFragment.show(getParentFragmentManager(), "EventCreationFragment");
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, eventCreationFragment) // Container-Layout im Activity
                .addToBackStack(null) // ermöglicht "Zurück"-Navigation
                .commit();

        });//hier auch auskommenteren

    }*/
private void setUpViews(View view){

    eventList=view.findViewById(R.id.eventList);
   newEventButton=view.findViewById(R.id.floatingActionButton);
}

}
