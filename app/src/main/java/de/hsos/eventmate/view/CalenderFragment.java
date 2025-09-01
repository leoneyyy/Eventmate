/**
 *
 * Fragment zur Anzeige eines Kalenders und der zugehörigen Events.
 * Ermöglicht die Auswahl eines Datums und zeigt die Events für dieses Datum in einer Liste an.
 * Implementiert das EventClickListener Interface, um auf Klicks auf Events zu reagieren.
 * Verantwortliche Person: Leon Schlender
 */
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
import de.hsos.eventmate.view.navigation.AppNavigator;
import de.hsos.eventmate.view.navigation.Navigator;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.GenericViewModelFactory;

public class CalenderFragment extends Fragment implements EventClickListener {
    private EventViewModel eventViewModel;
    private CalendarView calendar;
    private RecyclerView dailyEventsList;
    private EventAdapter eventAdapter;
    private Navigator navigator;

    private TextView selectedDateText;


    /** onCreateView
     * Initialisiert die View des Fragments, setzt die ViewModel, RecyclerView, Listener und Observer auf
     * @param inflater LayoutInflater zum Inflaten der View
     * @param container Container ViewGroup
     * @param savedInstanceState Gespeicherter Zustand
     * @return Die erstellte View
     **/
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
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        navigator = new AppNavigator(this);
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

    /** RecyclerView Setup
     * Initialisiert den RecyclerView mit einem LinearLayoutManager und setzt den EventAdapter
     *
     **/
    private void setupRecyclerView() {
        eventAdapter = new EventAdapter(new ArrayList<>(), this);
        dailyEventsList.setLayoutManager(new LinearLayoutManager(getContext()));
        dailyEventsList.setAdapter(eventAdapter);
    }

    /** Observer Setup
     * Beobachtet Änderungen in den Events für das ausgewählte Datum und aktualisiert den Adapter entsprechend
     **/

    public void observeCalendarEvents() {
        // Events für den ausgewählten Tag beobachten
        eventViewModel.getEventsForSelectedDate().observe(getViewLifecycleOwner(), events -> {
            if (events != null && !events.isEmpty()) {
                eventAdapter.setEvents(events);
            } else {
                eventAdapter.setEvents(new ArrayList<>());
            }
        });
    }

    /** Listener Setup
     * Setzt den OnDateChangeListener für die CalendarView, um auf Datumsauswahlen zu reagieren
     **/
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


    /** Datumsauswahl Handler
     * Wird aufgerufen, wenn ein Datum in der CalendarView ausgewählt wird
     * Informiert das ViewModel über die Änderung und lädt die Events für das ausgewählte Datum
     *
     * @param time Das ausgewählte Datum
     **/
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

    /** Events aktualisieren
     * Lädt die Events für das aktuell ausgewählte Datum neu
     **/
    public void refreshEvents() {
        if (eventViewModel != null) {
            Date currentDate = new Date(); // oder das aktuell ausgewählte Datum
            eventViewModel.loadEventsForDate(currentDate);
        }
    }

    /** Event Click Handler
     * Wird aufgerufen, wenn ein Event in der Liste angeklickt wird
     * Aktuell noch nicht implementiert
     *
     * @param event Das angeklickte Event
     **/
    @Override
    public void onDetailsButtonClick(Event event) {
        navigator.openEventDetails(event.getEventId());

    }
}