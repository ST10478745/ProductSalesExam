/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsalesappgui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;


public class ProductSalesAppGUI  extends JFrame implements ActionListener{

    
    // GUI Components
    private JTextArea txtDisplay;
    private JLabel lblYearsProcessed;
    private JButton btnLoad, btnSave;
    private JMenuItem mnuExit, mnuLoad, mnuSave, mnuClear;

    // Create ProductSales object
    private ProductSales ps = new ProductSales();

    // Constructor
    public ProductSalesAppGUI() {
        setTitle("? Product Sales Data Processor");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== Menu Bar =====
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu toolsMenu = new JMenu("Tools");

        mnuExit = new JMenuItem("Exit");
        mnuLoad = new JMenuItem("Load Product Data");
        mnuSave = new JMenuItem("Save Product Data");
        mnuClear = new JMenuItem("Clear");

        fileMenu.add(mnuExit);
        toolsMenu.add(mnuLoad);
        toolsMenu.add(mnuSave);
        toolsMenu.add(mnuClear);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // ===== Text Area =====
        txtDisplay = new JTextArea();
        txtDisplay.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtDisplay);
        add(scrollPane, BorderLayout.CENTER);

        // ===== Bottom Panel =====
        JPanel panelBottom = new JPanel();
        panelBottom.setLayout(new FlowLayout());

        btnLoad = new JButton("Load Product Data");
        btnSave = new JButton("Save Product Data");
        lblYearsProcessed = new JLabel("Years Processed: ");

        panelBottom.add(btnLoad);
        panelBottom.add(btnSave);
        panelBottom.add(lblYearsProcessed);

        add(panelBottom, BorderLayout.SOUTH);

        // ===== Add Listeners =====
        btnLoad.addActionListener(this);
        btnSave.addActionListener(this);
        mnuExit.addActionListener(this);
        mnuLoad.addActionListener(this);
        mnuSave.addActionListener(this);
        mnuClear.addActionListener(this);

        setVisible(true);
    }

    // ===== Handle Button and Menu Actions =====
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnLoad || src == mnuLoad) {
            loadProductData();
        } else if (src == btnSave || src == mnuSave) {
            saveProductData();
        } else if (src == mnuClear) {
            clearData();
        } else if (src == mnuExit) {
            System.exit(0);
        }
    }

    // ===== Load Product Data =====
    private void loadProductData() {
        int[][] data = ps.GetProductSales();
        StringBuilder sb = new StringBuilder();
        sb.append("PRODUCT SALES DATA REPORT \n\n");

        // Display table of data
        sb.append(String.format("%-15s %-15s %-15s %-15s\n", " ", "Microphone", "Speakers", "Mixing Desk"));
        for (int i = 0; i < data.length; i++) {
            sb.append(String.format("Year %d\t\t%-15d%-15d%-15d\n", (i + 1), data[i][0], data[i][1], data[i][2]));
        }

        // Add calculations
        sb.append("\nTotal Sales: " + ps.GetTotalSales());
        sb.append("\nAverage Sales: " + String.format("%.2f", ps.GetAverageSales()));
        sb.append("\nSales Over Limit (500): " + ps.GetSalesOverLimit());
        sb.append("\nSales Under Limit (500): " + ps.GetSalesUnderLimit());

        // Display in text area
        txtDisplay.setText(sb.toString());
        lblYearsProcessed.setText("Years Processed: " + ps.GetProductsProcessed());
    }

    // ===== Save Product Data =====
    private void saveProductData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
            writer.write(txtDisplay.getText());
            JOptionPane.showMessageDialog(this, "Data saved successfully to data.txt!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage());
        }
    }

    // ===== Clear Data =====
    private void clearData() {
        txtDisplay.setText("");
        lblYearsProcessed.setText("Years Processed: ");
    }

    // ===== MAIN METHOD =====
    public static void main(String[] args) {
        new ProductSalesAppGUI();
   
    }
    
}
