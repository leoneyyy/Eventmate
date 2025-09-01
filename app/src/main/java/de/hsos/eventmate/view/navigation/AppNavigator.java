package de.hsos.eventmate.view.navigation;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import de.hsos.eventmate.R;
import de.hsos.eventmate.view.GroupFragment;
import de.hsos.eventmate.view.event.EventCreationFragment;
import de.hsos.eventmate.view.task.TaskCreationFragment;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;

/**
 * Navigator für Navigation zwischen Fragments.
 * Unterstützt sowohl Activity als auch Fragment als Ausgangspunkt.
 * <p>
 * -Verantwortliche Person: Lisa Addai
 */
public class AppNavigator implements Navigator {

    private final FragmentManager fragmentManager;

    /**
     * Konstruktor für Activities, die einen FragmentManager besitzen.
     *
     * @param fragmentManager der FragmentManager, der die Navigation verwaltet
     */
    public AppNavigator(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    /**
     * Konstruktor für Fragments. Nutzt den fragment.getParentFragmentManager()
     * um Zugriff auf den FragmentManager zu erhalten.
     *
     * @param fragment ein Fragment, aus dem heraus die Navigation gestartet wird
     */
    public AppNavigator(Fragment fragment) {
        this.fragmentManager = fragment.getParentFragmentManager();
    }

    /**
     * Öffnet die Detailansicht eines Events.
     * Dabei wird ein neues GroupFragment mit der übergebenen Event-ID erstellt
     * und im Fragment-Container ersetzt.
     *
     * @param eventId die eindeutige ID des Events, dessen Details angezeigt werden sollen
     */
    @Override
    public void openEventDetails(int eventId) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        GroupFragment detailFragment = GroupFragment.newInstance(eventId);
        transaction.replace(R.id.fragment_container, detailFragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }

    /**
     * Öffnet die Oberfläche zur Erstellung einer neuen Aufgabe (Task).
     * Ein  TaskCreationFragment wird mit einem  TaskViewModel instanziiert,
     * um die Datenbindung zu ermöglichen.
     *
     * @param vm ist das  TaskViewModel, das der Erstellung des Tasks dient
     */
    @Override
    public void openTaskCreation(TaskViewModel vm) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, new TaskCreationFragment(vm));
        transaction.addToBackStack(null);
        transaction.commit();
    }

    /**
     * Öffnet die Oberfläche zur Erstellung eines neuen Events.
     * Ein  EventCreationFragment wird mit einem  EventViewModel instanziiert,
     * um die Datenbindung zu ermöglichen.
     *
     * @param vm das  EventViewModel, das der Erstellung des Events dient
     */
    @Override
    public void openEventCreation(EventViewModel vm) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, new EventCreationFragment(vm));
        transaction.addToBackStack(null);
        transaction.commit();
    }

    public void navigateBack() {
        fragmentManager.popBackStack();
    }
}
