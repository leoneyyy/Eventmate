package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import de.hsos.eventmate.R;
import de.hsos.eventmate.viewmodel.EventViewModel;

public class HomeFragment extends Fragment {

    private EventViewModel eventViewModel;
    private RecyclerView eventList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return null;
    }

    public void observeEvents() {

    }

    public void navigateToEventDetails() {

    }

    public void createNewEvent(){

    }



}
