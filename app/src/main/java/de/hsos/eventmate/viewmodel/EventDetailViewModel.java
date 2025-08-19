package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.User;

//benötigt keinen zugriff auf die db->viewmodel statt androidviewmodel
public class EventDetailViewModel extends ViewModel {
    private final Repository repository;
    private final MutableLiveData<Event> event = new MutableLiveData<>();

    private final ExecutorService executorService;

    private final MutableLiveData<String> participantStatusMessage = new MutableLiveData<>();

    public EventDetailViewModel(Repository repository) {

        this.repository = repository;
        this.executorService= Executors.newSingleThreadExecutor();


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
        repository.removeParticipantFromEvent(userId, eventId);
    }
    private void loadEvent(int eventId) {

    }
    //Beobachtet Änderungen am Event in der DB, wird über LiveData direkt an die Benutzeroberfläche übergeben
    public LiveData<Event> getEvent() {
        return event;


    }
}