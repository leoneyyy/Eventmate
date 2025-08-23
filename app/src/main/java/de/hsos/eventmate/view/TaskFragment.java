package de.hsos.eventmate.view;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import de.hsos.eventmate.viewmodel.TaskViewModel;

public class TaskFragment extends Fragment {
    private TaskViewModel viewModel;
    private TaskAdapter taskAdapter;
    private RecyclerView taskList;
    private Integer userId;



    private void setUpTaskListForUser(Integer userID){
        // Access RecyclerView through binding object
       taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
        taskAdapter = new TaskAdapter(new ArrayList<>(),"ㅤ");
       taskList.setAdapter(taskAdapter);
    }
}
