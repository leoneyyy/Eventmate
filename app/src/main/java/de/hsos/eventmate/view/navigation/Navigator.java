package de.hsos.eventmate.view.navigation;

import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;

public interface Navigator {

        void openEventDetails(int eventId);
        void openTaskCreation(TaskViewModel vm);
        void openEventCreation(EventViewModel vm);


}
