package de.hsos.eventmate.data;

import androidx.annotation.NonNull;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import de.hsos.eventmate.model.Converters;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.User;
import de.hsos.eventmate.model.Group;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.Message;
import androidx.sqlite.db.SupportSQLiteDatabase;

import android.app.Application;
import android.content.Context;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


@Database(
        entities = {
                User.class,
                Event.class,
                Group.class,
                Task.class,
                Message.class
        },
        version = 4,
        exportSchema = false
)
@TypeConverters({Converters.class}) // Hier können weitere TypeConverter hinzugefügt werden
public abstract class AppDataBase extends RoomDatabase {

    private static volatile AppDataBase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);


    abstract UserDao userDao();

    abstract EventDao eventDao();

    abstract GroupDao groupDao();

    abstract TaskDao taskDao();

    abstract MessageDao messageDao();

    //Erstellt und gibt die Singleton-Instanz der Datenbank zurück
    //einzige Instanz der Appdatabase
    public static AppDataBase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDataBase.class,
                                    "event_database"
                            )
                            .fallbackToDestructiveMigration()
                            .addCallback(roomDatabaseCallback) // Hinzufügen des Callbacks
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static RoomDatabase.Callback roomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            // Der Code, der die Fehler verursacht hat, muss hier eingefügt werden.
            databaseWriteExecutor.execute(() -> {
                UserDao userDao = INSTANCE.userDao();

                // Reserviere den ersten Nutzer mit der festen ID 1
                User me = new User.Builder("Ich", "ich@example.com")
                        .userId(1)
                        .build();
                userDao.insertUser(me);

                // Vorgeferigte User für die Tests
                User user2 = new User.Builder("Joseph", "joseph@example.com").build();
                User user3 = new User.Builder("Max", "max@example.com").build();
                User user4 = new User.Builder("Julia", "julia@example.com").build();
                User user5 = new User.Builder("Peter", "peter@example.com").build();
                User user6 = new User.Builder("Anna", "anna@example.com").build();


                userDao.insertUser(user2);
                userDao.insertUser(user3);
                userDao.insertUser(user4);
                userDao.insertUser(user5);
                userDao.insertUser(user6);
            });
        }

        @Override
        public void onOpen(@NonNull SupportSQLiteDatabase db) {
            super.onOpen(db);
        }
    };

    public static void destroyInstance() {
        INSTANCE = null;
    }
}