package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Calendar;
import java.util.Date;


// Referenced from: https://github.students.cs.ubc.ca/CPSC210/AlarmSystem.git
public class TestEvent {
    private Event e;
    private Date d;

    @BeforeEach
    public void setUp() {
        e = new Event("Book added to cart");
        d = Calendar.getInstance().getTime();
    }

    @Test
    public void testEvent() {
        assertEquals("Book added to cart", e.getDescription());
        assertEquals(d.toString(), e.getDate().toString());
    }

    @Test
    public void testToString() {
        assertEquals(d.toString() + "\n" + "Book added to cart", e.toString());
    }
}
