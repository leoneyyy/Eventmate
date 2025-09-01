/** Generische ViewModelFactory um ViewModels zu erstellen
 *
 * Verantwortliche Person: Lisa Addai
 */

package de.hsos.eventmate.viewmodel;

import android.app.Application;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import de.hsos.eventmate.data.AppDataBase;
import de.hsos.eventmate.data.Repository;

public class GenericViewModelFactory implements ViewModelProvider.Factory {

    private final Repository repository;
    private final Application application;
    private final Integer userID;



    private final Map<Class<? extends ViewModel>, Supplier<ViewModel>> creators;

    public GenericViewModelFactory(Application application, Repository repository,Integer userID) {
        this.application = application;
        this.repository = repository;
        this.userID = userID;

        this.creators=new HashMap<>();


        creators.put(EventViewModel.class, () -> new EventViewModel(application,userID,repository));


    }

    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Supplier<? extends ViewModel> creator = creators.get(modelClass);
        if (creator == null) {
            for (Map.Entry<Class<? extends ViewModel>, Supplier<ViewModel>> entry : creators.entrySet()) {
                if (modelClass.isAssignableFrom(entry.getKey())) {
                    creator = entry.getValue();
                    break;
                }
    }
            if (creator == null) {
                throw new IllegalArgumentException("unknown model class " + modelClass);
            }
        }
        try {
            return (T) creator.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }



    }
}
