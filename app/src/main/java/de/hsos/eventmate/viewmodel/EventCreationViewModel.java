package de.hsos.eventmate.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.User;

public class EventCreationViewModel extends ViewModel {
 private final MutableLiveData<String> title = new MutableLiveData<>();
 private final MutableLiveData<String> description = new MutableLiveData<>();
 private final MutableLiveData<String> location = new MutableLiveData<>();

 private final MutableLiveData<List<User>> participants = new MutableLiveData<>();
 private final MutableLiveData <List<Task>> tasks = new MutableLiveData<>();
 //private final Repository repository;


    public MutableLiveData<List<Task>> getTasks() {
        return tasks;
    }
    public MutableLiveData<List<User>> getParticipants() {
        return participants;
    }
    public MutableLiveData<String> getTitle() {
        return title;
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
       // repository.saveEvent(event);
    }
}
