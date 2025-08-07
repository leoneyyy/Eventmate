package de.hsos.eventmate.viewmodel;
/*Lisa*/

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.AndroidViewModel;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;

public class EventViewModel extends AndroidViewModel {
    private Repository repository;
    private LiveData<List<Event>> upcomingEvents;
    private MutableLiveData<Boolean> operationStatus = new MutableLiveData<>();
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private MutableLiveData<String> participantStatusMessage=new MutableLiveData<>();
    public EventViewModel(Application application, Integer userId) {
        super(application);
        AppDataBase database = AppDataBase.getDatabase(application);
        repository = new Repository(database);
        upcomingEvents = repository.getAllEvents(userId);

    }


   public void createEvent(Event event) {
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
   /*Für die View*/
    public void addParticipantToEvent(int userId, int eventId) {
        Future<Boolean> future = repository.addParticipantToEvent(userId, eventId);
        executorService.execute(() -> {
            try {
                boolean success = future.get();
                if (success) {
                    participantStatusMessage.postValue("Teilnahme erfolgreich hinzugefügt");
                } else {
                    participantStatusMessage.postValue("Fehler beim Hinzufügen der Teilnehmer");
                }
            } catch (Exception e) {
            participantStatusMessage.postValue("Fehler aufgetreten: " + e.getMessage());
            }
        });
    }
    public void removeParticipantFromEvent(int userId, int eventId) {
    repository.removeParticipantFromEvent(userId, eventId);
    }
    public LiveData<Float> getEventProgress(int eventId) {
        return repository.getEventProgress(eventId);
    }
    public LiveData<List<Event>> getUpcomingEvents() {
        return upcomingEvents;
    }
    public LiveData<Boolean>getOperationStatus(){
        return operationStatus;
    }
}
