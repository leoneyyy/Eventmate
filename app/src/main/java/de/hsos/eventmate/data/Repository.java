package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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

    private final ExecutorService executorService; // ExecutorService für Asynchrone Datenbankoperationen

    public Repository(AppDataBase appDataBase){
        userDao = appDataBase.userDao();
        eventDao = appDataBase.eventDao();
        groupDao = appDataBase.groupDao();
        taskDao = appDataBase.taskDao();
        messageDao = appDataBase.messageDao();

        executorService= Executors.newSingleThreadExecutor();
    }
    LiveData<List<User>> getAllUsers(){
    return null;
    }
    void insertUser(User user){}
    void updateUser(User user){}
    void deleteUser(User user){}

    // Event-spezifische Methoden

    //Gibt alle Events für einen User zurück
    LiveData<List<Event>> getAllEvents(Integer userId){
        return eventDao.getEventsForUser(userId);
    }

    //Gibt einzelnes Event zurück
    LiveData<Event> getEvent(Integer eventID){
    return eventDao.getEventById(eventID);
    }

    //Entweder wird ein neues Event erstellt oder ein vorhandenes aktualisiert
   public void saveEvent(Event event){
        executorService.execute(() ->{
            if (event.getEventId() == null){
                eventDao.insertEvent(event);
            } else {
                eventDao.updateEvent(event);
            }


    });
    }
    public void insertEvent(Event event){

    }
    public void updateEvent(Event event){

    }
    public void deleteEvent(Event event){
    executorService.execute(() -> eventDao.deleteEvent(event));
    }

    public void addParticipantToEvent(Event event, User user){

    }

    public void removeParticipantFromEvent(Event event, User user){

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
    void insertGroup(Group group){

    }
    void updateGroup(Group group){

    }
    void deleteGroup(Group group){}

    // Task-spezifische Methoden
    LiveData<List<Task>> getAllTasks(){
        return null;
    }
    LiveData<List<Task>> getTasksForUser(int userId){
        return null;
    }
    void insertTask(Task task){

    }
    void updateTask(Task task){}
    void deleteTask(Task task){

    }

    // Message-spezifische Methoden
    LiveData<List<Message>> getAllMessages(){
        return null;
    }
    LiveData<List<Message>> getMessagesForEvent(int eventId){
        return null;
    }
    LiveData<List<Message>> getMessagesForGroup(int groupId){
        return null;
    }
    void insertMessage(Message message){}
    void updateMessage(Message message){}
    void deleteMessage(Message message){}

}