package com.lab12;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.lab12.models.OnSiteCourse;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class OnSiteCourseTest {

    private OnSiteCourse onSiteCourse;

    @BeforeAll
    void beforeAll() {
        System.out.println(">>> Comienzan los tests de OnSiteCourse");
    }

    @AfterAll
    void afterAll() {
        System.out.println(">>> Finalizan los tests de OnSiteCourse");
    }

    @BeforeEach
    void setUp() {
        onSiteCourse = new OnSiteCourse("Testing Presencial", 12, "Profesor C", "Sala 2", 30);
        System.out.println("-- Preparando test...");
    }

    @AfterEach
    void tearDown() {
        onSiteCourse = null;
        System.out.println("-- Limpiando instancia...");
    }

    // ------------------------- TEST NO PARAMETRIZADO -------------------------

    @Test
    @DisplayName("Validar sala inicial del curso presencial")
    void testInitialRoom() {
        assertEquals("Sala 2", onSiteCourse.getRoom());
    }

    // ------------------------- TEST PARAMETRIZADO -----------------------------

    @ParameterizedTest
    @CsvSource({
            "10",
            "25",
            "40",
            "-5"     // valor inválido → debería quedar en 0
    })
    @DisplayName("Validación de cupo máximo")
    void testSetMaxQuota(int quota) {
        onSiteCourse.setMaxQuota(quota);

        if (quota < 0) {
            assertEquals(0, onSiteCourse.getMaxQuota());
        } else {
            assertEquals(quota, onSiteCourse.getMaxQuota());
        }
    }
}