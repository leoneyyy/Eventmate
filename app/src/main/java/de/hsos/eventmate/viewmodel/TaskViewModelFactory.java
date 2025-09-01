/**
 * ViewModelFactory für das TaskViewModel.
 * Diese Factory wird verwendet, um eine Instanz des TaskViewModel mit den erforderlichen Parametern zu erstellen.
 * Sie implementiert das ViewModelProvider.Factory Interface.
 * <p>
 * Verantwortliche Person: Lisa Addai
 */

package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.IUserRepository;
import de.hsos.eventmate.data.Repository;

public class TaskViewModelFactory implements ViewModelProvider.Factory {

    private final Application application;
    private final Integer userId;


    /**
     * Konstruktor für die TaskViewModelFactory.
     *
     * @param application Die Application-Instanz.
     * @param userId      Die ID des Benutzers, für den das ViewModel erstellt wird.
     */
    public TaskViewModelFactory(@NonNull Application application, @NonNull Integer userId) {
        this.application = application;
        this.userId = userId;
    }


    /**
     * Erstellt eine Instanz des TaskViewModel.
     *
     * @param modelClass Die Klasse des ViewModels, das erstellt werden soll.
     * @param <T>        Der Typ des ViewModels.
     * @return Eine Instanz des TaskViewModel.
     * @throws IllegalArgumentException Wenn die angeforderte ViewModel-Klasse unbekannt ist.
     */
    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(TaskViewModel.class)) {
            ITaskRepository taskRepo = Repository.getInstance(application);
            IUserRepository userRepo = Repository.getInstance(application);


            return (T) new TaskViewModel(application, userId, taskRepo, userRepo);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}