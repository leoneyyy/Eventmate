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



/**
 * Home Fragment zeigt eine Liste der anstehenden Events an: Es ermöglicht dem Benutzer
 * die Events zu sehen und ein neues Event zu erstellen
 * */

/*Lisa*/
public class HomeFragment extends Fragment implements EventClickListener {

    private EventViewModel eventViewModel;
    private RecyclerView eventList;
    private FloatingActionButton newEventButton;


    private EventAdapter eventAdapter;

    private Repository repository;

    private Integer currentUserId=1;


    /*
    * Container=übergenordnetes Layout, in das Fragment eingefügt wird
    * */

    public HomeFragment() {

    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // erstellt view
        View view = inflater.inflate(R.layout.home_fragment, container, false);

        AppDataBase dataBase=AppDataBase.getDatabase(requireContext());
        repository=new Repository(dataBase);

       // Map<Class<? extends ViewModel> , Supplier<ViewModel>> creators=new HashMap<>();
       // creators.put(EventViewModel.class, () -> new EventViewModel(repository));
        ViewModelProvider.Factory factory=new GenericViewModelFactory(requireActivity().getApplication(),repository,currentUserId);
        //Daten überleben Lebenszyklus des fragmentes
        eventViewModel=new ViewModelProvider(this,factory).get(EventViewModel.class);



       eventList=view.findViewById(R.id.eventList);
        newEventButton=view.findViewById(R.id.floatingActionButton);


        //RecylcerView- Adapter initialisieren und setzen
        eventAdapter=new EventAdapter(new ArrayList<>(),this); //New ArrayList
    eventList.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false));
        eventList.setAdapter(eventAdapter);

        eventViewModel.getUpcomingEventsForUser().observe(getViewLifecycleOwner(), events -> {
            Log.d("HomeFragment", "Events geladen: " + events.size());
        // Wenn liste sihc ändert wird der Adapter benschrichtig und die RecyclerView aktualisiert
          eventAdapter.setEvents(events);

        });



       newEventButton.setOnClickListener(v-> {
           Log.d("HomeFragment", "Button wurde geklickt");

      /*     FragmentManager fragmentManager=getParentFragmentManager();
           FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
           EventCreationFragment eventCreationFragment=new EventCreationFragment(eventViewModel);
           fragmentTransaction.replace(R.id.fragment_container,eventCreationFragment);
           fragmentTransaction.addToBackStack(null);
           fragmentTransaction.commit();
*/

   EventCreationFragment eventCreationFragment=new EventCreationFragment(eventViewModel);
    eventCreationFragment.show(getParentFragmentManager(), "EventCreationFragment");
           requireActivity().getSupportFragmentManager()
                   .beginTransaction()
                   .replace(R.id.fragment_container, eventCreationFragment) // dein Container-Layout im Activity
                   .addToBackStack(null) // ermöglicht "Zurück"-Navigation
                   .commit();

        });



        return view;
    }

    public void observeEvents() {

    }

    public void onDetailsButtonClick(Event event) {

        FragmentManager fragmentManager=getParentFragmentManager();
        FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
      EventDetailFragment eventDetailFragment=new EventDetailFragment(event);
        fragmentTransaction.replace(R.id.fragment_container,eventDetailFragment);
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();

    }

    public void createNewEvent(){

    }



}
