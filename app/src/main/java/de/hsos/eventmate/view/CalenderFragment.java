package de.hsos.eventmate.view;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.TextView;

import de.hsos.eventmate.data.AppDataBase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import de.hsos.eventmate.R;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.view.event.EventAdapter;
import de.hsos.eventmate.view.event.EventClickListener;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.GenericViewModelFactory;

public class CalenderFragment extends Fragment implements EventClickListener {
    private EventViewModel eventViewModel;
    private CalendarView calendar;
    private RecyclerView dailyEventsList;
    private EventAdapter eventAdapter;

    private TextView selectedDateText;

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calendar, container, false);

        // Views initialisieren
        calendar = view.findViewById(R.id.calendar_view);
        dailyEventsList = view.findViewById(R.id.daily_events_recycler_view);

        // ViewModel mit Factory initialisieren
        setupViewModel();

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

    private void setupViewModel() {

        Repository repository = new Repository(AppDataBase.getDatabase(requireContext())); // oder wie auch immer du Repository erstellst
        int currentUserId = 1; // oder den aktuellen User ID holen

        GenericViewModelFactory factory = new GenericViewModelFactory(
                requireActivity().getApplication(),
                repository,
                currentUserId
        );

        eventViewModel = new ViewModelProvider(requireActivity(), factory).get(EventViewModel.class);
    }

    private void setupRecyclerView() {
        eventAdapter = new EventAdapter(new ArrayList<>(), this);
        dailyEventsList.setLayoutManager(new LinearLayoutManager(getContext()));
        dailyEventsList.setAdapter(eventAdapter);
    }

    public void observeCalendarEvents() {
        // Events für den ausgewählten Tag beobachten
        eventViewModel.getEventsForSelectedDate().observe(getViewLifecycleOwner(), events -> {
            Log.d("CalenderFragment", "Events erhalten: " + (events != null ? events.size() : 0));
            if (events != null && !events.isEmpty()) {
                eventAdapter.setEvents(events);
                Log.d("CalenderFragment", "Events gesetzt in Adapter: " + events.size());
            } else {
                eventAdapter.setEvents(new ArrayList<>());
                Log.d("CalenderFragment", "Keine Events für das Datum");
            }
        });
    }

    private void setupListeners() {
        calendar.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(year, month, dayOfMonth);
            Date date = selectedDate.getTime();


            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
            Log.d("CalenderFragment", "Datum ausgewählt: " + sdf.format(date));

            onDateSelected(date);
        });
    }

    public void onDateSelected(Date time) {
        // Debug-Ausgabe
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
        Log.d("CalenderFragment", "onDateSelected aufgerufen für: " + sdf.format(time));

        // ViewModel über Datumsänderung informieren
        eventViewModel.setSelectedDate(time);

        // Events für das ausgewählte Datum laden
        eventViewModel.loadEventsForDate(time);

        // Optional: Datum in TextView anzeigen
        if (selectedDateText != null) {
            selectedDateText.setText("Events für " + sdf.format(time) + ":");
        }
    }

    public void refreshEvents() {
        if (eventViewModel != null) {
            Date currentDate = new Date(); // oder das aktuell ausgewählte Datum
            eventViewModel.loadEventsForDate(currentDate);
        }
    }

    @Override
    public void onDetailsButtonClick(Event event) {

    }
}