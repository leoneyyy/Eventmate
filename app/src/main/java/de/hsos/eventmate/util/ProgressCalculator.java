package de.hsos.eventmate.util;


import java.util.List;

import de.hsos.eventmate.model.Task;

public final class ProgressCalculator {

    /**
     * Berechnet den prozentualen Fortschritt basierend auf einer Liste von Tasks.
     * Der Fortschritt wird berechnet als (Anzahl abgeschlossener Tasks / Gesamtanzahl der Tasks) * 100.
     *
     * @param tasks Die Liste der zu bewertenden Tasks.
     * @return Der Fortschritt in Prozent (0-100).
     */
    public static int calculate(List<Task> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return 0; // Kein Fortschritt, wenn keine Tasks vorhanden sind.
        }

        long totalTasks = tasks.size();
        long completedTasks = 0;

        for (Task task : tasks) {
            if (task.isCompleted()) {
                completedTasks++;
            }
        }

        // Vermeidet Division durch Null
        if (totalTasks == 0) {
            return 0;
        }

        // Berechnung als Ganzzahl, um einen Prozentwert zu erhalten.
        return (int) ((completedTasks / (double) totalTasks) * 100);
    }


}