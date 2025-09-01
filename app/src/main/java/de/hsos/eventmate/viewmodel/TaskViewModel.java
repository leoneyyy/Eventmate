/**
 * VieModel für die Verwaltung von Aufgaben in der EventMate-App.
 * Verantwortliche Person: Lisa Addai und Leon Schlender
 */

package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.IUserRepository;
import de.hsos.eventmate.model.Task;

public class TaskViewModel extends AndroidViewModel {

    private ITaskRepository taskRepository;
    private IUserRepository userRepository;
    private LiveData<List<Task>> eventTasks;
    private LiveData<List<Task>> userTasks;
    private Integer eventID;
    private final MutableLiveData<String> description = new MutableLiveData<>();
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final MutableLiveData<Date> selectedDateTime = new MutableLiveData<>();


    /**
     * Konstruktor
     * @param application
     * @param userID
     * @param repository
     * @param userRepository
     */
    public TaskViewModel(Application application, Integer userID, ITaskRepository repository, IUserRepository userRepository) {
        super(application);
        this.eventID = eventID;
        this.taskRepository = repository;
        this.userRepository = userRepository;


        eventTasks = taskRepository.getAllTasks(userID);
        userTasks = userRepository.getTasksForUser(userID);

    }

    /**
     * Gibt die LiveData-Liste der Aufgaben für ein bestimmtes Event zurück.
     * @return eventTasks
     */

    public LiveData<List<Task>> getEventTasks() {
        return eventTasks;
    }

    /**
     * Gibt die LiveData-Liste der Aufgaben für einen bestimmten Benutzer zurück.
     * @return userTasks
     */
    public LiveData<List<Task>> getUserTasks() {
        return userTasks;
    }

    /**
     * Erstellt eine neue Aufgabe mit den angegebenen Details und speichert sie im Repository.
     */
    public void createTask() {
        String dateTimeString = new java.text.SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
                .format(Objects.requireNonNull(selectedDateTime.getValue()).getTime());

        Task task = new Task.Builder(getDescription().getValue())
                .dateTime(dateTimeString)
                .assignedToUserId(1)
                .build();
        taskRepository.saveTask(task);


    }

  /*  public LiveData<List<Task>> getTodayTasks() {
        return Transformations.map(userTasks, tasks -> {
            if (tasks == null) return new ArrayList<>();
            List<Task> todayTasks = new ArrayList<>();
            String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            for (Task t : tasks) {
                if (t.getDateTime() != null && t.getDateTime().startsWith(today)) {
                    todayTasks.add(t);
                }
            }
            return todayTasks;
        });
    }
*/

    /**
     * Gibt die LiveData-Liste der Aufgaben zurück, die für heute geplant sind.
     * @return todayTasks
     */
    public LiveData<List<Task>> getTodayTasks() {
        MediatorLiveData<List<Task>> todayTasks = new MediatorLiveData<>();


        todayTasks.addSource(userTasks, tasks -> {
            updateTodayTasks(todayTasks, tasks);
        });

        if (userTasks.getValue() != null) {
            updateTodayTasks(todayTasks, userTasks.getValue());
        }

        return todayTasks;
    }

    /**
     * Aktualisiert die Liste der heutigen Aufgaben basierend auf der übergebenen Aufgabenliste.
     * @param todayTasks
     * @param tasks
     */
    private void updateTodayTasks(MediatorLiveData<List<Task>> todayTasks, List<Task> tasks) {
        if (tasks == null) {
            todayTasks.setValue(new ArrayList<>());
            return;
        }
        List<Task> filtered = new ArrayList<>();
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        for (Task t : tasks) {
            if (t.getDateTime() != null && t.getDateTime().startsWith(today)) {
                filtered.add(t);
            }
        }
        todayTasks.setValue(filtered);
    }


    /**
     * Löscht die angegebene Aufgabe aus dem Repository.
     * @param task
     */
    public void deleteTask(Task task) {
        taskRepository.deleteTask(task);
    }

    /**
     * Markiert die angegebene Aufgabe als abgeschlossen und speichert die Änderung im Repository.
     * @param task
     */
    public void markTaskCompleted(Task task) {
        task.setCompleted(true);
        taskRepository.saveTask(task);
    }

    /**
     * Weist die angegebene Aufgabe einem Benutzer zu und speichert die Änderung im Repository.
     * @param task
     * @param userID
     */
    public void assignTask(Task task, Integer userID) {
        task.setAssignedToUserId(userID);
        taskRepository.saveTask(task);
    }

    /**
     * Aktualisiert die Details der angegebenen Aufgabe im Repository.
     * @param task
     */
    public void updateTask(Task task) {
        taskRepository.saveTask(task);
    }

    /**
     * Verteilt die Aufgaben eines Events zufällig auf die Teilnehmer.
     * @param eventID
     */
    public void distributeTaskRandomly(Integer eventID) {
        // taskRepository.distributeTaskRandomly(eventID);
    }

    /**
     * Aktualisiert das ausgewählte Datum und die Uhrzeit für eine Aufgabe.
     * @param time
     */

    public void updateDateTime(Date time) {
        selectedDateTime.setValue(time);
    }

    /**
     * Aktualisiert die Beschreibung der Aufgabe.
     * @param description
     */
    public void updateDescription(String description) {
        this.description.setValue(description);

    }

    /**
     * Gibt die MutableLiveData-Instanz zurück, die die Beschreibung der Aufgabe enthält.
     * @return description
     */
    public MutableLiveData<String> getDescription() {
        return description;
    }

    /**
     * Gibt das ausgewählte Datum und die Uhrzeit als Date-Objekt zurück.
     * @return selectedDateTime
     */

    public Date getDateTime() {
        return selectedDateTime.getValue();
    }
}
