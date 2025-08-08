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

import de.hsos.eventmate.viewmodel.EventViewModel;

public class EventCreationFragment extends Fragment {

    private EventViewModel eventViewModel;
    private EditText titleInput;
    private EditText descriptionInput;
    private DatePicker datePicker;
    private TimePicker timePicker;

    private EditText locationInput;
    private Spinner assignmentType;

    private Button saveButton;

   //private ParticipantSelector participantSelector?





    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return null;
    }

    public void saveEvent(){

    }
}
