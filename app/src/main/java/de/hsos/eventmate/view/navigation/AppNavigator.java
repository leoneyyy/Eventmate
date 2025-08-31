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
 * Navigator für App-weite Navigation von Fragments.
 * Unterstützt sowohl Activity als auch Fragment als Ausgangspunkt.
 */
public class AppNavigator implements Navigator {

    private final FragmentManager fragmentManager;

    // Konstruktor für Activity
    public AppNavigator(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    // Konstruktor für Fragment
    public AppNavigator(Fragment fragment) {
        this.fragmentManager = fragment.getParentFragmentManager();
    }

    @Override
    public void openEventDetails(int eventId) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        GroupFragment detailFragment = GroupFragment.newInstance(eventId);
        transaction.replace(R.id.fragment_container, detailFragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }

    @Override
    public void openTaskCreation(TaskViewModel vm) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, new TaskCreationFragment(vm));
        transaction.addToBackStack(null);
        transaction.commit();
    }

    @Override
    public void openEventCreation(EventViewModel vm) {
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, new EventCreationFragment(vm));
        transaction.addToBackStack(null);
        transaction.commit();
    }
}
