package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;

public class TaskViewModel extends AndroidViewModel {
   private Repository repository;
   private LiveData<List<Task>> eventTasks;
   private Integer eventID;
   private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public TaskViewModel(Application application, Integer eventID) {
     super(application);
     this.eventID = eventID;
     AppDataBase database = AppDataBase.getDatabase(application);
     repository = new Repository(database);
     eventTasks = repository.getAllTasks(eventID);

    }
    public LiveData<List<Task>> getEventTasks() {
     return eventTasks;
    }


    public void createTask( String description){

     Task task = new Task(this.eventID, description);
     repository.saveTask(task);


    }

    public void deleteTask(Task task){
     repository.deleteTask(task);
    }

    public void markTaskCompleted(Task task) {
     task.setCompleted(true);
     repository.saveTask(task);
    }
   public  void assignTask(Task task, Integer userID){
     task.setAssignedToUserId(userID);
     repository.saveTask(task);
   }
    public void distributeTaskRandomly(Integer eventID) {
     repository.distributeTaskRandomly(eventID);
    }
}
