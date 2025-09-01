/**
 *
 *  die Klasse stellt die EventDetail-Ansicht dar.
 *  Sie zeigt detaillierte Informationen zu einem ausgewählten Event an, einschließlich Titel, Beschreibung, Ort, Datum und einer Liste von Aufgaben.
 *  Die Klasse verwendet ViewModel, um Event-Daten zu verwalten und zu beobachten.
 *  Sie implementiert auch die OnTaskUpdateListener-Schnittstelle, um auf Änderungen bei Aufgaben zu reagieren.
 *  Die Klasse aktualisiert die UI-Komponenten basierend auf den Daten aus dem ViewModel.
 *  Sie bietet Funktionen zum Bearbeiten und Löschen von Events über die Toolbar.
 * Verantwortliche Person: Leon Schlender und Lisa Addai
 */
package de.hsos.eventmate.view;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import de.hsos.eventmate.R;
import de.hsos.eventmate.databinding.DateTimeCardBinding;
import de.hsos.eventmate.databinding.EventDetailsFragmentBinding;
import de.hsos.eventmate.model.Task;
import de.hsos.eventmate.model.User;
import de.hsos.eventmate.view.task.OnTaskUpdateListener;
import de.hsos.eventmate.view.task.TaskAdapter;
import de.hsos.eventmate.view.task.TaskClickListener;
import de.hsos.eventmate.viewmodel.GroupViewModel;
import de.hsos.eventmate.viewmodel.GroupViewModelFactory;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModelFactory;

public class GroupFragment extends Fragment implements OnTaskUpdateListener {


    private static final String ARG_EVENT_ID = "EVENT_ID";


    private EventDetailsFragmentBinding binding;

    private GroupViewModel groupViewModel;
    private TaskAdapter taskAdapter;
    private UserAdapter userAdapter;
    private RecyclerView taskList;

    private RecyclerView participantRecyclerView;
    private Integer eventId;
    private TaskViewModel taskViewModel;

    private final SimpleDateFormat inputSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());


    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());


    // Public no-argument constructor is still required
    public GroupFragment() {
    }


    /** Statische Methode zum Erstellen einer neuen Instanz des Fragments mit der Event-ID als Argument.
     *
     * @param eventId Die ID des anzuzeigenden Events.
     * @return Eine neue Instanz von EventDetailFragment.
     */


    public static GroupFragment newInstance(int eventId) {
        GroupFragment fragment = new GroupFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_EVENT_ID, eventId);
        fragment.setArguments(args);
        return fragment;
    }

    /** onCreate
     * Liest die Event-ID aus den Argumenten aus.
     * @param savedInstanceState Gespeicherter Zustand
     */

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Get arguments here, it's safer
        if (getArguments() != null) {
            eventId = getArguments().getInt(ARG_EVENT_ID, -1);
        } else {
            eventId = -1;
        }
    }

    /** onCreateView
     * Initialisiert die View des Fragments, setzt die ViewModel, RecyclerView, Listener und Observer auf
     * @param inflater LayoutInflater zum Inflaten der View
     * @param container Container ViewGroup
     * @param savedInstanceState Gespeicherter Zustand
     * @return Die erstellte View
     **/

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = EventDetailsFragmentBinding.inflate(inflater, container, false);


        if (eventId == -1) {
            Log.e("EventDetailFragment", "Ungültige EventID erhalten.");

        } else {
            Log.d("EventDetailFragment", "EventID erhalten: " + eventId);


            initializeViewModel(eventId);


            setUpTaskList();
            setUpParticipantList();
            observeViewModel();


            initializeCardViews();

        }

        // Die Root-View zurückgeben
        return binding.getRoot();
    }

    /** onViewCreated
     * Initialisiert das ViewModel, setzt Observer und ClickListener.
     * @param view Die erstellte View
     * @param savedInstanceState Gespeicherter Zustand
     */

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // It's good practice to interact with the Activity's UI in onViewCreated
        if (getActivity() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) getActivity();
            mainActivity.updateToolbar("Event Details", R.drawable.more,R.drawable.outline_arrow_back);
            mainActivity.setToolBarLeftIcon(v -> {
getParentFragmentManager().popBackStack();
                mainActivity.updateToolbar("Home",0,R.drawable.icon_profile_placeholder2);
            });
            //Logik onClickListener für rechtes icon
            mainActivity.setToolBarRightIcon(v -> {
                PopupMenu popupMenu = new PopupMenu(this.getContext(), v);
                popupMenu.getMenuInflater().inflate(R.menu.event_options_menu, popupMenu.getMenu());

                popupMenu.setOnMenuItemClickListener(item -> {
                    int id=item.getItemId();
                    if(id==R.id.action_edit_event){
                        if (eventId != null && eventId != -1) {
                            EditEventFragment editFragment = EditEventFragment.newInstance(eventId);
                            getParentFragmentManager().beginTransaction()
                                    .replace(R.id.fragment_container, editFragment) // Ersetze R.id.your_fragment_container_id mit der ID deines Fragment-Containers in der MainActivity
                                    .addToBackStack(null) // Wichtig, damit der Zurück-Button funktioniert
                                    .commit();
                        }
                        //Edit event
                        return true;
                    }else if(id==R.id.action_delete_event){
                        //Delete event
                        deleteEventWithConfirmation();

                        return true;
                    }

                    return false;
                });
popupMenu.show();
            });

        }
    }


    /** Methode zum Löschen eines Events mit Bestätigungsdialog.
     * Zeigt einen AlertDialog an, um das Löschen zu bestätigen.
     * Wenn bestätigt, wird das Event über das ViewModel gelöscht und zum vorherigen Fragment zurückgekehrt.
     */
    private void deleteEventWithConfirmation() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Event löschen")
                .setMessage("Soll das Event wirklich gelöscht werden?")
                .setPositiveButton("Ja", (dialog, which) -> {
                    // Lösche das Event
                    groupViewModel.deleteEvent(eventId);
                    getParentFragmentManager().popBackStack();
                })
                .setNegativeButton("Nein", (dialog, which) -> {
                    dialog.dismiss();
                })
                .show();

    }


    /** onDestroyView
     * Bereinigt die Binding-Referenz, um Speicherlecks zu vermeiden.
     */

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    /** Initialisiert das ViewModel mit der übergebenen Event-ID.
     * @param eventId Die ID des anzuzeigenden Events.
     */

    private void initializeViewModel(Integer eventId) {
        GroupViewModelFactory factory = new GroupViewModelFactory(eventId, requireActivity().getApplication());
        groupViewModel = new ViewModelProvider(this, factory).get(GroupViewModel.class);

        TaskViewModelFactory taskfactory = new TaskViewModelFactory(requireActivity().getApplication(), 1);
        taskViewModel = new ViewModelProvider(this, taskfactory).get(TaskViewModel.class);
    }


    private void initializeCardViews() {
        setUpCardView(binding.dueDate, "Datum", "Datum fehlt", R.drawable.calendar_month_24px);
        setUpCardView(binding.tasksLeft, "Aufgaben", "Aufgaben fehlen", R.drawable.assignment);
    }

    /** Beobachtet Änderungen im ViewModel und aktualisiert die UI entsprechend.
     * Aktualisiert Titel, Beschreibung, Ort, Datum und Aufgabenliste basierend auf den Daten aus dem ViewModel.
     * Setzt auch die ProgressBar und deren Text.
     */
    private void observeViewModel() {


        groupViewModel.getEvent().observe(getViewLifecycleOwner(), event -> {
            if (event != null && binding != null) {
                Log.d("EventDetailFragment", "Event geladen: " + event.getTitle());

                binding.eventTitle.setText(event.getTitle());
                binding.descriptionText.setText(event.getDescription());
                binding.locationText.setText(event.getLocation());

                String dateString;
                Date eventDate = null;
                if (event.getDateTime() != null && !event.getDateTime().isEmpty()) {
                    try {
                        eventDate = inputSdf.parse(event.getDateTime());
                    } catch (ParseException e) {
                        Log.e("EventDetailFragment", "Datum-String konnte nicht geparst werden: " + event.getDateTime(), e);
                    }
                }

                if (eventDate != null) {
                    dateString = sdf.format(eventDate);
                } else {
                    dateString = "Kein Datum festgelegt";
                }

                setUpCardView(binding.dueDate, "Datum", dateString, R.drawable.calendar_month_24px);

                // 1. Hole die Tasks aus dem Event-Objekt
                List<Task> tasks = event.getTasks(); // Annahme: event.getTasks() gibt List<Task> zurück


                String tasksLeftText = tasks.size() + " Aufgaben";
                setUpCardView(binding.tasksLeft, "Aufgaben", tasksLeftText, R.drawable.assignment);


                if (taskAdapter != null) {
                    Log.d("EventDetailFragment", "Adapter wird aktualisiert mit: " + tasks.size() + " Tasks.");
                    taskAdapter.setTasks(tasks);
                }
            }
        });
        groupViewModel.getProgressPercentage().observe(getViewLifecycleOwner(), percentage -> {
            if (percentage != null) {
                // Die ProgressBar auf den neuen Wert setzen
                binding.progressBar.setProgress(percentage);


               binding.progressHeading.setText(3 + "%");
            }
        });
        observeTasks();
        observeParticipants();



    }


    /** Setzt die RecyclerView für die Aufgabenliste auf.
     * Initialisiert den TaskAdapter und setzt ihn auf die RecyclerView.
     * Definiert den OnTaskUpdateListener, um auf Änderungen bei Aufgaben zu reagieren.
     */
    private void setUpTaskList() {

        binding.taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
        taskAdapter = new TaskAdapter(new ArrayList<>(), TaskAdapter.Mode.EVENT);
        binding.taskList.setAdapter(taskAdapter);

        taskAdapter.setOnTaskUpdateListener(task -> {
         taskAdapter.setOnTaskUpdateListener(this);
        });

        taskAdapter.setOnTaskActionListener(new TaskClickListener() {
            @Override
            public void onDeleteTask(Task task) {
                groupViewModel.deleteTask(task); // ViewModel kümmert sich um Daten
            }

            @Override
            public void onAssignTask(Task task) {
                // z.B. Dialog öffnen, User auswählen, dann ViewModel.updateTaskAssignment(...)
                //showAssignTaskDialog(task);
            }

            @Override
            public void onEditTask(Task task) {
                // showEditTaskDialog(task);
            }

        });
    }

    private void setUpParticipantList() {
        binding.participantList.setLayoutManager(new LinearLayoutManager(requireContext()));
        userAdapter= new UserAdapter(new ArrayList<>());
        binding.participantList.setAdapter(userAdapter);

        userAdapter.setOnUserClickListener(new UserClickListener() {
            @Override
            public void onAssignTaskToUser(User user) {
                //showAssignTaskDialogToUser(user);
            }

            @Override
            public void onRemoveUserFromEvent(User user) {
                groupViewModel.removeUserFromEvent(user);
            }
        });


    }

   private void observeParticipants() {
        groupViewModel.getEvent().observe(getViewLifecycleOwner(), event -> {
            if (event != null && event.getParticipants() != null) {
                userAdapter.setUsers(event.getParticipants());
            }
        });
    }
    private void observeTasks() {
        groupViewModel.getEventTasks().observe(getViewLifecycleOwner(), tasks -> {
            if (tasks != null && taskAdapter != null) {
                taskAdapter.setTasks(tasks);
            }
        });
    }







    /** Hilfsmethode zum Einrichten einer CardView.
     * Setzt den Titel, Untertitel und das Icon der übergebenen CardView.
     * @param cardBinding Das Binding-Objekt der CardView
     * @param title Der Titel der CardView
     * @param subtitle Der Untertitel der CardView
     * @param iconResource Die Ressource des Icons der CardView
     */

    private void setUpCardView(DateTimeCardBinding cardBinding, String title, String subtitle, int iconResource) {

        if (cardBinding != null) {
            cardBinding.cardTitle.setText(title);
            cardBinding.cardSubtitle.setText(subtitle);
            cardBinding.cardIcon.setImageResource(iconResource);
        }
    }


    /** onTaskCompletedChanged
     * Wird aufgerufen, wenn sich der Status einer Aufgabe ändert.
     * Aktualisiert die Aufgabe im ViewModel.
     * @param task Die aktualisierte Aufgabe
     */
    @Override
    public void onTaskCompletedChanged(Task task) {

        groupViewModel.updateTask(task);
    }
}