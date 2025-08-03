package de.hsos.eventmate.data;

public abstract class AppDataBase {

    abstract UserDao userDao();
    abstract EventDao eventDao();
    abstract GroupDao groupDao();
    abstract TaskDao taskDao();
    abstract MessageDao messageDao();

}
