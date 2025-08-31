//Leon

package de.hsos.eventmate.model;


import androidx.room.TypeConverter;
import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

    public class Converters {


        /**
         * Konvertiert eine Liste von Integern in einen durch Kommas getrennten String.
         *
         * @param list
         * @return
         */
        @TypeConverter
        public static String fromIntegerList(List<Integer> list) {
            if (list == null || list.isEmpty()) return "";
            StringBuilder sb = new StringBuilder();
            for (Integer i : list) {
                if (sb.length() > 0) sb.append(",");
                sb.append(i);
            }
            return sb.toString();
        }


        /**
         * Konvertiert einen durch Kommas getrennten String zurück in eine Liste von Integern.
         *
         * @param data
         * @return Liste von Integern
         */
        @TypeConverter
        public static List<Integer> toIntegerList(String data) {
            List<Integer> list = new ArrayList<>();
            if (data == null || data.isEmpty()) return list;
            String[] parts = data.split(",");
            for (String part : parts) {
                try {
                    list.add(Integer.parseInt(part));
                } catch (NumberFormatException ignored) {
                }
            }
            return list;
        }

        /**
         * Konvertiert ein Date-Objekt in einen Long-Timestamp.
         * @param date
         * @return Long-Timestamp
         */
        @TypeConverter
        public static Long fromDate(Date date) {
            return date == null ? null : date.getTime();
        }

        /**
         * Konvertiert einen Long-Timestamp zurück in ein Date-Objekt.
         *
         * @param timestamp
         * @return Date-Objekt
         */

        @TypeConverter
        public static Date toDate(Long timestamp) {
            return timestamp == null ? null : new Date(timestamp);
        }

        /**
         * konvertiert eine Liste von Strings in einen durch Kommas getrennten String.
         * @param list
         * @return
         */
        @TypeConverter
        public static String fromStringList(List<String> list) {
            if (list == null || list.isEmpty()) return "";
            StringBuilder sb = new StringBuilder();
            for (String s : list) {
                if (sb.length() > 0) sb.append(",");
                sb.append(s.replace(",", "\\,")); // Komma-Escaping
            }
            return sb.toString();
        }

        /**
         * Konvertiert einen durch Kommas getrennten String zurück in eine Liste von Strings.
         * @param data
         * @return
         */
        @TypeConverter
        public static List<String> toStringList(String data) {
            List<String> list = new ArrayList<>();
            if (data == null || data.isEmpty()) return list;
            // Komma-Escaping wieder entfernen
            String[] parts = data.split("(?<!\\\\),");
            for (String part : parts) {
                list.add(part.replace("\\,", ","));
            }
            return list;
        }
    }

