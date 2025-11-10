/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsalesappreport;


public class ProductSalesAppreport {

    
    public static void main(String[] args) {
        
        // 2D array to store product sales for each quarter for 2 years
        // Each row = one year, each column = a quarter
        int[][] productSales = {
            {300, 150, 700}, // Sales for Year 1: Quarter 1, 2, and 3
            {250, 200, 600}  // Sales for Year 2: Quarter 1, 2, and 3
        };

        // Create an object of ProductSales class to access calculation methods
        ProductSales ps = new ProductSales();

        // Display a header for the sales report
        System.out.println("=== PRODUCT SALES REPORT - ===");

        //(CHATGPT was consulated on this method)
        // Call and store the results from each method
        int total = ps.TotalSales(productSales);       // Calculates total sales
        
        double average = ps.AverageSales(productSales); // Calculates average sales
       
        int max = ps.MaxSales(productSales);           // Finds maximum sales value
        
        int min = ps.MinSales(productSales);           // Finds minimum sales value

        // Display all the results on screen
        System.out.println("Total Sales: " + total);
        System.out.println("Average Sales: " + average);
        System.out.println("Maximum Sales: " + max);
        System.out.println("Minimum Sales: " + min);
    }
    
}
