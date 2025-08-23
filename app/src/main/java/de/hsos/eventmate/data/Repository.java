package de.hsos.eventmate.data;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.LiveData;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Group;
import de.hsos.eventmate.model.Message;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.User;

public class Repository {


    private final UserDao userDao;
    private final EventDao eventDao;
    private final GroupDao groupDao;
    private final TaskDao taskDao;
    private final MessageDao messageDao;
    private static Repository instance;

    private final ExecutorService executorService; // ExecutorService für Asynchrone Datenbankoperationen

    public Repository(AppDataBase appDataBase){
        userDao = appDataBase.userDao();
        eventDao = appDataBase.eventDao();
        groupDao = appDataBase.groupDao();
        taskDao = appDataBase.taskDao();
        messageDao = appDataBase.messageDao();

        executorService= Executors.newSingleThreadExecutor();
    }
public static synchronized Repository getInstance(Context context){
        if (instance == null) {
            AppDataBase appDataBase = AppDataBase.getDatabase(context);
            instance = new Repository(appDataBase);
        }
            return instance;


}
    LiveData<List<User>> getAllUsers(){
    return null;
    }
    void insertUser(User user){}
    public void updateUser(User user){}
    void deleteUser(User user){}

    public LiveData<User> getUserById(Integer userId){
        return userDao.getUserById(userId);
    }

    // Event-spezifische Methoden (Lisa)

    //Gibt alle Events für einen User zurück
    public LiveData<List<Event>> getAllEvents(Integer userId){
        return eventDao.getEventsForUser(userId);
    }

    //Gibt einzelnes Event zurück
    public LiveData<Event> getEventById(Integer eventID){
    return eventDao.getEventById(eventID);
    }

    //Entweder wird ein neues Event erstellt oder ein vorhandenes aktualisiert
   public void saveEvent(Event event){
        executorService.execute(() ->{
            if (event.getEventId() == null){
                eventDao.insertEvent(event);
                //eventDao.insertEvent(event);

            } else {
                eventDao.updateEvent(event);
            }

            Log.d("Repository", "Speichere Event mit creatorId=" + event.getCreatorId());
    });
    }

    public List<Event> getEventsForDate(Date date) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String dateString = sdf.format(date);
        return eventDao.getEventsForDate(dateString);
    }

    public void deleteEvent(Event event){
    executorService.execute(() -> eventDao.deleteEvent(event));
    }
    public void deleteEvent(Integer eventId){
        executorService.execute(() -> eventDao.deleteEvent(eventId));
    }


    public Future<Boolean> addParticipantToEvent(Integer eventId, Integer userId) {
        return executorService.submit(() -> {
            Event event = eventDao.getEventByIdSync(eventId); // Synchrone DAO-Methode erforderlich
            if (event != null) {
                List<Integer> participants = event.getParticipantIds();
                if (participants == null) {
                    participants = new ArrayList<>();
                }
                if (!participants.contains(userId)) {
                    participants.add(userId);
                    event.setParticipantIds(participants);
                    eventDao.updateEvent(event);
                    return true; // Erfolg
                }
                // Benutzer ist bereits Teilnehmer
                return false;
            }
            // Event wurde nicht gefunden
            return false;
        });
    }
    public void removeParticipantFromEvent(Integer eventId, Integer userID){
        executorService.execute(()-> {
            Event event = eventDao.getEventByIdSync(eventId);
            if (event != null) {
                List<Integer> participants = event.getParticipantIds();
                if (participants != null && participants.remove(userID)) {
                    event.setParticipantIds(participants);
                    eventDao.updateEvent(event);

                }

            }
        });
    }
            public LiveData<Float>getEventProgress(Integer eventId){

        return null;
    }



    // Group-spezifische Methoden
    LiveData<List<Group>> getAllGroups(){
        return null;
    }
    LiveData<List<Group>> getGroupsForUser(int userId){
        return null;
    }
    public void insertGroup(Group group){

    }
    public void updateGroup(Group group){

    }
    public void deleteGroup(Group group){}

    // Task-spezifische Methoden (Lisa)
    //Alle Tasks eines Events
   public LiveData<List<Task>> getAllTasks(Integer eventId){
        return taskDao.getTasksForEvent(eventId);
    }
    //Alle Tasks eines Users
    public LiveData<List<Task>> getTasksForUser(int userId){
        return taskDao.getTasksForUser(userId);
    }

    public void saveTask(Task task){
        executorService.execute(() ->taskDao.insertTask(task));
    }

    public void distributeTaskRandomly(Integer eventID){
    executorService.execute(() -> {
        List<Task>tasks=taskDao.getTasksForEventBlocking(eventID);

        Event event=eventDao.getEventByIdBlocking(eventID);

        if (tasks.isEmpty() ||event.getParticipantIds().isEmpty()){ //Todo:event,tasks, eventparticipants darf nicht null werden
            //keine Tasks vorhanden oder keine Teilnehmer..
        }
        else{
            List<Integer>participants=event.getParticipantIds();
            //Tasks zufällig an participants verteilen


        }




    });
    }
    public void deleteTask(Task task){
        executorService.execute(() -> taskDao.deleteTask(task));
    }

/*insert und update hier möglicerweise unnötig*/
    void insertTask(Task task){
        executorService.execute(() -> taskDao.insertTask(task));

    }
    void updateTask(Task task){
        executorService.execute(() -> taskDao.updateTask(task));
    }


    // Message-spezifische Methoden
    LiveData<List<Message>> getAllMessages(){
        return null;
    }
    public LiveData<List<Message>> getMessagesForEvent(int eventId){
        return null;
    }
    LiveData<List<Message>> getMessagesForGroup(int groupId){
        return null;
    }
    public void insertMessage(Message message){}
    void updateMessage(Message message){}
    void deleteMessage(Message message){}

}