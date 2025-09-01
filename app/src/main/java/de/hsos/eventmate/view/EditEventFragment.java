/**
 * Fragment zum Bearbeiten eines Events.
 * Ermöglicht das Ändern von Titel, Beschreibung, Ort und Datum/Uhrzeit eines Events.
 * Speichert die Änderungen in der Datenbank über das ViewModel.
 * Verantowrtliche Person: Leon Schlender
 */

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
import de.hsos.eventmate.model.Event;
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


    /**
     * Statische Methode zum Erstellen einer neuen Instanz des Fragments mit der Event-ID als Argument.
     *
     * @param eventId Die ID des zu bearbeitenden Events.
     * @return Eine neue Instanz von EditEventFragment.
     */

    public static EditEventFragment newInstance(int eventId) {
        EditEventFragment fragment = new EditEventFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_EVENT_ID, eventId);
        fragment.setArguments(args);
        return fragment;
    }

    /**
     * onCreate
     * Liest die Event-ID aus den Argumenten aus.
     *
     * @param savedInstanceState Gespeicherter Zustand
     */

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            eventId = getArguments().getInt(ARG_EVENT_ID);
        }
    }


    /**
     * onCreateView
     * Inflatet das Layout und initialisiert die UI-Komponenten.
     *
     * @param inflater           LayoutInflater zum Inflaten der View
     * @param container          Container ViewGroup
     * @param savedInstanceState Gespeicherter Zustand
     * @return Die erstellte View
     */

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_edit_event, container, false);

        titleEditText = view.findViewById(R.id.edit_text_event_title);
        descriptionEditText = view.findViewById(R.id.edit_text_event_description);
        locationEditText = view.findViewById(R.id.edit_text_event_location);
        saveButton = view.findViewById(R.id.button_save_event);

        return view;
    }

    /**
     * onViewCreated
     * Initialisiert das ViewModel, setzt Observer und ClickListener.
     *
     * @param view               Die erstellte View
     * @param savedInstanceState Gespeicherter Zustand
     */

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        GroupViewModelFactory factory = new GroupViewModelFactory(eventId, requireActivity().getApplication());
        viewModel = new ViewModelProvider(this, factory).get(GroupViewModel.class);


        viewModel.getEvent().observe(getViewLifecycleOwner(), event -> {
            if (event != null) {
                currentEvent = event;
                populateUi(event);
            }
        });


        saveButton.setOnClickListener(v -> saveEventChanges());
    }

    /**
     * populateUi
     * Füllt die UI-Komponenten mit den Daten des Events.
     *
     * @param event Das zu bearbeitende Event.
     */
    private void populateUi(Event event) {
        titleEditText.setText(event.getTitle());
        descriptionEditText.setText(event.getDescription());
        locationEditText.setText(event.getLocation());

    }

    /**
     * saveEventChanges
     * Speichert die Änderungen des Events über das ViewModel und schließt das Fragment.
     */

    private void saveEventChanges() {
        if (currentEvent != null) {

            String newTitle = titleEditText.getText().toString();
            String newDescription = descriptionEditText.getText().toString();
            String newLocation = locationEditText.getText().toString();


            currentEvent.setTitle(newTitle);
            currentEvent.setDescription(newDescription);
            currentEvent.setLocation(newLocation);


            viewModel.updateEvent(currentEvent);


            getParentFragmentManager().popBackStack();
        }
    }
}
