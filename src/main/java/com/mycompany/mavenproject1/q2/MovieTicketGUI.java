/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.q2;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author meett
 */
public class MovieTicketGUI extends JFrame {
    private JComboBox<String> cboMovie;
    private JTextField txtTickets;
    private JTextField txtPrice;
    private JTextArea txtReport;
    private MovieTickets obj;

    public MovieTicketGUI() {
        setTitle("MOVIE TICKETS");
        setSize(450, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        obj = new MovieTickets();
        buildGUI();
    }

    private void buildGUI() {
        // === MENU BAR ===
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> dispose());
        fileMenu.add(exitItem);

        JMenu editMenu = new JMenu("Edit");
        JMenuItem processItem = new JMenuItem("Process");
        JMenuItem clearItem = new JMenuItem("Clear");

        processItem.addActionListener(e -> processReport());
        clearItem.addActionListener(e -> clearForm());

        editMenu.add(processItem);
        editMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        setJMenuBar(menuBar);

        // === COMPONENTS ===
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Movie label and combo
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("MOVIE:"), gbc);
        cboMovie = new JComboBox<>(new String[]{"Napoleon", "Oppenheimer", "Damsel"});
        gbc.gridx = 1;
        panel.add(cboMovie, gbc);

        // Number of tickets
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("NUMBER OF TICKETS:"), gbc);
        txtTickets = new JTextField(10);
        gbc.gridx = 1;
        panel.add(txtTickets, gbc);

        // Ticket price
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("TICKET PRICE:"), gbc);
        txtPrice = new JTextField(10);
        gbc.gridx = 1;
        panel.add(txtPrice, gbc);

        // Ticket report label
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("TICKET REPORT:"), gbc);

        // Text area
        txtReport = new JTextArea(8, 30);
        txtReport.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtReport);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(scroll, gbc);

        add(panel);
    }

    private void clearForm() {
        cboMovie.setSelectedIndex(0);
        txtTickets.setText("");
        txtPrice.setText("");
        txtReport.setText("");
    }

    private void processReport() {
        String movieName = cboMovie.getSelectedItem().toString();
        int numTickets;
        double ticketPrice;

        try {
            numTickets = Integer.parseInt(txtTickets.getText());
            ticketPrice = Double.parseDouble(txtPrice.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        MovieTicketData data = new MovieTicketData(movieName, numTickets, ticketPrice);

        if (!obj.ValidateData(data)) {
            JOptionPane.showMessageDialog(this, "Invalid data entered.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double total = obj.CalculateTotalTicketPrice(numTickets, ticketPrice);

        String report = "MOVIE NAME: " + movieName + "\n"
                      + "MOVIE TICKET PRICE: R " + ticketPrice + "\n"
                      + "NUMBER OF TICKETS: " + numTickets + "\n"
                      + "TOTAL TICKET PRICE: R " + total + "\n";

        txtReport.setText(report);
        saveReport(report);
    }

    private void saveReport(String report) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("report.txt"))) {
            bw.write(report);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving report.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new MovieTicketGUI().setVisible(true);
    }
}
