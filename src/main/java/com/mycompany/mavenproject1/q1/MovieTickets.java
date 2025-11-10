/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.q1;

/**
 * Core business logic – used by both Q1 and Q2.
 */
public class MovieTickets implements IMovieTickets {

    @Override
    public int TotalMovieSales(int[] movieTicketSales) {
        if (movieTicketSales == null) return 0;
        int total = 0;
        for (int val : movieTicketSales) {
            total += val;
        }
        return total;
    }

    @Override
    public String TopMovie(String[] movies, int[] totalSales) {
        if (movies == null || totalSales == null || movies.length != totalSales.length) {
            throw new IllegalArgumentException("Movies and sales must be non-null and same length.");
        }
        int topIndex = 0;
        for (int i = 1; i < totalSales.length; i++) {
            if (totalSales[i] > totalSales[topIndex]) {
                topIndex = i;
            }
        }
        return movies[topIndex];
    }
}
