package de.hsos.eventmate.viewmodel;

/**
 * Das GroupViewModel kümmert sich um die Details eines einzelnen Events.
 * Wenn ein Nutzer ein Event aus der Liste auswählt, wird dieses ViewModel
 * aktiv. Es lädt die spezifischen Event-Details und die dazugehörigen Tasks,
 * um sie in einer Detailansicht anzuzeigen. Es ist auch für die Berechnung des Fortschritts
 * dieses einen Events verantwortlich.
 */

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.IEventRepository;
import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;


public class GroupViewModel extends AndroidViewModel {
    //private final Repository repository;
    private final IEventRepository eventRepo;
    private final ITaskRepository taskRepo;
    private final LiveData<Event> event;
    private final LiveData<List<Task>> eventTasks;
    private MediatorLiveData<Integer>progressPercentage = new MediatorLiveData<>();

    private final ExecutorService executorService;

    private final MutableLiveData<String> participantStatusMessage = new MutableLiveData<>();

    public GroupViewModel(Application application, Integer eventId, IEventRepository eventRepo, ITaskRepository taskRepo)  {
    super(application);
        this.eventRepo = eventRepo;
        this.taskRepo = taskRepo;

        event = eventRepo.getEventById(eventId);
        eventTasks = taskRepo.getAllTasks(eventId);

        //AppDataBase appDataBase = AppDataBase.getDatabase(application);
       //repository = new Repository(appDataBase);
        this.executorService= Executors.newSingleThreadExecutor();

        //Lade Event mit Tasks
        //event = repository.getEventById(eventId);
        //eventTasks = repository.getAllTasks(eventId);

        progressPercentage.addSource(eventTasks,tasks->calculateProgressInPercentage(tasks));



    }


     public void updateEvent(Event event) {
        eventRepo.saveEvent(event);
    }

    private void calculateProgressInPercentage(List<Task> tasks)  {
    if(tasks!=null&&!tasks.isEmpty()) {
        int totalTasks = tasks.size();
        int completedTasks = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                completedTasks++;
            }
        }
        int progressPercentageValue =(int) ((completedTasks/(double)totalTasks) * 100) ;
        progressPercentage.postValue(progressPercentageValue);

    }else{
        progressPercentage.postValue(0);
    }
    }
    public LiveData<Integer> getProgressPercentage() {
        return progressPercentage;
    }

    /*
public void addParticipant(int userId, int eventId){
    Future<Boolean> future = repository.addParticipantToEvent(userId, eventId);
    executorService.execute(() -> {
        try {
            boolean success = future.get();
            if (success) {
                Event currentEvent = repository.getEvent(eventId);
                if (currentEvent != null) {
                   List<Integer> participants = currentEvent.getParticipantIds();
                  if (participants == null) {
                      participants = new ArrayList<>();
                  }
                  User newParticipant = repository.getUserById(userId);
                  if (newParticipant!=null && !participants.contains(userId)) {
                      participants.add(newParticipant.getUserId());
                      currentEvent.setParticipantIds(participants);
                      repository.saveEvent(currentEvent);
                      event.postValue(currentEvent);
                  }
                }
                participantStatusMessage.postValue("Teilnahme erfolgreich hinzugefügt");
            } else {
                participantStatusMessage.postValue("Fehler beim Hinzufügen der Teilnehmer");
            }
        } catch (Exception e) {
            participantStatusMessage.postValue("Fehler aufgetreten: " + e.getMessage());
        }
    });
}

*/
    public void removeParticipantFromEvent(int userId, int eventId) {
        //repository.removeParticipantFromEvent(userId, eventId);
    }

    //Beobachtet Änderungen am Event in der DB, wird über LiveData direkt an die Benutzeroberfläche übergeben
    public LiveData<Event> getEvent() {
        return event;


    }

    public LiveData<List<Task>> getEventTasks() {
        return eventTasks;
    }
    public void updateTask(Task task) {
        taskRepo.saveTask(task);
    }
    public void deleteTask(Task task) {
        taskRepo.deleteTask(task);
    }
    public LiveData<String> getParticipantStatusMessage() {
        return participantStatusMessage;

    }

    //Eventuell in EventViewModel verlagern
    public void deleteEvent(Integer eventId) {
        eventRepo.deleteEvent(eventId);

        //Logik um änderung der UI mitzuteilen


    }
}