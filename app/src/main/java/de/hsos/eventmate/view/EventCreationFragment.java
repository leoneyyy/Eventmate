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

import androidx.fragment.app.Fragment;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.EventViewModel;

import androidx.fragment.app.DialogFragment;

import java.util.Calendar;


public class EventCreationFragment extends DialogFragment {

    private EventViewModel eventViewModel;
    private EditText titleInput;
    private EditText descriptionInput;
    private DatePicker datePicker;
    private TimePicker timePicker;

    private EditText locationInput;
    private Spinner assignmentType;

    private Button saveButton;
    private Button datePickerButton;
    private Button timePickerButton;
    private Button closeButton;

    private TextView resultTextViewTime;
    private TextView resultTextViewDate;

   private Calendar selectedDateTime;

   //private ParticipantSelector participantSelector?


public EventCreationFragment(EventViewModel eventViewModel){
    this.eventViewModel=eventViewModel;

}


@Override
public void onStart(){

    super.onStart();
    getDialog().getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.MATCH_PARENT);

}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.create_new_event_fragment, container, false);

        titleInput = view.findViewById(R.id.titleInput);
        descriptionInput = view.findViewById(R.id.descriptionInput);
        datePickerButton = view.findViewById(R.id.datePickerButton);
        timePickerButton = view.findViewById(R.id.timePickerButton);
        locationInput = view.findViewById(R.id.locationInput);
       // assignmentType = view.findViewById(R.id.assignmentType);
        saveButton = view.findViewById(R.id.save_button);
        closeButton=view.findViewById(R.id.closeButton);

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

        saveButton.setOnClickListener(v -> {


            String title = titleInput.getText().toString();
            String location = locationInput.getText().toString();

            if(!title.isEmpty()){
              int currentUserId=1;
           //    Event event=new Event.Builder(title,datePicker,location,assignmentType,currentUserId).build();
              //  eventViewModel.createEvent(event);
               dismiss(); //evtl nicht benötigt, dann erbt die klasse einfach von fragment
            }else{
                titleInput.setError("Titel darf nicht leer sein");
            }

        });
        return view;


    }

   private void showDatePickerDialog() {
    final Calendar calendar=Calendar.getInstance();
    int year=calendar.get(Calendar.YEAR);
    int month=calendar.get(Calendar.MONTH);
    int day=calendar.get(Calendar.DAY_OF_MONTH);

    DatePickerDialog datePickerDialog=new DatePickerDialog(requireContext(), (view, year1, monthOfYear, dayOfMonth) -> {
    String dateString=dayOfMonth+"."+(monthOfYear+1)+"."+year1;
    resultTextViewDate.setText("Ausgewähltes Datum"+dateString);
            },year,month,day);

    datePickerDialog.show();
   }

   //erstes Argument: require context gibt den aktuellen kontext der Activity zurück
    //zweite Argument:hourOfDay; minute1, vom benutzer ausgewählte stunde und minute
    //ab Drittem Argument: hour,minute,true legen Startuhrzeitfest die als erstes angezeigt wird wenn der nutzer den Dialog öffnet
   private void showTimePickerDialog() {
       final Calendar calendar=Calendar.getInstance();
       int hour=calendar.get(Calendar.HOUR_OF_DAY);
       int minute=calendar.get(Calendar.MINUTE);
       TimePickerDialog timePickerDialog=new TimePickerDialog(requireContext(), (view, hourOfDay, minute1) -> {
           String timeString=String.format("%02d:%02d",hourOfDay,minute1);
           resultTextViewTime.setText("Ausgewählte Uhrzeit"+timeString);
           },hour,minute,true);
       timePickerDialog.show();
       }


   }


