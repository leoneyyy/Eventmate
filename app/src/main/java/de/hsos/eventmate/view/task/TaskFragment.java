package de.hsos.eventmate.view.task;
/*Lisa*/
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import de.hsos.eventmate.R;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModelFactory;

public class TaskFragment extends Fragment {
    private TaskViewModel taskViewModel;
    private TaskAdapter taskAdapter;
    private RecyclerView taskList;
    private Integer userId;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.task_fragment, container, false);
        taskList = view.findViewById(R.id.taskList);

        userId=getLoggedInUser();

        if(userId!=null) {
            initializeViewModel(userId);
            setUpTaskListForUser(userId);
           observeTasksForUser();
        }else{
            Log.e("TaskFragment", "Ungültige UserID erhalten.");
        }

        return view;

    }

    private void initializeViewModel(Integer userId) {
        TaskViewModelFactory factory = new TaskViewModelFactory(requireActivity().getApplication(), userId);
        taskViewModel = new ViewModelProvider(this, factory).get(TaskViewModel.class);
    }

    private Integer getLoggedInUser() {

        return 1; // Hier sollte die Logik für die Authentifizierung stehen
    }


    private void setUpTaskListForUser(Integer userID){
        // Access RecyclerView through binding object
        taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
        taskAdapter = new TaskAdapter(new ArrayList<>(), TaskAdapter.Mode.USER);
        taskList.setAdapter(taskAdapter);

        taskAdapter.setOnTaskUpdateListener(task -> {
            taskViewModel.markTaskCompleted(task);
        });

        // Beobachten, wenn sich die DB-Daten ändern

    }

    private void observeTasksForUser() {
        taskViewModel.getUserTasks().observe(getViewLifecycleOwner(), tasks -> {
            if (tasks != null) {
                Log.d("TaskFragment", "Tasks geladen: " + tasks.size());
                taskAdapter.setTasks(tasks);
            }
        });
    }



   /* private void observeTasksForUser() {
        taskViewModel.getCombinedTasks().observe(getViewLifecycleOwner(), combindedTasks -> {
            // Wenn liste sich ändert wird der Adapter benschrichtig und die RecyclerView aktualisiert

        });
    }*/
}

