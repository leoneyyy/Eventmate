package de.hsos.eventmate.view.task;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.util.Calendar;
import java.util.Date;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.view.MainActivity;
import de.hsos.eventmate.view.navigation.Navigator;
import de.hsos.eventmate.view.navigation.UIController;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModelFactory;

public class TaskCreationFragment extends Fragment {


    private EditText descriptionInput;
    private Button saveButton;
    private Button datePickerButton;
    private Button timePickerButton;
    private TextView resultTextViewDate;
    private TextView resultTextViewTime;

    private TaskViewModel taskViewModel;
    private int eventId;

    private Date selectedDateTime;
    private Navigator navigator;
    private UIController uiController;

    public TaskCreationFragment(TaskViewModel taskViewModel) {
        this.taskViewModel = taskViewModel;
    }

    /*public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof UIController) {
            uiController = (UIController) context;
        }
        if (context instanceof Navigator) {
            navigator = (Navigator) context;
        } else {
            throw new IllegalStateException("Activity must implement Navigator");
        }
    }*/



    public TaskCreationFragment() {}

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TaskViewModelFactory factory = new TaskViewModelFactory(requireActivity().getApplication(),1);
        taskViewModel = new ViewModelProvider(this, factory).get(TaskViewModel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.create_new_task_fragment, container, false);

        initializeViews(view);
        setListeners();

        return view;
    }

    private void initializeViews(View view) {
        descriptionInput = view.findViewById(R.id.descriptionInput);
        datePickerButton = view.findViewById(R.id.datePickerButton);
        timePickerButton = view.findViewById(R.id.timePickerButton);
        saveButton = view.findViewById(R.id.save_button);
        resultTextViewDate = view.findViewById(R.id.resultTextViewDate);
        resultTextViewTime = view.findViewById(R.id.resultTextViewTime);
    }

    private void setListeners() {
        datePickerButton.setOnClickListener(v -> showDatePickerDialog());
        timePickerButton.setOnClickListener(v -> showTimePickerDialog());

        saveButton.setOnClickListener(v -> saveTask());
    }

    private void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(),
                (view, year1, monthOfYear, dayOfMonth) -> {
                    Calendar newDate = Calendar.getInstance();
                    newDate.set(Calendar.YEAR, year1);
                    newDate.set(Calendar.MONTH, monthOfYear);
                    newDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                    if (selectedDateTime != null) {
                        Calendar tempCal = Calendar.getInstance();
                        tempCal.setTime(selectedDateTime);
                        newDate.set(Calendar.HOUR_OF_DAY, tempCal.get(Calendar.HOUR_OF_DAY));
                        newDate.set(Calendar.MINUTE, tempCal.get(Calendar.MINUTE));
                    }

                    taskViewModel.updateDateTime(newDate.getTime());
                    resultTextViewDate.setText("Ausgewähltes Datum: " + dayOfMonth + "." + (monthOfYear + 1) + "." + year1);
                }, year, month, day);

        datePickerDialog.show();
    }

    private void showTimePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(requireContext(),
                (view, hourOfDay, minute1) -> {
                    Calendar newTime = Calendar.getInstance();
                    if (selectedDateTime != null) {
                        newTime.setTime(selectedDateTime);
                    }
                    newTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    newTime.set(Calendar.MINUTE, minute1);
                    newTime.set(Calendar.SECOND, 0);
                    newTime.set(Calendar.MILLISECOND, 0);

                    taskViewModel.updateDateTime(newTime.getTime());
                    resultTextViewTime.setText(String.format("Ausgewählte Uhrzeit: %02d:%02d", hourOfDay, minute1));
                }, hour, minute, true);

        timePickerDialog.show();
    }

    public void onResume(){

        super.onResume();


        //uiController.updateToolbar("Task erstellen", 0,0);
        //uiController.showFab(false);


      // uiController.updateToolbar("Task erstellen", 0,0);

     // navigator.navigateBack();
        if (getActivity() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) getActivity();
            mainActivity.updateToolbar("Task erstellen", 0,0);
            mainActivity.showFab(false);
            mainActivity.setToolBarLeftIcon(v -> {
                getParentFragmentManager().popBackStack();
                mainActivity.updateToolbar("Aufgaben", 0,0);
                mainActivity.showFab(true);

            });

        }
    }


    private void saveTask() {




       taskViewModel.updateDescription(descriptionInput.getText().toString());
       //taskViewModel.updateDateTime(taskViewModel.getDateTime());
        taskViewModel.createTask();

        Toast.makeText(requireContext(), "Task gespeichert", Toast.LENGTH_SHORT).show();
        Log.e("TaskCreationFragment", "Task gespeichert");

        if (getParentFragmentManager().getBackStackEntryCount() > 0) {
            getParentFragmentManager().popBackStack();
        }
    }
}
