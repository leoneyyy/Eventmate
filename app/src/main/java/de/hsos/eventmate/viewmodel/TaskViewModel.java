package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;

public class TaskViewModel extends AndroidViewModel {
 //  private Repository repository;
    private ITaskRepository taskRepository;
   private LiveData<List<Task>> eventTasks;
   private Integer eventID;
   private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public TaskViewModel(Application application, Integer eventID, ITaskRepository repository) {
     super(application);
     this.eventID = eventID;
     this.taskRepository = repository;

    // AppDataBase database = AppDataBase.getDatabase(application);
    // repository = new Repository(database);
     eventTasks = taskRepository.getAllTasks(eventID);

    }
    public LiveData<List<Task>> getEventTasks() {
     return eventTasks;
    }


    public void createTask( String description){

     Task task = new Task(this.eventID, description);
     taskRepository.saveTask(task);


    }

    public void deleteTask(Task task){
     taskRepository.deleteTask(task);
    }

    public void markTaskCompleted(Task task) {
     task.setCompleted(true);
     taskRepository.saveTask(task);
    }
   public  void assignTask(Task task, Integer userID){
     task.setAssignedToUserId(userID);
     taskRepository.saveTask(task);
   }
   public void updateTask(Task task){
        taskRepository.saveTask(task);
   }
    public void distributeTaskRandomly(Integer eventID) {
    // taskRepository.distributeTaskRandomly(eventID);
    }
}
