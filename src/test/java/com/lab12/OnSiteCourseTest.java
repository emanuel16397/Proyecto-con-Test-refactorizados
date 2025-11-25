package com.lab12;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.lab12.models.OnSiteCourse;
public class OnSiteCourseTest {

    @Test
    void testClassroomAndMaxCapacityAssigned() {
        OnSiteCourse osc = new OnSiteCourse("Redes", 50, "Salón 3", 30);

        assertEquals("Salón 3", osc.getRoom());
        assertEquals(30, osc.getMaxQuota());
    }

    @Test
    void testShowInformationFormatted() {
        OnSiteCourse osc = new OnSiteCourse("Redes", 50, "Ana Soto", "Salón 3", 30);

        String info = osc.showInformation();

        assertTrue(info.contains("Salón 3"));
        assertTrue(info.contains("30"));
        assertTrue(info.contains("Redes"));
        assertTrue(info.contains("Ana Soto"));
    }
}
