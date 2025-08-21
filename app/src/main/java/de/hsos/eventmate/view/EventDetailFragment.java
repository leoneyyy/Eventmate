// Package and imports remain the same, but you will need to import your generated binding class.
// For a layout named "event_details_fragment.xml", the class will be EventDetailsFragmentBinding.
package de.hsos.eventmate.view;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import de.hsos.eventmate.R;
import de.hsos.eventmate.databinding.DateTimeCardBinding;
import de.hsos.eventmate.databinding.EventDetailsFragmentBinding; // Import the generated binding class
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.EventDetailViewModel;
import de.hsos.eventmate.viewmodel.EventDetailViewModelFactory;
import de.hsos.eventmate.viewmodel.TaskViewModel;

public class EventDetailFragment extends Fragment {

    // --- Best Practice: Use a constant for the argument key ---
    private static final String ARG_EVENT_ID = "EVENT_ID";

    // --- Improvement: Use View Binding ---
    // This replaces all your TextView, RecyclerView, etc. member variables.
    private EventDetailsFragmentBinding binding;

    private EventDetailViewModel eventDetailViewModel;
    private TaskAdapter taskAdapter;
    private Integer eventId;

    private final SimpleDateFormat inputSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    // --- Efficiency: Create date formatter once ---
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());

    // Public no-argument constructor is still required
    public EventDetailFragment() {
    }



    // --- Best Practice: Use a static newInstance factory method to pass arguments ---
    public static EventDetailFragment newInstance(int eventId) {
        EventDetailFragment fragment = new EventDetailFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_EVENT_ID, eventId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Get arguments here, it's safer
        if (getArguments() != null) {
            eventId = getArguments().getInt(ARG_EVENT_ID, -1);
        } else {
            eventId = -1;
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = EventDetailsFragmentBinding.inflate(inflater, container, false);

        // 2. Zustand prüfen und ViewModel initialisieren
        if (eventId == -1) {
            Log.e("EventDetailFragment", "Ungültige EventID erhalten.");
            // Optional: Hier eine Fehlermeldung anzeigen oder zurücknavigieren
        } else {
            Log.d("EventDetailFragment", "EventID erhalten: " + eventId);

            // 3. ViewModel initialisieren, BEVOR Sie sie beobachten
            initializeViewModel(eventId);

            // 4. Dann die UI-Komponenten und Observer initialisieren
            setUpTaskList();
            observeViewModel();

            // Initialisierung der CardViews mit den Platzhaltern
            initializeCardViews();
        }

        // Die Root-View zurückgeben
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // It's good practice to interact with the Activity's UI in onViewCreated
        if (getActivity() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) getActivity();
            mainActivity.updateToolbar("Event Details", R.drawable.notifications);
        }
    }

    // --- Housekeeping: Clean up the binding reference to prevent memory leaks ---
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void initializeViewModel(Integer eventId) {
        EventDetailViewModelFactory factory = new EventDetailViewModelFactory(eventId, requireActivity().getApplication());
        eventDetailViewModel = new ViewModelProvider(this, factory).get(EventDetailViewModel.class);
    }

    // No need to pass views anymore, as they are accessible via the binding object
    private void initializeCardViews() {
        setUpCardView(binding.dueDate, "Datum", "Datum fehlt", R.drawable.calendar_month_24px);
        setUpCardView(binding.tasksLeft, "Aufgaben", "Aufgaben fehlen", R.drawable.assignment);
    }

    private void observeViewModel() {
        // Event data observer

        eventDetailViewModel.getEvent().observe(getViewLifecycleOwner(), event -> {
            if (event != null && binding != null) {
                Log.d("EventDetailFragment", "Event geladen: " + event.getTitle());

                binding.eventTitle.setText(event.getTitle());
                binding.descriptionText.setText(event.getDescription());
                binding.locationText.setText(event.getLocation());

                String dateString;
                Date eventDate = null; // Variable, um das geparste Datum zu speichern

                // Prüfen, ob der String nicht null oder leer ist
                if (event.getDateTime() != null && !event.getDateTime().isEmpty()) {
                    try {
                        // Parsen des Strings in ein Date-Objekt
                        eventDate = inputSdf.parse(event.getDateTime());
                    } catch (ParseException e) {
                        Log.e("EventDetailFragment", "Datum-String konnte nicht geparst werden: " + event.getDateTime(), e);
                    }
                }

                // Wenn das Parsen erfolgreich war, das Datum formatieren
                if (eventDate != null) {
                    dateString = sdf.format(eventDate);
                } else {
                    // Wenn der String null, leer oder nicht parsbar war
                    dateString = "Kein Datum festgelegt";
                }
                // ---- ENDE DES KORRIGIERTEN BEREICHS ----

                setUpCardView(binding.dueDate, "Datum", dateString, R.drawable.calendar_month_24px);

                String tasksLeftText = event.getTasks().size() + " Aufgaben";
                setUpCardView(binding.tasksLeft, "Aufgaben", tasksLeftText, R.drawable.assignment);
            }
        });

        // Task list observer
        eventDetailViewModel.getEventTasks().observe(getViewLifecycleOwner(), tasks -> {
            if (tasks != null) {
                Log.d("EventDetailFragment", "Tasks geladen: " + tasks.size());
                taskAdapter.setTasks(tasks);
            }
        });
    }

    private void setUpTaskList() {
        // Access RecyclerView through binding object
        binding.taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
        taskAdapter = new TaskAdapter(new ArrayList<>());
        binding.taskList.setAdapter(taskAdapter);
    }

    // Note: This helper now takes the included layout's binding object if you are using <include> tags with binding.
    // For simplicity, I am assuming the CardViews are directly in the fragment layout.
    // The View parameter can be kept if you are including the layout.
    private void setUpCardView(DateTimeCardBinding cardBinding, String title, String subtitle, int iconResource) {
        // This helper remains largely the same, but it's cleaner to use View Binding
        // on the included layout itself if possible.
        if (cardBinding != null) {
            cardBinding.cardTitle.setText(title);
            cardBinding.cardSubtitle.setText(subtitle);
            cardBinding.cardIcon.setImageResource(iconResource);
        }
    }
}