package de.hsos.eventmate.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Random;

import de.hsos.eventmate.data.IUserRepository;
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
 //private final IUserRepository userRepository;
 private final MutableLiveData<String> error_ = new MutableLiveData<>();//Schreibbare Version
    private final MutableLiveData<Boolean> dismissEvent = new MutableLiveData<>();

private final MutableLiveData<String> assignmentType = new MutableLiveData<>();

 public final LiveData<String>error=error_; //Nur lesbare Version

    private final MutableLiveData<List<User>> allUsers = new MutableLiveData<>();






    public LiveData<List<User>> getAllUsers() { return allUsers; }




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

        if (task == null || task.trim().isEmpty()) {
            return;
        }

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

    public void loadAllUsers() {
        repository.getAllUsers().observeForever(users -> allUsers.setValue(users));
    }

    public void addParticipant(String participant) {
        if (participant == null || participant.trim().isEmpty()) {
            return;
        }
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

    public void addParticipant(User participant) {
        if (participant == null) return;

        List<User> currentParticipants = participants.getValue();
        if (currentParticipants != null) {
            currentParticipants.add(participant);
            participants.setValue(currentParticipants);
        } else {
            List<User> newParticipants = new ArrayList<>();
            newParticipants.add(participant);
            participants.setValue(newParticipants);
        }
    }


    //Erstellt EventObjket mit allen gesammelten daten und speichert sie in der db

    public void createEvent() {



        //Zuweisung der Aufgaben
        String finalAssignmentType = assignmentType.getValue();
       /* if(finalAssignmentType==null|| finalAssignmentType.isEmpty()){
            finalAssignmentType="random"; //Default Wert
        }
        List<Task> tasksToAssign=tasks.getValue();
        List<User> participantsToAssign=participants.getValue();
        if(finalAssignmentType.equals("random")) {
            if (tasksToAssign != null &&participantsToAssign!=null||!participants.getValue().isEmpty()) {
                Random random = new Random();
                for(Task task:tasksToAssign){

                    Integer assignedUser = participantsToAssign.get(random.nextInt(participantsToAssign.size())).getUserId();
                   task.setAssignedToUserId(assignedUser);
                }
            }

        } else if (finalAssignmentType.equals("SelfSelection")) {
            if (tasksToAssign != null ) {
                for(Task task:tasksToAssign){
                    task.setAssignedToUserId(null);//noch nicht zugewiesen (erst im nachhinein)
                }
            }

        } else if (finalAssignmentType.equals("assign")) {

            
        }
*/
        String dateTimeString = new java.text.SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
                .format(Objects.requireNonNull(selectedDateTime.getValue()).getTime());

        Event event = new Event.Builder(title.getValue(), dateTimeString, location.getValue(), finalAssignmentType, 1)
                .description(description.getValue())
                .tasks(tasks.getValue())
                .participants(participants.getValue())
                .build();
        if (repository == null) {
            error_.setValue("Fehler beim Erstellen des Events");
            return;
        }
        Log.d("TEST", "saveEvent wird aufgerufen");
        repository.saveEvent(event);
        dismissEvent.setValue(true);
        //Erflogsmeldung nach erstellung


    }

    private boolean eventIsValid() {
        if (title.getValue() == null || title.getValue().isEmpty()) {
            error_.setValue("Titel darf nicht leer sein");
            return false;
        }

        if (selectedDateTime == null || selectedDateTime.getValue() == null) {
            error_.setValue("Bitte wählen sie ein Datum");
            return false;
        }

      /*  if (location.getValue() == null || location.getValue().isEmpty()) {
            error_.setValue("Ort darf nicht leer sein");
            return;
        }

        if (description.getValue() == null || description.getValue().isEmpty()) {
            error_.setValue("Beschreibung darf nicht leer sein");
            return;
        }*/
        if (assignmentType.getValue() == null || assignmentType.getValue().isEmpty()) {
            error_.setValue("Bitte wählen sie eine Zuweisungsart");
            return false;
        }
        return true;
    }

    public void updateDateTime(Date time) {
        selectedDateTime.setValue(time);
    }

    public Date getDateTime() {
        return selectedDateTime.getValue();
    }

    public void updateAssignmentType(String assignmentType) {
        this.assignmentType.setValue(assignmentType);
    }



    private void clearData() {
        title.setValue(null);
        description.setValue(null);
        location.setValue(null);
        selectedDateTime.setValue(null);
        participants.setValue(null);
        tasks.setValue(null);
        assignmentType.setValue(null);
    }
}
