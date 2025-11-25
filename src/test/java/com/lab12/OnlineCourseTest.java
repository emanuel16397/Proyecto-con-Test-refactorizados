package com.lab12;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.lab12.models.OnlineCourse;
public class OnlineCourseTest {

    @Test
    void testPlatformAssignedCorrectly() {
        OnlineCourse oc = new OnlineCourse("Testing", 20, "Zoom");

        assertEquals("Zoom", oc.getPlatform());
    }

    @Test
    void testShowInformationIncludesPlatform() {
        OnlineCourse oc = new OnlineCourse("Testing", 20, "Juan Gómez", "Google Meet");

        String info = oc.showInformation();

        assertTrue(info.contains("Google Meet"));
        assertTrue(info.contains("Testing"));
        assertTrue(info.contains("Juan Gómez"));
    }
}

