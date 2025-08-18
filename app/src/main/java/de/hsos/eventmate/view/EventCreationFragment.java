package de.hsos.eventmate.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TimePicker;

import androidx.fragment.app.Fragment;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.EventViewModel;

import androidx.fragment.app.DialogFragment;


public class EventCreationFragment extends DialogFragment {

    private EventViewModel eventViewModel;
    private EditText titleInput;
    private EditText descriptionInput;
    private DatePicker datePicker;
    private TimePicker timePicker;

    private EditText locationInput;
    private Spinner assignmentType;

    private Button saveButton;

   //private ParticipantSelector participantSelector?


public EventCreationFragment(EventViewModel eventViewModel){
    this.eventViewModel=eventViewModel;

}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.create_new_event_fragment, container, false);

        titleInput = view.findViewById(R.id.titleInput);
        descriptionInput = view.findViewById(R.id.descriptionInput);
        datePicker = view.findViewById(R.id.datePicker);
        timePicker = view.findViewById(R.id.timePicker);
        locationInput = view.findViewById(R.id.locationInput);
        assignmentType = view.findViewById(R.id.assignmentType);
        saveButton = view.findViewById(R.id.saveButton);


        saveButton.setOnClickListener(v -> {


            String title = titleInput.getText().toString();
            String location = locationInput.getText().toString();

            if(!title.isEmpty()){
               Event event=new Event.Builder(title,datePicker,location,assignmentType,currentUserId).build();
                eventViewModel.createEvent(event);
               dismiss();
            }else{
                titleInput.setError("Titel darf nicht leer sein");
            }

        });
        return view;


    }

    public void saveEvent(){

    }

}
