package model;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;

// Referenced from: https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
public class EventLog implements Iterable<Event> {
    private static EventLog theLog;
    private Collection<Event> events;

    // Constructor (Singleton Design Pattern)
    private EventLog() {
        events = new ArrayList<Event>();
    }

    // EFFECTS: gets instance of EventLog, creates it if it does not exist
    public static EventLog getInstance() {
        if (theLog == null) {
            theLog = new EventLog();
        }

        return theLog;
    }

    // MODIFIES: this
    // EFFECTS: Adds an event to the event log
    public void logEvent(Event e) {
        events.add(e);
    }

    // EFFECTS: clears the event log and logs the event
    public void clear() {
        events.clear();
        logEvent(new Event("Event log cleared."));
    }

    @Override
    public Iterator<Event> iterator() {
        return events.iterator();
    }

}
