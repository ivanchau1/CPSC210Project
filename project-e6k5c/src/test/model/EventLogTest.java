package model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the EventLog class
 */
public class EventLogTest {
	private Event e1;
	private Event e2;
	
	
	@BeforeEach
	public void loadEvents() {
		e1 = new Event("Book added to cart");
		e2 = new Event("Book removed from cart");
		EventLog el = EventLog.getInstance();
		el.logEvent(e1);
		el.logEvent(e2);
	}
	
	@Test
	public void testLogEvent() {	
		List<Event> events = new ArrayList<Event>();
		
		EventLog el = EventLog.getInstance();
		for (Event next : el) {
			events.add(next);
		}
		
		assertTrue(events.contains(e1));
		assertTrue(events.contains(e2));
	}

	@Test
	public void testClear() {
		EventLog el = EventLog.getInstance();
		el.clear();
		Iterator<Event> itr = el.iterator();
		assertTrue(itr.hasNext());   // After log is cleared, the clear log event is added
		assertEquals("Event log cleared.", itr.next().getDescription());
		assertFalse(itr.hasNext());
	}
}
