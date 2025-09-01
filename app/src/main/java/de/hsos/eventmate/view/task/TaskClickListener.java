package de.hsos.eventmate.view.task;

import de.hsos.eventmate.model.Task;

public interface TaskClickListener {

    void onEditTask(Task task);
    void onDeleteTask(Task task);

    void onAssignTask(Task task);

}
