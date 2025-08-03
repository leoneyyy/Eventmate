package de.hsos.eventmate.data;

public interface Repository {

    UserDao userDao();
    EventDao eventDao();
    GroupDao groupDao();
    TaskDao taskDao();
    MessageDao messageDao();

    Repository(AppDataBase appDataBase) {
        // Initialize DAOs with the provided AppDataBase instance
        this.userDao = appDataBase.userDao();
        this.eventDao = appDataBase.eventDao();
        this.groupDao = appDataBase.groupDao();
        this.taskDao = appDataBase.taskDao();
        this.messageDao = appDataBase.messageDao();
    }
}
