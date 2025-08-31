package de.hsos.eventmate.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.IEventRepository;
import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.IUserRepository;
import de.hsos.eventmate.data.Repository;

public class TaskViewModelFactory implements ViewModelProvider.Factory {

    private final Application application;
    private final Integer userId;

    public TaskViewModelFactory(@NonNull Application application, @NonNull Integer userId) {
        this.application = application;
        this.userId = userId;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(TaskViewModel.class)) {
            ITaskRepository taskRepo = Repository.getInstance(application);
            IUserRepository userRepo = Repository.getInstance(application);

            // Hier wird das TaskViewModel mit den übergebenen Parametern instanziiert
            return (T) new TaskViewModel(application, userId, taskRepo, userRepo);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}