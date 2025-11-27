package com.lab12;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.lab12.models.OnlineCourse;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class OnlineCourseTest {

    private OnlineCourse onlineCourse;

    @BeforeAll
    void beforeAll() {
        System.out.println(">>> Comienzan los tests de OnlineCourse");
    }

    @AfterAll
    void afterAll() {
        System.out.println(">>> Finalizan los tests de OnlineCourse");
    }

    @BeforeEach
    void setUp() {
        onlineCourse = new OnlineCourse("Testing Online", 8, "Profesor B", "Udemy");
        System.out.println("-- Preparando test...");
    }

    @AfterEach
    void tearDown() {
        onlineCourse = null;
        System.out.println("-- Limpiando instancia...");
    }

    // ------------------------- TEST NO PARAMETRIZADO -------------------------

    @Test
    @DisplayName("Validar plataforma inicial")
    void testInitialPlatform() {
        assertEquals("Udemy", onlineCourse.getPlatform());
    }

    // ------------------------- TEST PARAMETRIZADO -----------------------------

    @ParameterizedTest
    @ValueSource(strings = {"Udemy", "Platzi", "Coursera", "YouTube"})
    @DisplayName("Validar cambio de plataforma")
    void testSetPlatform(String platform) {
        onlineCourse.setPlatform(platform);
        assertEquals(platform, onlineCourse.getPlatform());
    }
}