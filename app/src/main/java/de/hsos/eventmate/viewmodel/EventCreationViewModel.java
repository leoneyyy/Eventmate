package de.hsos.eventmate.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.User;

public class EventCreationViewModel extends ViewModel {
 private final MutableLiveData<String> title = new MutableLiveData<>();
 private final MutableLiveData<String> description = new MutableLiveData<>();
 private final MutableLiveData<String> location = new MutableLiveData<>();
private final MutableLiveData<java.util.Date> selectedDateTime = new MutableLiveData<>();
 private final MutableLiveData<List<User>> participants = new MutableLiveData<>();
 private final MutableLiveData <List<Task>> tasks = new MutableLiveData<>();
 private final Repository repository;
 private final MutableLiveData<String> error_ = new MutableLiveData<>();//Schreibbare Version
    private final MutableLiveData<Boolean> dismissEvent = new MutableLiveData<>();

 public final LiveData<String>error=error_; //Nur lesbare Version



    public EventCreationViewModel(Repository repository) {
        this.repository = repository;
    }

    public MutableLiveData<List<Task>> getTasks() {
        return tasks;
    }
    public MutableLiveData<List<User>> getParticipants() {
        return participants;
    }
    public MutableLiveData<String> getTitle() {
        return title;
    }

    public MutableLiveData<Boolean> getDismissEvent() {
        return dismissEvent;
    }
    public MutableLiveData<String> getError() {
        return error_;
    }

    public MutableLiveData<String> getDescription() {
        return description;
    }
    public MutableLiveData<String> getLocation() {
        return location;
    }

//Wird von EventCreationFragment aufgerufen
    public void updateTitle(String title) {
        this.title.setValue(title);
    }

    public void updateDescription(String description) {
        this.description.setValue(description);
    }
    public void updateLocation(String location) {
        this.location.setValue(location);
    }

    public void updateParticipants(List<User> participants) {
        this.participants.setValue(participants);
    }
    public void updateTasks(List<Task> tasks) {
        this.tasks.setValue(tasks);
    }

    //Wird von EventCreationFragment aufgerufen
    public void addTask(String task) {
        List<Task> currentTasks = tasks.getValue();
        if (currentTasks != null&& !task.trim().isEmpty()) {
            currentTasks.add(new Task(task.trim()));
            tasks.setValue(currentTasks);
        }else{
            List<Task> newTasks = new ArrayList<>();
            newTasks.add(new Task(task.trim()));
            tasks.setValue(newTasks);
        }

    }

    public void addParticipant(String participant) {
        List<User> currentParticipants = participants.getValue();
        if (currentParticipants != null&& !participant.trim().isEmpty()) {
            currentParticipants.add(new User(participant.trim()));
            participants.setValue(currentParticipants);
        }else{
            List<User> newParticipants = new ArrayList<>();
            newParticipants.add(new User(participant.trim()));
            participants.setValue(newParticipants);
        }

    }

    //Erstellt EventObjket mit allen gesammelten daten und speichert sie in der db

    public void createEvent() {
    //Überprüfung der daten und event objekt erstellen
        if (title.getValue() == null || title.getValue().trim().isEmpty()) {
            error_.setValue("Titel darf nicht leer sein");
            return;
        }
        //Man braucht erst die participants in der DB
        /*
        if (participants.getValue() == null || participants.getValue().isEmpty()) {
            error_.setValue("Mindestens einen Teilnehmer muss ausgewählt werden");
            return;
        }*/
        if(selectedDateTime.getValue() == null){
            error_.setValue("Bitte wählen sie ein Datum");
            return;

        }

        String dateTimeString = new java.text.SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
                .format(selectedDateTime.getValue().getTime());

        Event event = new Event.Builder(title.getValue(), dateTimeString, location.getValue(), "Allgemein", 1)
                .description(description.getValue())
                .tasks(tasks.getValue())
                .build();
       repository.saveEvent(event);
        dismissEvent.setValue(true);
    }

    public void updateDateTime(Date time) {
    }
}
