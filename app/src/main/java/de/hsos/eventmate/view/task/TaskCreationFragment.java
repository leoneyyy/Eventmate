package de.hsos.eventmate.view.task;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import de.hsos.eventmate.R;
import de.hsos.eventmate.view.MainActivity;
import de.hsos.eventmate.view.event.EventCreationFragment;
import de.hsos.eventmate.viewmodel.TaskViewModel;

public class TaskCreationFragment extends Fragment {
    private EditText titleInput;
    private EditText descriptionInput;

    private Button saveButton;
    private Button datePickerButton;
    private Button timePickerButton;

    private TaskViewModel taskViewModel;

    private TextView resultTextViewDate;
    private TextView resultTextViewTime;
    private EventCreationFragment eventCreationFragment;

    public TaskCreationFragment(TaskViewModel taskViewModel) {
        this.taskViewModel = taskViewModel;
    }
public TaskCreationFragment(){}


    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.create_new_task_fragment, container, false);


        initalizeViews(view);

        datePickerButton.setOnClickListener(v -> eventCreationFragment.showDatePickerDialog());
        timePickerButton.setOnClickListener(v -> eventCreationFragment.showTimePickerDialog());

        //saveButton.setOnClickListener(v -> saveTask());

    return view;

    }
    private void initalizeViews(View view) {

        titleInput = view.findViewById(R.id.titleInput);
        descriptionInput = view.findViewById(R.id.descriptionInput);


        datePickerButton = view.findViewById(R.id.datePickerButton);
        timePickerButton = view.findViewById(R.id.timePickerButton);
        saveButton = view.findViewById(R.id.save_button);


        resultTextViewDate = view.findViewById(R.id.resultTextViewDate);
        resultTextViewTime = view.findViewById(R.id.resultTextViewTime);

    }


    public void onResume(){

        super.onResume();
        if (getActivity() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) getActivity();
            mainActivity.updateToolbar("Task erstellen", 0,R.drawable.outline_close_24);
            mainActivity.showFab(false);
            mainActivity.setToolBarLeftIcon(v -> {
                getParentFragmentManager().popBackStack();
                mainActivity.updateToolbar("Aufgaben", 0,0);
                mainActivity.showFab(true);

            });

        }
    }

/*
    private void saveTask() {

        taskViewModel.updateTitle(titleInput.getText().toString());
        taskViewModel.updateDescription(descriptionInput.getText().toString());



        taskViewModel.updateDateTime(eventCreationViewModel.getDateTime());

        // Die Logik für die Erstellung wird nun komplett in der ViewModel ausgeführt.
        taskViewModel.createTask();
        if(getParentFragmentManager().getBackStackEntryCount()>0){
            getParentFragmentManager().popBackStack();
        }

        //dismiss(); //die logik dafür eig in das viewmodel
    }
*/
}

