/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.mavenproject1.q1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author meett
 */
public class MovieTicketsIT {
    
     @Test
    public void CalculateTotalSales_ReturnsExpectedTotalSales() {
        MovieTickets mt = new MovieTickets();
        int[] arr = {3000, 1500, 1700};
        int result = mt.TotalMovieSales(arr);
        assertEquals(6200, result);
    }

    @Test
    public void TopMovieSales_ReturnsTopMovie() {
        MovieTickets mt = new MovieTickets();
        String[] movies = {"Napoleon", "Oppenheimer"};
        int[] totals = {6200, 6300};
        String top = mt.TopMovie(movies, totals);
        assertEquals("Oppenheimer", top);
    }
    
}
