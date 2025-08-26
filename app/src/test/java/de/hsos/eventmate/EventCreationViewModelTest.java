package de.hsos.eventmate;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import androidx.arch.core.executor.testing.InstantTaskExecutorRule;
import androidx.lifecycle.MutableLiveData;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.Date;

import de.hsos.eventmate.data.Repository;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.User;
import de.hsos.eventmate.viewmodel.EventCreationViewModel;

@RunWith(MockitoJUnitRunner.class)
public class EventCreationViewModelTest {

    @Rule
    public InstantTaskExecutorRule instantTaskExecutorRule = new InstantTaskExecutorRule();

    @Mock
    private Repository mockRepository;

    @Captor
    private ArgumentCaptor<Event> eventArgumentCaptor;

    private EventCreationViewModel viewModel;

    @Before
    public void setUp() {
        viewModel = new EventCreationViewModel(mockRepository);
    }

    // Erfolgsfall: Alle Pflichtfelder gesetzt
    @Test
    public void testCreateEvent_WithValidData_CallsRepositoryAndDismisses() {
        viewModel.updateTitle("Test Event");
        viewModel.updateDescription("Test Description");
        viewModel.updateLocation("Test Location");
        viewModel.updateDateTime(new Date());
        viewModel.updateAssignmentType("SelfSelection");

        User user = new User("Alice");
        Task task = new Task("Test Task");

        viewModel.updateParticipants(Arrays.asList(user));
        viewModel.updateTasks(Arrays.asList(task));

        // ACT
        viewModel.createEvent();

        // ASSERT
        verify(mockRepository).saveEvent(eventArgumentCaptor.capture());

        Event capturedEvent = eventArgumentCaptor.getValue();
        assertNotNull(capturedEvent);
        assertEquals("Test Event", capturedEvent.getTitle());
        assertEquals("Test Description", capturedEvent.getDescription());
        assertEquals("Test Location", capturedEvent.getLocation());
//        assertEquals(1, capturedEvent.getParticipants().size());
//        assertEquals("Alice", capturedEvent.getParticipants().get(0).getUsername());
//        assertEquals(1, capturedEvent.getTasks().size());
//        assertEquals("Test Task", capturedEvent.getTasks().get(0).getTaskName());

        assertTrue(viewModel.getDismissEvent().getValue());
    }

    // Fehlerfall: Titel fehlt
    @Test
    public void testCreateEvent_WithEmptyTitle_SetsError() {
        viewModel.updateDescription("Beschreibung");
        viewModel.updateLocation("Ort");
        viewModel.updateDateTime(new Date());
        viewModel.updateAssignmentType("SelfSelection");

        viewModel.createEvent();

        assertEquals("Titel darf nicht leer sein", viewModel.getError().getValue());
        verifyNoInteractions(mockRepository);
        assertNotEquals(Boolean.TRUE, viewModel.getDismissEvent().getValue());
    }

    // Fehlerfall: Datum fehlt
    @Test
    public void testCreateEvent_WithNullDate_SetsError() {
        viewModel.updateTitle("Titel");
        viewModel.updateDescription("Beschreibung");
        viewModel.updateLocation("Ort");
        viewModel.updateAssignmentType("SelfSelection");

        viewModel.createEvent();

        assertEquals("Bitte wählen sie ein Datum", viewModel.getError().getValue());
        verifyNoInteractions(mockRepository);
    }

    // Fehlerfall: Location fehlt
    @Test
    public void testCreateEvent_WithEmptyLocation_SetsError() {
        viewModel.updateTitle("Titel");
        viewModel.updateDescription("Beschreibung");
        viewModel.updateDateTime(new Date());
        viewModel.updateAssignmentType("SelfSelection");

        viewModel.createEvent();

        assertEquals("Ort darf nicht leer sein", viewModel.getError().getValue());
        verifyNoInteractions(mockRepository);
    }

    // Fehlerfall: Description fehlt
    @Test
    public void testCreateEvent_WithEmptyDescription_SetsError() {
        viewModel.updateTitle("Titel");
        viewModel.updateLocation("Ort");
        viewModel.updateDateTime(new Date());
        viewModel.updateAssignmentType("SelfSelection");

        viewModel.createEvent();

        assertEquals("Beschreibung darf nicht leer sein", viewModel.getError().getValue());
        verifyNoInteractions(mockRepository);
    }

    // Fehlerfall: AssignmentType fehlt
    @Test
    public void testCreateEvent_WithEmptyAssignmentType_SetsError() {
        viewModel.updateTitle("Titel");
        viewModel.updateDescription("Beschreibung");
        viewModel.updateLocation("Ort");
        viewModel.updateDateTime(new Date());

        viewModel.createEvent();

        assertEquals("Bitte wählen sie eine Zuweisungsart", viewModel.getError().getValue());
        verifyNoInteractions(mockRepository);
    }
}
