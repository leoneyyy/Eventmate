package de.hsos.eventmate.view.event;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButtonToggleGroup;

import de.hsos.eventmate.R;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.User;
import de.hsos.eventmate.view.MainActivity;
import de.hsos.eventmate.viewmodel.EventCreationViewModel;
import de.hsos.eventmate.viewmodel.EventViewModel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Fragment zum Erstellen eines neuen Events.
 * Verantwortlich für die Eingabe und Validierung der Event-Daten.
 * Kommuniziert mit dem EventCreationViewModel, um die Logik der Event-Erstellung zu
 * handhaben.
 * Verantwortliche Person: Leon Schlender und Lisa Addai
 */
public class EventCreationFragment extends Fragment {

    private EventCreationViewModel eventCreationViewModel;
    private EventViewModel eventViewModel;

    private EditText titleInput;
    private EditText descriptionInput;
    private EditText locationInput;
    private EditText participantInput;
    private EditText taskInput;
    private Spinner assignmentType;

    private Button saveButton;
    private Button datePickerButton;
    private Button timePickerButton;
    private Button addParticipantButton;
    private Button addTaskButton;

    private TextView resultTextViewDate;
    private TextView resultTextViewTime;
    private MaterialButtonToggleGroup assignmentTypeGroup;


    // This field is no longer needed, as the ViewModel will hold the state
    // private Calendar selectedDateTime;

    public EventCreationFragment(EventViewModel eventViewModel) {
        this.eventViewModel = eventViewModel;
    }

    public EventCreationFragment() {
        // Required empty public constructor
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // It's good practice to interact with the Activity's UI in onViewCreated

    }

    public void onResume() {

        super.onResume();
        if (getActivity() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) getActivity();
            mainActivity.updateToolbar("Event erstellen", 0, R.drawable.outline_close_24);
            mainActivity.showFab(false);
            mainActivity.setToolBarLeftIcon(v -> {
                getParentFragmentManager().popBackStack();
                mainActivity.updateToolbar("Home", 0, R.drawable.icon_profile_placeholder2);
                mainActivity.showFab(true);

            });

        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() {
            @Override
            public <T extends ViewModel> T create(Class<T> modelClass) {
                if (modelClass.isAssignableFrom(EventCreationViewModel.class)) {
                    // Make sure Repository.getInstance is available
                    return (T) new EventCreationViewModel(Repository.getInstance(requireContext()));
                }
                throw new IllegalArgumentException("Unbekannte ViewModel Klasse");
            }
        };
        eventCreationViewModel = new ViewModelProvider(this, factory).get(EventCreationViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.create_new_event_fragment, container, false);
        initalizeViews(view);


        // Observers for live data from the ViewModel
        observeViewModel();
        eventCreationViewModel.loadAllUsers(); // lädt alle User
        setupParticipantAutoComplete();

        datePickerButton.setOnClickListener(v -> showDatePickerDialog());
        timePickerButton.setOnClickListener(v -> showTimePickerDialog());

        saveButton.setOnClickListener(v -> saveEvent());
        // addParticipantButton.setOnClickListener(v -> addParticipantToList());
        addTaskButton.setOnClickListener(v -> addTaskToList());
        assignmentTypeGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                String assignmentType = "";
                if (checkedId == R.id.random) {
                    assignmentType = "random";
                } else if (checkedId == R.id.assign) {
                    assignmentType = "assign";
                } else if (checkedId == R.id.selfSelection) {
                    assignmentType = "SelfSelection";

                } else {
                    //
                }
                eventCreationViewModel.updateAssignmentType(assignmentType);

            }
        });

        return view;
    }

    private void initalizeViews(View view) {

        titleInput = view.findViewById(R.id.titleInput);
        descriptionInput = view.findViewById(R.id.descriptionInput);
        locationInput = view.findViewById(R.id.locationInput);
        participantInput = view.findViewById(R.id.participantInput);
        taskInput = view.findViewById(R.id.taskInput);

        datePickerButton = view.findViewById(R.id.datePickerButton);
        timePickerButton = view.findViewById(R.id.timePickerButton);
        addParticipantButton = view.findViewById(R.id.addParticipantButton);
        addTaskButton = view.findViewById(R.id.addTaskButton);
        saveButton = view.findViewById(R.id.save_button);


        resultTextViewDate = view.findViewById(R.id.resultTextViewDate);
        resultTextViewTime = view.findViewById(R.id.resultTextViewTime);

        assignmentTypeGroup = view.findViewById(R.id.assignmentTypeGroup);
    }

    public void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(), (view, year1, monthOfYear, dayOfMonth) -> {
            Calendar newDate = Calendar.getInstance();
            newDate.set(Calendar.YEAR, year1);
            newDate.set(Calendar.MONTH, monthOfYear);
            newDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // NEU: Wir senden das ausgewählte Datum direkt an die ViewModel.
            eventCreationViewModel.updateDateTime(newDate.getTime());

            String dateString = dayOfMonth + "." + (monthOfYear + 1) + "." + year1;
            resultTextViewDate.setText("Ausgewähltes Datum: " + dateString);
        }, year, month, day);

        datePickerDialog.show();
    }

    public void showTimePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(requireContext(), (view, hourOfDay, minute1) -> {
            // Wir verwenden das aktuelle Datum, das bereits in der ViewModel gespeichert ist, oder ein neues.
            Date existingDate = eventCreationViewModel.getDateTime();
            Calendar newDateTime = Calendar.getInstance();
            if (existingDate != null) {
                newDateTime.setTime(existingDate);
            }
            newDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
            newDateTime.set(Calendar.MINUTE, minute1);
            newDateTime.set(Calendar.SECOND, 0);
            newDateTime.set(Calendar.MILLISECOND, 0);

            // NEU: Wir senden die aktualisierte Uhrzeit an die ViewModel.
            eventCreationViewModel.updateDateTime(newDateTime.getTime());

            String timeString = String.format("%02d:%02d", hourOfDay, minute1);
            resultTextViewTime.setText("Ausgewählte Uhrzeit: " + timeString);
        }, hour, minute, true);

        timePickerDialog.show();
    }

    /* private void addParticipantToList() {
         String participant = participantInput.getText().toString().trim();
         if (!participant.isEmpty()) {
             eventCreationViewModel.addParticipant(participant);
         }
         participantInput.setText("");
     }*/
    private void setupParticipantAutoComplete() {
        eventCreationViewModel.getAllUsers().observe(getViewLifecycleOwner(), users -> {
            List<String> userNames = new ArrayList<>();
            for (User user : users) userNames.add(user.getUsername());

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    requireContext(),
                    android.R.layout.simple_dropdown_item_1line,
                    userNames
            );
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) participantInput;
            autoCompleteTextView.setAdapter(adapter);

            autoCompleteTextView.setOnItemClickListener((parent, view, position, id) -> {
                String selected = (String) parent.getItemAtPosition(position);
                User selectedUser = users.stream()
                        .filter(u -> u.getUsername().equals(selected))
                        .findFirst()
                        .orElse(new User(selected)); // fallback
                eventCreationViewModel.addParticipant(selectedUser);
                autoCompleteTextView.setText("");
            });
        });
    }

    private void addTaskToList() {
        String task = taskInput.getText().toString().trim();
        if (!task.isEmpty()) {
            eventCreationViewModel.addTask(task);
        }
        taskInput.setText("");
    }

    private void observeViewModel() {
        eventCreationViewModel.error.observe(getViewLifecycleOwner(), errorMessage -> {
            if (errorMessage != null) {
                switch (errorMessage) {
                    case "Titel darf nicht leer sein":
                        titleInput.setError(errorMessage);
                        break;
                    case "Bitte wählen sie ein Datum":
                        resultTextViewDate.setText(errorMessage);
                        Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_SHORT).show();
                        break;
                    default:
                        Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_SHORT).show();
                        break;
                }
            }
        });
    }

    private void saveEvent() {
        // NEU: Das Fragment sendet ALLE Daten auf einmal an die ViewModel,
        // bevor die Erstellung angestoßen wird. Die ViewModel macht dann die Validierung.
        eventCreationViewModel.updateTitle(titleInput.getText().toString());
        eventCreationViewModel.updateDescription(descriptionInput.getText().toString());
        eventCreationViewModel.updateLocation(locationInput.getText().toString());
        eventCreationViewModel.updateParticipants(eventCreationViewModel.getParticipants().getValue());
        eventCreationViewModel.updateTasks(eventCreationViewModel.getTasks().getValue());

        // Anstatt das Datum hier zu prüfen, übergeben wir einfach den Wert.
        // Die ViewModel ist dafür zuständig, zu prüfen, ob der Wert null ist.
        eventCreationViewModel.updateDateTime(eventCreationViewModel.getDateTime());

        // Die Logik für die Erstellung wird nun komplett in der ViewModel ausgeführt.
        eventCreationViewModel.createEvent();
        if (getParentFragmentManager().getBackStackEntryCount() > 0) {
            getParentFragmentManager().popBackStack();
        }

        //dismiss(); //die logik dafür eig in das viewmodel
    }
}
