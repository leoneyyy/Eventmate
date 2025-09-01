package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.IUserRepository;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;

public class TaskViewModel extends AndroidViewModel {
 //  private Repository repository;
    private ITaskRepository taskRepository;
    private IUserRepository userRepository;
   private LiveData<List<Task>> eventTasks;
   private LiveData<List<Task>> userTasks;
   private Integer eventID;
   private final MutableLiveData<String> description = new MutableLiveData<>();
   private final ExecutorService executorService = Executors.newSingleThreadExecutor();
   private final MutableLiveData<Date> selectedDateTime = new MutableLiveData<>();

    public TaskViewModel(Application application, Integer userID, ITaskRepository repository, IUserRepository userRepository) {
     super(application);
     this.eventID = eventID;
     this.taskRepository = repository;
     this.userRepository = userRepository;

    // AppDataBase database = AppDataBase.getDatabase(application);
    // repository = new Repository(database);
     eventTasks = taskRepository.getAllTasks(userID);
     userTasks = userRepository.getTasksForUser(userID);

    }

    public LiveData<List<Task>> getEventTasks() {
     return eventTasks;
    }
    public LiveData<List<Task>> getUserTasks() {
     return userTasks;
    }


    public void createTask(){
        String dateTimeString = new java.text.SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
                .format(Objects.requireNonNull(selectedDateTime.getValue()).getTime());

     Task task = new Task.Builder(getDescription().getValue())
             .dateTime(dateTimeString)
             .assignedToUserId(1)
             .build();
     taskRepository.saveTask(task);


    }

  /*  public LiveData<List<Task>> getTodayTasks() {
        return Transformations.map(userTasks, tasks -> {
            if (tasks == null) return new ArrayList<>();
            List<Task> todayTasks = new ArrayList<>();
            String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            for (Task t : tasks) {
                if (t.getDateTime() != null && t.getDateTime().startsWith(today)) {
                    todayTasks.add(t);
                }
            }
            return todayTasks;
        });
    }
*/
  public LiveData<List<Task>> getTodayTasks() {
      MediatorLiveData<List<Task>> todayTasks = new MediatorLiveData<>();

      // Quelle beobachten
      todayTasks.addSource(userTasks, tasks -> {
          updateTodayTasks(todayTasks, tasks);
      });

      // Optional: sofort initialisieren, falls schon Werte da
      if (userTasks.getValue() != null) {
          updateTodayTasks(todayTasks, userTasks.getValue());
      }

      return todayTasks;
  }

    private void updateTodayTasks(MediatorLiveData<List<Task>> todayTasks, List<Task> tasks) {
        if (tasks == null) {
            todayTasks.setValue(new ArrayList<>());
            return;
        }
        List<Task> filtered = new ArrayList<>();
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        for (Task t : tasks) {
            if (t.getDateTime() != null && t.getDateTime().startsWith(today)) {
                filtered.add(t);
            }
        }
        todayTasks.setValue(filtered);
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

    public void updateDateTime(Date time) {
        selectedDateTime.setValue(time);
    }
    public void updateDescription(String description) {
        this.description.setValue(description);

    }
    public MutableLiveData<String> getDescription() {
        return description;
    }

    public Date getDateTime() {
        return selectedDateTime.getValue();
    }
}
