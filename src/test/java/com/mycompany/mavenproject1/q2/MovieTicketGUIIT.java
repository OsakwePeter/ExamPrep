/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.mavenproject1.q2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author meett
 */
public class MovieTicketGUIIT {
    
     @Test
    public void CalculateTotalTicketPrice_CalculatedSuccessfully() {
        MovieTickets mt = new MovieTickets();
        double result = mt.CalculateTotalTicketPrice(3, 100);
        assertEquals(342.0, result, 0.1);  // 300 + 42 VAT
    }

    @Test
    public void ValidationTests_ReturnsFalseWhenInvalid() {
        MovieTickets mt = new MovieTickets();
        MovieTicketData invalid = new MovieTicketData("", 0, 0);
        assertFalse(mt.ValidateData(invalid));
    }

    @Test
    public void ValidationTests_ReturnsTrueWhenValid() {
        MovieTickets mt = new MovieTickets();
        MovieTicketData valid = new MovieTicketData("Napoleon", 3, 100);
        assertTrue(mt.ValidateData(valid));
    }
    
}
