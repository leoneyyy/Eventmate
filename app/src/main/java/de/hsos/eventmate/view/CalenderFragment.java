package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Calendar;
import java.util.Date;

import de.hsos.eventmate.R;
import de.hsos.eventmate.viewmodel.EventViewModel;

public class CalenderFragment extends Fragment {
   private EventViewModel eventViewModel;

   private CalendarView calendar;

   private RecyclerView dailyEventsList;
   private EventAdapter eventAdapter;



   public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState){
      View view = inflater.inflate(R.layout.calender_fragment, container, false);

      // Views initialisieren
     // calendar = view.findViewById(R.id.calendar_view);
    //  dailyEventsList = view.findViewById(R.id.daily_events_recycler_view);

      // RecyclerView setup
      setupRecyclerView();

      // Listeners setup
      setupListeners();

      // Observer setup
      observeCalendarEvents();

      // Initial date selection (heute)
      onDateSelected(new Date());

      return view;
   }

   private void setupRecyclerView() {
     // eventAdapter = new EventAdapter();
      dailyEventsList.setLayoutManager(new LinearLayoutManager(getContext()));
      dailyEventsList.setAdapter(eventAdapter);
   }

   public void observeCalendarEvents(){

   }
   private void setupListeners() {
      calendar.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
         Calendar selectedDate = Calendar.getInstance();
         selectedDate.set(year, month, dayOfMonth);
         onDateSelected(selectedDate.getTime());
      });
   }

   public void onDateSelected(Date time){
      // Notify ViewModel about the date change
      eventViewModel.setSelectedDate(time);

      // Load events for the selected date
      eventViewModel.loadEventsForDate(time);
   }

}
