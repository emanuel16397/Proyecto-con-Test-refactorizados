package com.lab12;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import com.lab12.models.Course;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CourseTest {

    private Course course;

    @BeforeAll
    void beforeAll() {
        System.out.println(">>> Comienzan los tests de Course");
    }

    @AfterAll
    void afterAll() {
        System.out.println(">>> Finalizan los tests de Course");
    }

    @BeforeEach
    void setUp() {
        course = new Course("Java Básico", 10, "Profesor A");
        System.out.println("-- Preparando test...");
    }

    @AfterEach
    void tearDown() {
        course = null;
        System.out.println("-- Limpiando instancia...");
    }

    // ------------------------- TEST NO PARAMETRIZADO -------------------------

    @Test
    @DisplayName("El título del curso debe coincidir con el inicial")
    void testTitle() {
        assertEquals("Java Básico", course.getTitle());
    }
 // ---------------------------- VALUE SOURCE -------------------------------

    @ParameterizedTest
    @ValueSource(ints = {5, 10, 20})
    @DisplayName("La duración debe actualizarse correctamente")
    void testSetDuration(int duration) {
        course.setDuration(duration);
        assertEquals(duration, course.getDuration());
    }

    // ----------------------------- CSV SOURCE --------------------------------

    @ParameterizedTest
    @CsvSource({
            "Python, 12",
            "Testing, 8",
            "DevOps, 20"
    })
    @DisplayName("Título y duración deben actualizarse juntos")
    void testTitleAndDuration(String title, int duration) {
        course.setTitle(title);
        course.setDuration(duration);

        assertEquals(title, course.getTitle());
        assertEquals(duration, course.getDuration());
    }
}
    