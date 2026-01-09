package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeTest {
    @Test
    public void testSetSalaireNegatif() {
        Employe e = new Employe();
        assertThrows(IllegalArgumentException.class, () -> e.setSalaire(-10f));
    }
}
