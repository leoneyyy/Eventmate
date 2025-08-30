package de.hsos.eventmate.view;



import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Event; // Du musst deine Event-Klasse importieren
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.GroupViewModel;
import de.hsos.eventmate.viewmodel.GroupViewModelFactory;

public class EditEventFragment extends Fragment {

    private static final String ARG_EVENT_ID = "EVENT_ID";

    private GroupViewModel viewModel;
    private Integer eventId;
    private Event currentEvent;

    private EditText titleEditText;
    private EditText descriptionEditText;
    private EditText locationEditText;
    private Button saveButton;

    public static EditEventFragment newInstance(int eventId) {
        EditEventFragment fragment = new EditEventFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_EVENT_ID, eventId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            eventId = getArguments().getInt(ARG_EVENT_ID);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Erstelle ein Layout für dieses Fragment, z.B. fragment_edit_event.xml
        View view = inflater.inflate(R.layout.fragment_edit_event, container, false);

        titleEditText = view.findViewById(R.id.edit_text_event_title);
        descriptionEditText = view.findViewById(R.id.edit_text_event_description);
        locationEditText = view.findViewById(R.id.edit_text_event_location);
        saveButton = view.findViewById(R.id.button_save_event);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ViewModel initialisieren (gleiches wie im GroupFragment)
        GroupViewModelFactory factory = new GroupViewModelFactory(eventId, requireActivity().getApplication());
        viewModel = new ViewModelProvider(this, factory).get(GroupViewModel.class);

        // Event-Daten beobachten und UI füllen
        viewModel.getEvent().observe(getViewLifecycleOwner(), event -> {
            if (event != null) {
                currentEvent = event; // Das aktuelle Event-Objekt speichern
                populateUi(event);
            }
        });

        // Klick-Listener für den Speicher-Button
        saveButton.setOnClickListener(v -> saveEventChanges());
    }

    private void populateUi(Event event) {
        titleEditText.setText(event.getTitle());
        descriptionEditText.setText(event.getDescription());
        locationEditText.setText(event.getLocation());
        // Hier könntest du auch Datum/Uhrzeit setzen, falls du dafür Felder hast
    }

    private void saveEventChanges() {
        if (currentEvent != null) {
            // Die neuen Werte aus den Eingabefeldern holen
            String newTitle = titleEditText.getText().toString();
            String newDescription = descriptionEditText.getText().toString();
            String newLocation = locationEditText.getText().toString();

            // Das Event-Objekt aktualisieren
            currentEvent.setTitle(newTitle);
            currentEvent.setDescription(newDescription);
            currentEvent.setLocation(newLocation);

            // Die Update-Methode im ViewModel aufrufen
            viewModel.updateEvent(currentEvent);

            // Zurück zum Detail-Fragment navigieren
            getParentFragmentManager().popBackStack();
        }
    }
}
