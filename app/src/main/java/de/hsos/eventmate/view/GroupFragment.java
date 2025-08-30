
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
import de.hsos.eventmate.view.task.OnTaskUpdateListener;
import de.hsos.eventmate.view.task.TaskAdapter;
import de.hsos.eventmate.viewmodel.GroupViewModel;
import de.hsos.eventmate.viewmodel.GroupViewModelFactory;
import de.hsos.eventmate.viewmodel.TaskViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModelFactory;

public class GroupFragment extends Fragment implements OnTaskUpdateListener {


    private static final String ARG_EVENT_ID = "EVENT_ID";


    private EventDetailsFragmentBinding binding;

    private GroupViewModel groupViewModel;
    private TaskAdapter taskAdapter;
    private RecyclerView taskList;
    private Integer eventId;
    private TaskViewModel taskViewModel;

    private final SimpleDateFormat inputSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());


    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());


    // Public no-argument constructor is still required
    public GroupFragment() {
    }




    public static GroupFragment newInstance(int eventId) {
        GroupFragment fragment = new GroupFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_EVENT_ID, eventId);
        fragment.setArguments(args);
        return fragment;
    }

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

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = EventDetailsFragmentBinding.inflate(inflater, container, false);


        if (eventId == -1) {
            Log.e("EventDetailFragment", "Ungültige EventID erhalten.");

        } else {
            Log.d("EventDetailFragment", "EventID erhalten: " + eventId);


            initializeViewModel(eventId);


            setUpTaskList();
            observeViewModel();


            initializeCardViews();

        }

        // Die Root-View zurückgeben
        return binding.getRoot();
    }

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

    // --- Housekeeping: Clean up the binding reference to prevent memory leaks ---
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void initializeViewModel(Integer eventId) {
        GroupViewModelFactory factory = new GroupViewModelFactory(eventId, requireActivity().getApplication());
        groupViewModel = new ViewModelProvider(this, factory).get(GroupViewModel.class);

        TaskViewModelFactory taskfactory = new TaskViewModelFactory(requireActivity().getApplication(), 1);
        taskViewModel = new ViewModelProvider(this, taskfactory).get(TaskViewModel.class);
    }

    // No need to pass views anymore, as they are accessible via the binding object
    private void initializeCardViews() {
        setUpCardView(binding.dueDate, "Datum", "Datum fehlt", R.drawable.calendar_month_24px);
        setUpCardView(binding.tasksLeft, "Aufgaben", "Aufgaben fehlen", R.drawable.assignment);
    }

    private void observeViewModel() {
        // Event data observer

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

                // 2. Aktualisiere die CardView mit der korrekten Anzahl
                String tasksLeftText = tasks.size() + " Aufgaben";
                setUpCardView(binding.tasksLeft, "Aufgaben", tasksLeftText, R.drawable.assignment);

                // 3. (***DIE WICHTIGE ÄNDERUNG***)
                //    Gib dieselbe Liste direkt an den TaskAdapter weiter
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


    }

    private void setUpTaskList() {
        // Access RecyclerView through binding object
        binding.taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
        taskAdapter = new TaskAdapter(new ArrayList<>(),"ㅤ");
        binding.taskList.setAdapter(taskAdapter);

        taskAdapter.setOnTaskUpdateListener(task -> {
          //  taskViewModel.markTaskCompleted(task);
            taskAdapter.setOnTaskUpdateListener(this);
        });
    }


    private void setUpCardView(DateTimeCardBinding cardBinding, String title, String subtitle, int iconResource) {

        if (cardBinding != null) {
            cardBinding.cardTitle.setText(title);
            cardBinding.cardSubtitle.setText(subtitle);
            cardBinding.cardIcon.setImageResource(iconResource);
        }
    }

    @Override
    public void onTaskCompletedChanged(Task task) {

        groupViewModel.updateTask(task);
    }
}