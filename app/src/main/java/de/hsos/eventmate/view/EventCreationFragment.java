package de.hsos.eventmate.view;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import de.hsos.eventmate.R;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.EventCreationViewModel;
import de.hsos.eventmate.viewmodel.EventViewModel;

import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import java.util.Calendar;


public class EventCreationFragment extends DialogFragment {

    private EventViewModel eventViewModel;
    private EventCreationViewModel eventCreationViewModel;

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
    private Button closeButton;

    private TextView resultTextViewTime;
    private TextView resultTextViewDate;

    private Calendar selectedDateTime;

    //private ParticipantSelector participantSelector?

    public EventCreationFragment(EventViewModel eventViewModel) {
        this.eventViewModel = eventViewModel;

    }

    public EventCreationFragment() {

    }



    @Override
    public void onStart() {
        //Stellt sicher, dass der Dialog die volle Breite und Höhe des Bildschirms einnimmt
        //ViewGroup.LayoutParams.MATCH_PARENT sorgt dafür, dass der Dialog die volle Breite und Höhe des Bildschirms einnimmt
        //getDialog() gibt den Dialog zurück, der von diesem Fragment angezeigt wird
        //getDialog().getWindow() gibt das Fenster des Dialogs zurück
        //getDialog().getWindow().setLayout() setzt die Größe des Dialogs auf die volle Breite und Höhe des Bildschirms
        //super.onStart() ruft die onStart-Methode der Superklasse auf, um sicherzustellen, dass die Basisklasse ihre eigenen Start-Logik ausführt
        //Dies ist wichtig, um sicherzustellen, dass der Dialog korrekt initialisiert wird und alle notwendigen Ressourcen geladen werden
        //ohne diese Zeile könnte es zu Problemen kommen, wenn der Dialog nicht richtig angezeigt wird oder nicht die erwartete Größe hat

        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            );
        }

    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() {
            @Override
            public <T extends ViewModel> T create(Class<T> modelClass) {
                if (modelClass.isAssignableFrom(EventCreationViewModel.class)) {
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

        titleInput = view.findViewById(R.id.titleInput);
        descriptionInput = view.findViewById(R.id.descriptionInput);
        datePickerButton = view.findViewById(R.id.datePickerButton);
        timePickerButton = view.findViewById(R.id.timePickerButton);
        addParticipantButton = view.findViewById(R.id.addParticipantButton);
        addTaskButton = view.findViewById(R.id.addTaskButton);
        locationInput = view.findViewById(R.id.locationInput);
        participantInput = view.findViewById(R.id.participantInput);
        taskInput = view.findViewById(R.id.taskInput);

        // assignmentType = view.findViewById(R.id.assignmentType);
        saveButton = view.findViewById(R.id.save_button);
        closeButton = view.findViewById(R.id.closeButton);

        resultTextViewDate = view.findViewById(R.id.resultTextViewDate);
        resultTextViewTime = view.findViewById(R.id.resultTextViewTime);

        observeViewModel();

        datePickerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        timePickerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTimePickerDialog();
            }
        });


        closeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveEvent();
            }
        });

        addParticipantButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                addParticipantToList();
            }
        });

            addTaskButton.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    addTaskToList();
                }

        });


        return view;
    }

    private void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(), (view, year1, monthOfYear, dayOfMonth) -> {
            if (selectedDateTime == null) selectedDateTime = Calendar.getInstance();
            selectedDateTime.set(Calendar.YEAR, year1);
            selectedDateTime.set(Calendar.MONTH, monthOfYear);
            selectedDateTime.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            String dateString = dayOfMonth + "." + (monthOfYear + 1) + "." + year1;
            resultTextViewDate.setText("Ausgewähltes Datum: " + dateString);
        }, year, month, day);

        datePickerDialog.show();
    }

    private void showTimePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(requireContext(), (view, hourOfDay, minute1) -> {
            if (selectedDateTime == null) selectedDateTime = Calendar.getInstance();
            selectedDateTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
            selectedDateTime.set(Calendar.MINUTE, minute1);
            selectedDateTime.set(Calendar.SECOND, 0);
            selectedDateTime.set(Calendar.MILLISECOND, 0);

            String timeString = String.format("%02d:%02d", hourOfDay, minute1);
            resultTextViewTime.setText("Ausgewählte Uhrzeit: " + timeString);
        }, hour, minute, true);

        timePickerDialog.show();
    }

    private void addParticipantToList() {
    String participant = participantInput.getText().toString().trim();
    if (!participant.isEmpty()) {
        eventCreationViewModel.addParticipant(participant);
    }
    participantInput.setText("");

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

       //Daten aus den LiveData Objekten des eventCreationViewModel beobachten
       eventCreationViewModel.getTitle().observe(getViewLifecycleOwner(), title -> {
           if (title != null) {
               titleInput.setText(title);
           }
       });
    }
    private void saveEvent() {
        //ToDo:
//Logik muss in das eventviewmodel
        eventCreationViewModel.updateTitle(titleInput.getText().toString());
        eventCreationViewModel.updateDescription(descriptionInput.getText().toString());
        eventCreationViewModel.updateLocation(locationInput.getText().toString());
        eventCreationViewModel.updateParticipants(eventCreationViewModel.getParticipants().getValue());
        eventCreationViewModel.updateTasks(eventCreationViewModel.getTasks().getValue());

        if (selectedDateTime != null) {
            eventCreationViewModel.updateDateTime(selectedDateTime.getTime());
        } else {
            // Wenn kein Datum ausgewählt wurde, wird eine Fehlermeldung angezeigt
            resultTextViewDate.setText("Bitte Datum & Uhrzeit wählen");
            return;
        }

        eventCreationViewModel.createEvent();

        dismiss();

        /*
        String title = titleInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        String location = locationInput.getText().toString().trim();
        String participant = participantInput.getText().toString().trim();
        String task = taskInput.getText().toString().trim();


        if (title.isEmpty()) {
            titleInput.setError("Titel darf nicht leer sein");
            return;
        }

        if (selectedDateTime == null) {
            if (resultTextViewDate != null) {
                resultTextViewDate.setText("Bitte Datum & Uhrzeit wählen");
            }
            return;
        }

        String dateTimeString = new java.text.SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
                .format(selectedDateTime.getTime());

        Event event = new Event.Builder(title, dateTimeString, location, "Allgemein", 1)
                .description(description)
                .build();

        eventViewModel.createEvent(event);

        dismiss();*/
    }



}


