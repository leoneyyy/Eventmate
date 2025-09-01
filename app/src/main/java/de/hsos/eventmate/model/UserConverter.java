package de.hsos.eventmate.model;

import androidx.room.TypeConverter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UserConverter {

    private static final Gson gson = new Gson();

    @TypeConverter
    public static String fromUserList(List<User> users) {
        if (users == null) return null;
        return gson.toJson(users);
    }

    @TypeConverter
    public static List<User> toUserList(String data) {
        if (data == null || data.isEmpty()) return new ArrayList<>();
        Type listType = new TypeToken<List<User>>() {
        }.getType();
        return gson.fromJson(data, listType);
    }
}
