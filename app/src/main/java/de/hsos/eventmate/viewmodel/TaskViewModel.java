package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.MutableLiveData;

import java.util.List;

import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;

public class TaskViewModel {
   private Repository repository;
   private MutableLiveData<List<Task>> eventTasks;

    public TaskViewModel(Application application) {

    }

    public void loadTaskForEvent(int eventID) {

    }
    public void createTask(int eventID, String description){

    }
    public void assignTask(Task task, int userID){}
    public void deleteTask(Task task){}

    public void markTaskCompleted(Task task) {
    }
}
