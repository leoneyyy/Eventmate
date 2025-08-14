package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import de.hsos.eventmate.R;
import de.hsos.eventmate.viewmodel.EventViewModel;

/**
 * Home Fragment zeigt eine Liste der anstehenden Events an: Es ermöglicht dem Benutzer
 * die Events zu sehen und ein neues Event zu erstellen
 * */

public class HomeFragment extends Fragment {

    private EventViewModel eventViewModel;
    private RecyclerView eventList;
    private FloatingActionButton newEventButton;

    private EventAdapter eventAdapter;


    /*
    * Container=übergenordnetes Layout, in das Fragment eingefügt wird
    * */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // erstellt view
        View view = inflater.inflate(R.layout.home_fragment, container, false);

        //Daten überleben Lebenszyklus des fragmentes
        eventViewModel=new ViewModelProvider(this).get(EventViewModel.class); //??
/*
        eventList=view.findViewById(R.id.eventList);
        newEventButton=view.findViewById(R.id.newEventButton);
*/
        //RecylcerView- Adapter initialisieren und setzen
        eventAdapter=new EventAdapter();
        eventList.setLayoutManager(new LinearLayoutManager(getContext()));
        eventList.setAdapter(eventAdapter); /*ToDo: Adapter anpassen*/

        eventViewModel.getUpcomingEvents().observe(getViewLifecycleOwner(), events -> {
        // Wenn liste sihc ändert wird der Adapter benschrichtig und die RecyclerView aktualisiert
          eventAdapter.setEvents(events);

        });



        newEventButton.setOnClickListener(v-> {
            /*ToDo: Navigation zu EventcrationFragment*/
        });

        return view;
    }

    public void observeEvents() {

    }

    public void navigateToEventDetails() {

    }

    public void createNewEvent(){

    }



}
