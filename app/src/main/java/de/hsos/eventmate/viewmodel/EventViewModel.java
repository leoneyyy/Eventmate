package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.AndroidViewModel;
import java.util.List;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;

public class EventViewModel extends AndroidViewModel {
    private Repository repository;
    private LiveData<List<Event>> upcomingEvents;
    private MutableLiveData<Boolean> operationStatus = new MutableLiveData<>();


    public EventViewModel(Application application) {
        super(application);
        AppDataBase database = AppDataBase.getInstance(application);
        repository = new Repository(database);
        upcomingEvents = repository.getAllEvents();

    }
   public void getUpcomingEvents(int userId) {

   }
   public void createEvent(Event event) {
    repository.insertEvent(event);
   }
   public void updateEvent(Event event) {
    repository.updateEvent(event);
   }
   public void deleteEvent(Event event) {
    repository.deleteEvent(event);
   }
    public void addParticipantToEvent(int userId, int eventId) {

    }
    public void removeParticipantFromEvent(int userId, int eventId) {

    }
    public LiveData<Float> getEventProgress(int eventId) {
        return null;
    }
    public LiveData<List<Event>> getUpcomingEvents() {
        return upcomingEvents;
    }
    public LiveData<Boolean>getOperationStatus(){
        return operationStatus;
    }
}
