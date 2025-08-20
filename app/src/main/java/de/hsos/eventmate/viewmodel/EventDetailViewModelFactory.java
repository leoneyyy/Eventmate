package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

//Hier wird die nicht die generische ViewModelFactory da TaskViewModel von der EventId abhägig ist


public class EventDetailViewModelFactory implements ViewModelProvider.Factory {

    private final Integer eventId;
    private final Application application;

    public EventDetailViewModelFactory(Integer eventId, Application application) {
        this.eventId = eventId;
        this.application = application;
    }

    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(EventDetailViewModel.class)) {
            return (T) new EventDetailViewModel(application, eventId);

        }
        throw new IllegalArgumentException("Unbekannte ViewModel class");

    }

}