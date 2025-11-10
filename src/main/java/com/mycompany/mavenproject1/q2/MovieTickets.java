/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.q2;

/**
 *
 * @author meett
 */
public class MovieTickets implements IMovieTickets{
     private static final double VAT_RATE = 0.14;

    @Override
    public double CalculateTotalTicketPrice(int numberOfTickets, double ticketPrice) {
        if (numberOfTickets <= 0 || ticketPrice <= 0) {
            throw new IllegalArgumentException("Number of tickets and price must be > 0");
        }
        double subtotal = numberOfTickets * ticketPrice;
        double vat = subtotal * VAT_RATE;
        return subtotal + vat;
    }

    @Override
    public boolean ValidateData(MovieTicketData movieTicketData) {
        if (movieTicketData == null) return false;
        if (movieTicketData.getMovieName() == null || movieTicketData.getMovieName().trim().isEmpty()) {
            return false;
        }
        if (movieTicketData.getNumberOfTickets() <= 0) return false;
        if (movieTicketData.getTicketPrice() <= 0) return false;
        return true;
    }

    public double getVatRate() {
        return VAT_RATE;
    }
}

