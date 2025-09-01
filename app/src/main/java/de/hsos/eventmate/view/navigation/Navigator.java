package de.hsos.eventmate.view.navigation;

import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;
/**
 * Das  Navigator-Interface definiert den Vertrag für die Navigation
 * innerhalb der App zwischen verschiedenen Fragments.
 *
 * Dieses Interface legt ausschließlich die Methoden fest,
 * mit denen eine Navigation ausgelöst werden kann.
 * Die konkrete Umsetzung erfolgt der Klasse AppNavigator.</p>
 *
 * -Verantwortliche Person: Lisa Addai
 */
public interface Navigator {

        /**
         * Öffnet die Detailansicht eines bestimmten Events.
         *
         * @param eventId die eindeutige ID des Events, dessen Details angezeigt werden sollen
         */
        void openEventDetails(int eventId);
        /**
         * Öffnet die Oberfläche zur Erstellung einer neuen Aufgabe (Task).
         *
         * @param tvm das  TaskViewModel, das für die Erstellung des Tasks genutzt wird
         */
        void openTaskCreation(TaskViewModel tvm);

        /**
         * Öffnet die Oberfläche zur Erstellung eines neuen Events.
         *
         * @param evm das EventViewModel, das für die Erstellung des Events genutzt wird
         */
        void openEventCreation(EventViewModel evm);


        void navigateBack();


}
