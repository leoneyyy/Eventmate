package de.hsos.eventmate.view;

import static androidx.databinding.DataBindingUtil.setContentView;

import android.app.ActionBar;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Event;
import de.hsos.eventmate.viewmodel.ChatViewModel;
import de.hsos.eventmate.viewmodel.EventDetailViewModel;
import de.hsos.eventmate.viewmodel.EventDetailViewModelFactory;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;

public class EventDetailFragment extends Fragment {
    private EventViewModel eventViewModel;
    private TaskViewModel taskViewModel;
    private EventDetailViewModel eventDetailViewModel;

    private ChatViewModel chatViewModel;

    private TextView eventTitle;
    private TextView eventDescription; //Date, time, tasks, location etc
    private TextView taskTitle;
    private TextView taskDescription;

    private Button distributeTasks;

    private RecyclerView participantList;
    private RecyclerView taskList;

    private TaskAdapter taskAdapter;
    private Integer eventId;

    // private RecyclerView chatMessages;




    //Leerer Konstruktor für Fragmentmanager

    public EventDetailFragment(){

    }


    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        if(getArguments() != null){
            eventId = getArguments().getInt("EVENT_ID");
        }
    }


    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.event_details_fragment, container, false);


        eventDescription = view.findViewById(R.id.description_text);
        taskList = view.findViewById(R.id.task_list);
        //participantList = view.findViewById(R.id.);
        //chatMessages = view.findViewById(R.id.chat_messages);

        View cardLayoutDueDate = view.findViewById(R.id.dueDate);
        View cardLayoutTasksLeft = view.findViewById(R.id.tasksLeft);

        initalizeCardViews(cardLayoutDueDate,cardLayoutTasksLeft);

        Bundle arguments = getArguments();
        if(arguments != null&&arguments.containsKey("EVENT_ID")){
            eventId = arguments.getInt("EVENT_ID",-1);
            if(eventId == -1){
                Log.e("EventDetailFragment", "Ungültiger EventID erhalten: " + eventId);
            }else{
                Log.d("EventDetailFragment", "EventID erhalten: " + eventId);
            }
        }

initializeViewModels(eventId);
//setupTaskList
// observeViewModels();
        return view;
    }

public void onViewCreated(View view, Bundle savedInstanceState){
  /*  if(actionBar != null){
        ActionBar actionBar =((MainActivity) requireActivity()).getSupportActionBar();
        actionBar.setTitle("Event Details");
        //zurück pfeil
        actionBar.setDisplayHomeAsUpEnabled(true);
    }

    ImageView profileIcon = view.findViewById(R.id.profile_icon);
    ImageView notificationIcon = view.findViewById(R.id.notification_icon);

   */

    if(eventId != null){
        String eventTitle="dies ist ein Test";
        taskAdapter.setEventTitle(eventTitle);
//laden
    }
}

    private void initializeViewModels(Integer eventId){
        EventDetailViewModelFactory factory=new EventDetailViewModelFactory(eventId,requireActivity().getApplication());
        eventDetailViewModel=new ViewModelProvider(this,factory).get(EventDetailViewModel.class);


        //eventViewModel=new ViewModelProvider(requireActivity()).get(EventViewModel.class);
        //taskViewModel=new ViewModelProvider(requireActivity()).get(TaskViewModel.class);

    }


    private void initalizeCardViews(View cardLayoutDueDate, View cardLayoutTasksLeft){
        if(cardLayoutDueDate != null && cardLayoutTasksLeft != null){
            setUpCardView(cardLayoutDueDate,"Datum","14.10.2003",R.drawable.calendar_month_24px);
            setUpCardView(cardLayoutTasksLeft,"Aufgaben","23 tasks left",R.drawable.assignment);
        }
    }
    public EventDetailFragment(Event event){

    }

    public void loadEventData(){

    }


private void observeViewModels(){

        //Eventdaten des eventDetailfragment beobachten und updaten

        eventDetailViewModel.getEvent().observe(getViewLifecycleOwner(), event -> {
            if(event != null){
            Log.d("eventdetailfragment", "Event geladen: " + event.getTitle());
            eventTitle.setText(event.getTitle());
            eventDescription.setText(event.getDescription());}

            //jetzt die cards laden
        });
        //Aufgabenlisten observer
         eventDetailViewModel.getEventTasks().observe(getViewLifecycleOwner(), tasks -> {
            Log.d("eventdetailfragment", "Tasks geladen: " + tasks.size());
            taskAdapter.setTasks(tasks);
        });
        }

private void setUpTaskList(){
        taskList.setLayoutManager(new LinearLayoutManager(requireContext()));
        taskAdapter=new TaskAdapter(new ArrayList<>());
        taskList.setAdapter(taskAdapter);

}
    private void setUpCardView(View cardLayout,String title, String subtitle, int iconResource ){
        CardView cardView = cardLayout.findViewById(R.id.card_View);
        TextView cardTitle = cardLayout.findViewById(R.id.card_title);
        TextView cardSubtitle = cardLayout.findViewById(R.id.card_subtitle);
        ImageView cardIcon = cardLayout.findViewById(R.id.card_icon);

        if(title != null&& subtitle != null&& cardIcon != null){
            cardTitle.setText(title);
            cardSubtitle.setText(subtitle);
            cardIcon.setImageResource(iconResource);
        }
    }



}

