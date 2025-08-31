package de.hsos.eventmate.view.task;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Task;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> tasks;
    private OnTaskUpdateListener listener;
    private TaskClickListener taskClickListener;
    private String eventTitle;

    public TaskAdapter(List<Task> tasks, String eventTitle) {
        if(tasks != null){
        this.tasks = tasks;}
        else {
            this.tasks = new ArrayList<>();

        }
        this.eventTitle = eventTitle;
    }
    public void setOnTaskUpdateListener(OnTaskUpdateListener listener) {
        this.listener = listener;
    }


    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
        notifyDataSetChanged();
    }
    @Override
    public TaskViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.task_item, parent, false);
        return new TaskViewHolder(view);

    }
    public void onBindViewHolder(TaskViewHolder holder, int position) {

        if(tasks!=null&&position<tasks.size()) {
            Task task = tasks.get(position);
            if(eventTitle!=null && !eventTitle.isEmpty()){
            holder.titleTextView.setText(eventTitle);


            holder.descriptionTextView.setText(task.getDescription());
            holder.checkBox.setChecked(task.isCompleted());
//            holder.day.setText(task.getDay());
          holder.time.setText(task.getDateTime());
//       holder.assignedTo.setText("Zugewiesen an: " + task.getAssignedTo());
//            holder.colorCode.setBackgroundColor(task.getColorCode());

                holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                 //   int position = getBindingAdapterPosition();
                    //Task currentTask = tasks.get(position);
                    task.setCompleted(isChecked);
                    if(listener!=null) {
                        listener.onTaskCompletedChanged(task);
                    }

                });
                holder.more.setOnClickListener(v -> {
                    PopupMenu popup = new PopupMenu(holder.itemView.getContext(), holder.more);
                    popup.inflate(R.menu.event_options_menu);

                    popup.setOnMenuItemClickListener(item -> {
                       /* switch (item.getItemId()) {
                            case R.id.action_edit_event:
                                if (taskClickListener != null) {
                                   // taskClickListener.onEditTask(task); // eigene Methode im Listener
                                }
                                return true;
                            case R.id.action_delete_event:
                                if (taskClickListener != null) {
                                    //taskClickListener.onDeleteTask(task);
                                }
                                return true;
                            default:
                                return false;
                        }*/
                return false;
                    });

                    popup.show();
                });

            }else {
                holder.titleTextView.setText("Kein Event Titel");


            }

        }


    }
    //innere class

    class TaskViewHolder extends RecyclerView.ViewHolder {

       public CheckBox checkBox;
       ImageView more;
       TextView titleTextView;

       TextView descriptionTextView;

//       TextView day;
//
     TextView time;
//
//       View colorCode;
//
//       TextView assignedTo;




        public TaskViewHolder(View itemView) {
            super(itemView);
            intializeTask();


        }


        private void intializeTask(){
            checkBox = itemView.findViewById(R.id.checkBox);
            more = itemView.findViewById(R.id.more);

            titleTextView = itemView.findViewById(R.id.assignedEventName);
            descriptionTextView = itemView.findViewById(R.id.task_description);

//            day = itemView.findViewById(R.id.day);
           time = itemView.findViewById(R.id.time);
//            colorCode = itemView.findViewById(R.id.colorCode);
        //  assignedTo = itemView.findViewById(R.id.assignedTo);

        }
    }
    @Override
    public int getItemCount() {
        if(tasks!=null){
            return tasks.size();
        }
       return 0;
    }


    public void setTasks(List<Task> tasks) {
        if (tasks != null) {
            this.tasks = tasks;
        } else {
            this.tasks = new ArrayList<>();
        }
        notifyDataSetChanged();
    }

}
