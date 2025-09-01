/**
 * eventClickListener Interface um auf Klicks auf Events zu reagieren.
 * Verantwortliche Person: Lisa Addai
 */
package de.hsos.eventmate.view.event;

import de.hsos.eventmate.model.Event;

public interface EventClickListener {

    void onDetailsButtonClick(Event event);
}
