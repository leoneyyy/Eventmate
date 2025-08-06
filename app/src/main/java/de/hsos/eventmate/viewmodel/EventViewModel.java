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
    private MutableLiveData<List<Event>> upcomingEvents;
    private MutableLiveData<Event> currentEvents;

    public EventViewModel(Application application) {
        super(application);
        //AppDataBase database = AppDataBase.getInstance(application);
        //repository = new Repository(database);
        upcomingEvents = new MutableLiveData<>();
        currentEvents = new MutableLiveData<>();
    }
   public void loadUpcomingEvents(int userId) {

   }
   public void createEvent(Event event) {

   }
   public void updateEvent(Event event) {

   }
   public void deleteEvent(Event event) {

   }
    public void addParticipantToEvent(int userId, int eventId) {

    }
    public void removeParticipantFromEvent(int userId, int eventId) {

    }
    public LiveData<Float> getEventProgress(int eventId) {
        return null;
    }
}
