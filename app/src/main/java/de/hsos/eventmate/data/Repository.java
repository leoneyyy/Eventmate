package de.hsos.eventmate.data;

import androidx.lifecycle.LiveData;

import java.util.List;

import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Group;
import de.hsos.eventmate.model.Message;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.User;

public interface Repository {

    UserDao userDao();

    EventDao eventDao();

    GroupDao groupDao();

    TaskDao taskDao();

    MessageDao messageDao();

    LiveData<List<User>> getAllUsers();
    void insertUser(User user);
    void updateUser(User user);
    void deleteUser(User user);

    // Event-spezifische Methoden
    LiveData<List<Event>> getAllEvents();
    LiveData<List<Event>> getEventsForUser(int userId);
    void insertEvent(Event event);
    void updateEvent(Event event);
    void deleteEvent(Event event);

    // Group-spezifische Methoden
    LiveData<List<Group>> getAllGroups();
    LiveData<List<Group>> getGroupsForUser(int userId);
    void insertGroup(Group group);
    void updateGroup(Group group);
    void deleteGroup(Group group);

    // Task-spezifische Methoden
    LiveData<List<Task>> getAllTasks();
    LiveData<List<Task>> getTasksForUser(int userId);
    void insertTask(Task task);
    void updateTask(Task task);
    void deleteTask(Task task);

    // Message-spezifische Methoden
    LiveData<List<Message>> getAllMessages();
    LiveData<List<Message>> getMessagesForEvent(int eventId);
    LiveData<List<Message>> getMessagesForGroup(int groupId);
    void insertMessage(Message message);
    void updateMessage(Message message);
    void deleteMessage(Message message);

}