/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.q1;

/**
 *
 * @author meett
 */
public class MovieReport {
     public static void main(String[] args) {
        String[] movies = {"Napoleon", "Oppenheimer"};

        // Two-dimensional array: [row = movie][col = month]
        int[][] sales = {
            {3000, 1500, 1700},
            {3500, 1200, 1600}
        };

        MovieTickets obj = new MovieTickets();
        int[] totalSales = new int[movies.length];

        System.out.println("MOVIE TICKET SALES REPORT 2024");
        System.out.println("-----------------------------------------");
        System.out.println("\t\tJan\tFeb\tMar");

        // Loop through each movie
        for (int i = 0; i < movies.length; i++) {
            totalSales[i] = obj.TotalMovieSales(sales[i]);
            System.out.println(movies[i] + "\t" + sales[i][0] + "\t" + sales[i][1] + "\t" + sales[i][2]);
        }


        // Calculate and print total sales per movie (sentence style)
        for (int i = 0; i < movies.length; i++) {
            totalSales[i] = obj.TotalMovieSales(sales[i]);
            System.out.println("Total movie ticket sales for " + movies[i] + " " + totalSales[i]);
        }

 
        // Display top performing movie
        String topMovie = obj.TopMovie(movies, totalSales);
        System.out.println("\nTop Performing Movie: " + topMovie);
    }
}