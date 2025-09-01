/**
 * VieModelFactory für das GroupViewModel.
 * Erstellt Instanzen des GroupViewModel mit den erforderlichen Abhängigkeiten.
 * Verantwortliche Person: Lisa Addai
 */

package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.IEventRepository;
import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.Repository;




public class GroupViewModelFactory implements ViewModelProvider.Factory {

    private final Integer eventId;
    private final Application application;



    public GroupViewModelFactory(Integer eventId, Application application) {
        this.eventId = eventId;
        this.application = application;
    }

    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(GroupViewModel.class)) {
            Repository repository = new Repository(AppDataBase.getDatabase(application));
            IEventRepository eventRepo = repository;
            ITaskRepository taskRepo = repository;

            return (T) new GroupViewModel(application, eventId, eventRepo, taskRepo);

        }
        throw new IllegalArgumentException("Unbekannte ViewModel class");

    }

}