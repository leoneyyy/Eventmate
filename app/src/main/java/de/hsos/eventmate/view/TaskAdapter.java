package de.hsos.eventmate.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import de.hsos.eventmate.R;
import de.hsos.eventmate.model.Task;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> tasks;
    private String eventTitle;

    public TaskAdapter(List<Task> tasks, String eventTitle) {
        if(tasks != null){
        this.tasks = tasks;}
        else {
            this.tasks = new ArrayList<>();

        }
        this.eventTitle = eventTitle;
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
            holder.eventName.setText(eventTitle);
            holder.taskDescription.setText(task.getDescription());
            holder.checkBox.setChecked(task.isCompleted());

            }else {
                holder.eventName.setText("Kein Event Titel");


            }

        }

    }
    //innere class

    class TaskViewHolder extends RecyclerView.ViewHolder {

       public CheckBox checkBox;
       TextView eventName;

       TextView taskDescription;

       TextView day;

       TextView time;

       View colorCode;

       TextView assignedTo;




        public TaskViewHolder(View itemView) {
            super(itemView);

            intializeTask();
        }


        private void intializeTask(){
            checkBox = itemView.findViewById(R.id.checkBox);
            eventName = itemView.findViewById(R.id.assignedEventName);
            taskDescription = itemView.findViewById(R.id.task_description);
            day = itemView.findViewById(R.id.day);
            time = itemView.findViewById(R.id.time);
            colorCode = itemView.findViewById(R.id.colorCode);
            assignedTo = itemView.findViewById(R.id.assignedTo);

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
        this.tasks = tasks;
        notifyDataSetChanged();
    }

}
