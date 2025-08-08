package de.hsos.eventmate.view;

import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import de.hsos.eventmate.viewmodel.ChatViewModel;
import de.hsos.eventmate.viewmodel.EventViewModel;
import de.hsos.eventmate.viewmodel.TaskViewModel;

public class EventDetailFragment extends Fragment {
   private EventViewModel eventViewModel;
   private TaskViewModel taskViewModel;

   private ChatViewModel chatViewModel;

   private TextView eventTitle;
   private TextView eventDescription; //Date, time, tasks, location etc
   private TextView taskTitle;
   private TextView taskDescription;

   private Button distributeTasks;

   private RecyclerView participantList;
    private RecyclerView taskList;

    private RecyclerView chatMessages;

  /* public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

   }*/

   public void loadEventData(){

   }

    public void loadTaskdata(){

    }






}
