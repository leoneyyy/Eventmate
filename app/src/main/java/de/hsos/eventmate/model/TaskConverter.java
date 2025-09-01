package de.hsos.eventmate.model;


import androidx.room.TypeConverter;

import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

// Speicherung von Listen ermöglichen, Room kann nur Enitity Objekte direkt als seperate Zellen in eienr Tabelle speichern

//Lisa
public class TaskConverter {
    private static final Gson gson = new Gson();

    @TypeConverter
    public String fromTaskList(List<Task> taskList) {
        if (taskList == null) {
            return null;
        }

        Type listType = new TypeToken<List<Task>>() {
        }.getType();
        return gson.toJson(taskList, listType);

    }

    @TypeConverter
    public List<Task> toTaskList(String taskListString) {
        if (taskListString == null) {
            return Collections.emptyList();
        }
        Type listType = new TypeToken<List<Task>>() {
        }.getType();
        return gson.fromJson(taskListString, listType);
    }

}
