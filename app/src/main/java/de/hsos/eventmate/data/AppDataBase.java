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


@Database(
        entities = {
                User.class,
                Event.class,
                Group.class,
                Task.class,
                Message.class
        },
        version = 1,
        exportSchema = false
)
@TypeConverters({Converters.class}) // Hier können weitere TypeConverter hinzugefügt werden
public abstract class AppDataBase extends RoomDatabase {

    private static volatile AppDataBase INSTANCE;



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
                                    "event_database"  // Name der Datenbank
                            )
                            // Optional: Erlaubt Main Thread Queries (nur für Testing!)
                            // .allowMainThreadQueries()

                            // Optional: Fallback to destructive migration (Daten gehen verloren!)
                            .fallbackToDestructiveMigration()

                            // Optional: Pre-populate Database
                            // .addCallback(roomDatabaseCallback)

                            .build();
                }
            }
        }
        return INSTANCE;
    }

    // Optional: Database Callback für Initialisierung
    private static RoomDatabase.Callback roomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            // Hier könntest du Initial-Daten einfügen
            // z.B. Standard-User, Test-Daten etc.
        }

        @Override
        public void onOpen(@NonNull SupportSQLiteDatabase db) {
            super.onOpen(db);
            // Wird jedes Mal ausgeführt, wenn DB geöffnet wird
        }
    };

    // Optional: Database zerstören (für Testing)
    public static void destroyInstance() {
        INSTANCE = null;
    }

}
