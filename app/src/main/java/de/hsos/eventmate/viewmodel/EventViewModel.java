package de.hsos.eventmate.viewmodel;
/*Lisa*/

/**Das EventViewModel verwaltet die Liste aller Events für die
 *  Hauptansicht der App (z.B. den Homescreen). Seine Aufgabe
 *  ist es, Events aus dem Repository abzurufen, ihren Fortschritt zu berechnen
 *  und die aufbereitete Liste der View als LiveData bereitzustellen.
 *
 */

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.AndroidViewModel;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.util.ProgressCalculator;


public class EventViewModel extends AndroidViewModel {
    private Repository repository;
    private LiveData<List<Event>> upcomingEventsForUser;
    private MutableLiveData<Boolean> operationStatus = new MutableLiveData<>();
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private MutableLiveData<String> participantStatusMessage=new MutableLiveData<>();

    private MutableLiveData<Date> selectedDate = new MutableLiveData<>();
    private MutableLiveData<List<Event>> eventsForSelectedDate = new MutableLiveData<>();


    private final int currentUserId = 1; // Dies sollte dynamisch sein
    private final LiveData<List<Event>> allEvents;
    private final LiveData<List<Task>> allTasks;
    private final MediatorLiveData<List<Event>> eventsWithProgress = new MediatorLiveData<>();
    private final int eventId=3;
    public EventViewModel(Application application, Integer userId,Repository repository) {
        super(application);
       // AppDataBase database = AppDataBase.getDatabase(application);
        this.repository = repository;
        upcomingEventsForUser = repository.getAllEvents(userId);

        allEvents = repository.getAllEvents(currentUserId);
        allTasks = repository.getAllTasks(eventId);

        eventsWithProgress.addSource(allEvents, this::updateEventsWithProgress);
        eventsWithProgress.addSource(allTasks, tasks -> updateEventsWithProgress(allEvents.getValue()));

    }


   public void createEvent(Event event) {
       Log.d("EventViewModel", "createEvent aufgerufen mit: " + event.getTitle());
    repository.saveEvent(event);
   }
   public void updateEvent(Event event) {
    repository.saveEvent(event);
   }
   public void deleteEvent(Event event) {
    repository.deleteEvent(event);
   }

   public LiveData<String> getParticipantStatusMessage() {

       return participantStatusMessage;
   }

    private void updateEventsWithProgress(List<Event> events) {
        if (events == null || allTasks.getValue() == null) {
            // Warten, bis beide Datenquellen geladen sind
            return;
        }

        // Iteriere über jedes Event und berechne den Fortschritt basierend auf den Tasks
        for (Event event : events) {
            // Filtert die Tasks, die zu diesem Event gehören
            List<Task> eventTasks = filterTasksForEvent(allTasks.getValue(), event.getEventId());
            int progress = ProgressCalculator.calculate(eventTasks);
            event.setProgress(progress); // Setzt den Fortschritt im Event-Model
        }

        eventsWithProgress.postValue(events);
    }
    private List<Task> filterTasksForEvent(List<Task> allTasks, int eventId) {

        List<Task> filteredTasks = new ArrayList<>();
        for (Task task : allTasks) {
            if (task.getEventId() == eventId) {
                filteredTasks.add(task);
            }
        }
        return filteredTasks;
    }
    public LiveData<Float> getEventProgress(int eventId) {
        return repository.getEventProgress(eventId);
    }

    public LiveData<List<Event>> getUpcomingEventsForUser() {
        return upcomingEventsForUser;
    }
    public LiveData<Boolean>getOperationStatus(){
        return operationStatus;
    }


    public void setSelectedDate(Date date) {
        selectedDate.setValue(date);
    }
    public LiveData<Date> getSelectedDate() {
        return selectedDate;
    }

    public void loadEventsForDate(Date date) {
        // Repository-Methode aufrufen, um Events für das Datum zu laden
        executorService.execute(() -> {
            List<Event> events = repository.getEventsForDate(date);
            eventsForSelectedDate.postValue(events);
        });
    }
    public LiveData<List<Event>> getUpcomingEventsWithProgress() {
        return eventsWithProgress;
    }

    public LiveData<List<Event>> getEventsForSelectedDate() {
        return eventsForSelectedDate;
    }


    public void saveEvent(Event event) {

    }
}
