/** ViewModel für die Event-Erstellung
 * Verantwortliche Person: Lisa Addai und Leon Schlender
 */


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

 private final MutableLiveData<String> error_ = new MutableLiveData<>();//Schreibbare Version
    private final MutableLiveData<Boolean> dismissEvent = new MutableLiveData<>();

private final MutableLiveData<String> assignmentType = new MutableLiveData<>();

 public final LiveData<String>error=error_; //Nur lesbare Version

    private final MutableLiveData<List<User>> allUsers = new MutableLiveData<>();





    /** Gibt die Liste aller Benutzer zurück.
     * Diese Methode sollte aufgerufen werden, nachdem loadAllUsers() ausgeführt wurde,
     * um die Liste der Benutzer zu erhalten.
     * @return Die Liste aller Benutzer als LiveData<List<User>>.
     */
    public LiveData<List<User>> getAllUsers() { return allUsers; }



    /** Konstruktor für das EventCreationViewModel.
     *
     * @param repository Das Repository zur Datenverwaltung.
     */

    public EventCreationViewModel(Repository repository) {
        this.repository = repository;
    }

    /** Gibt die Liste der Aufgaben zurück.
     *
     * @return Die Liste der Aufgaben als MutableLiveData<List<Task>>.
     */

    public MutableLiveData<List<Task>> getTasks() {
        return tasks;
    }

    /** Gibt die Liste der Teilnehmer zurück.
     *
     * @return Die Liste der Teilnehmer als MutableLiveData<List<User>>.
     */
    public MutableLiveData<List<User>> getParticipants() {
        return participants;
    }

    /** Gibt den Titel des Events zurück.
     *
     * @return Der Titel als MutableLiveData<String>.
     */
    public MutableLiveData<String> getTitle() {
        return title;
    }

    /** Gibt das Ereignis zum Schließen des Erstellungsdialogs zurück.
     *
     * @return Ein MutableLiveData<Boolean>, das angibt, ob der Dialog geschlossen werden soll.
     */

    public MutableLiveData<Boolean> getDismissEvent() {
        return dismissEvent;
    }
    /** Gibt die Fehlermeldung zurück.
     *
     * @return Die Fehlermeldung als MutableLiveData<String>.
     */
    public MutableLiveData<String> getError() {
        return error_;
    }

    /** Gibt die Beschreibung des Events zurück.
     *
     * @return Die Beschreibung als MutableLiveData<String>.
     */

    public MutableLiveData<String> getDescription() {
        return description;
    }

    /** Gibt den Ort des Events zurück.
     * @return Der Ort als MutableLiveData<String>.
     */
    public MutableLiveData<String> getLocation() {
        return location;
    }

    /** Aktualisiert den Titel des Events.
     * @param title Der neue Titel als String.
     */

    public void updateTitle(String title) {
        this.title.setValue(title);
    }

    /** Aktualisiert die Beschreibung des Events.
     * @param description Die neue Beschreibung als String.
     */

    public void updateDescription(String description) {
        this.description.setValue(description);
    }

    /** Aktualisiert den Ort des Events.
     * @param location Der neue Ort als String.
     */
    public void updateLocation(String location) {
        this.location.setValue(location);
    }

    /** Aktualisiert die Liste der Teilnehmer.
     * @param participants Die neue Liste der Teilnehmer.
     */
    public void updateParticipants(List<User> participants) {
        this.participants.setValue(participants);
    }

    /** Aktualisiert die Liste der Aufgaben.
     * @param tasks Die neue Liste der Aufgaben.
     */
    public void updateTasks(List<Task> tasks) {
        this.tasks.setValue(tasks);
    }


    /** Fügt eine neue Aufgabe zur Aufgabenliste hinzu.
     * @param task Die hinzuzufügende Aufgabe als String.
     */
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

    /** Lädt alle Benutzer aus dem Repository und aktualisiert die LiveData allUsers.
     * Diese Methode sollte aufgerufen werden, wenn die ViewModel-Instanz erstellt wird,
     * um sicherzustellen, dass die Benutzerliste verfügbar ist.
     */

    public void loadAllUsers() {
        repository.getAllUsers().observeForever(users -> allUsers.setValue(users));
    }



    /** Fügt einen Teilnehmer zur Teilnehmerliste hinzu.
     * @param participant Der hinzuzufügende Teilnehmer.
     */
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



    /** Erstellt ein Event basierend auf den eingegebenen Daten.
     * Validiert die Eingaben
     * Weist Aufgaben basierend auf der ausgewählten Zuweisungsart zu
     * Speichert das Event im Repository
     * Setzt dismissEvent auf true, um die UI zu benachrichtigen, dass
     * das Event erstellt wurde
     */

    public void createEvent() {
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


    /** Validiert die Eingaben für das Event.
     * Überprüft, ob Titel, Datum und Zuweisungsart ausgefüllt sind.
     * Setzt entsprechende Fehlermeldungen, wenn Validierung fehlschlägt.
     * @return true, wenn alle Eingaben gültig sind, sonst false.
     */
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

    /** Aktualisiert das ausgewählte Datum und die Uhrzeit.
     * @param time Das neue Datum und die neue Uhrzeit.
     */
    public void updateDateTime(Date time) {
        selectedDateTime.setValue(time);
    }


    /** Gibt das ausgewählte Datum und die Uhrzeit zurück.
     * @return Das ausgewählte Datum und die Uhrzeit.
     */
    public Date getDateTime() {
        return selectedDateTime.getValue();
    }

    /** Aktualisiert die Zuweisungsart für Aufgaben.
     * @param assignmentType Die neue Zuweisungsart (z.B. "random", "SelfSelection", "assign").
     */
    public void updateAssignmentType(String assignmentType) {
        this.assignmentType.setValue(assignmentType);
    }


    /** Gibt die aktuelle Zuweisungsart zurück.
     * @return Die aktuelle Zuweisungsart.
     */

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
