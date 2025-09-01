package de.hsos.eventmate;

import android.app.Application;
import androidx.arch.core.executor.testing.InstantTaskExecutorRule;
import androidx.lifecycle.MutableLiveData;
import de.hsos.eventmate.data.ITaskRepository;
import de.hsos.eventmate.data.IUserRepository;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class TaskViewModelTest {

    @Rule
    public InstantTaskExecutorRule instantTaskExecutorRule = new InstantTaskExecutorRule();

    @Mock
    private ITaskRepository mockTaskRepository;
    @Mock
    private IUserRepository mockUserRepository;
    @Mock
    private Application mockApplication;

    private TaskViewModel taskViewModel;
    private final int TEST_USER_ID = 1;

    @Before
    public void setUp() {
        when(mockUserRepository.getTasksForUser(TEST_USER_ID)).thenReturn(new MutableLiveData<>());
        when(mockTaskRepository.getAllTasks(TEST_USER_ID)).thenReturn(new MutableLiveData<>());

        taskViewModel = new TaskViewModel(mockApplication, TEST_USER_ID, mockTaskRepository, mockUserRepository);
    }



    @Test
    public void updateDescription_updatesLiveData() {
        // Arrange
        String newDescription = "Updated Task Description";

        // Act
        taskViewModel.updateDescription(newDescription);

        // Assert
        assertEquals(newDescription, taskViewModel.getDescription().getValue());
    }


    @Test
    public void markTaskCompleted_setsCompletedAndSaves() {
        // Arrange
        Task task = new Task.Builder("Test Task").build();
        task.setCompleted(false);

        // Act
        taskViewModel.markTaskCompleted(task);

        // Assert
        ArgumentCaptor<Task> taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(mockTaskRepository).saveTask(taskCaptor.capture());
        assertTrue(taskCaptor.getValue().isCompleted());
    }
}
