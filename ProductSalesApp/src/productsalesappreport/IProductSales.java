/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package productsalesappreport;

/**
 *
 * @author KatlegoMabe
 */
public interface IProductSales {
    
    // Method to calculate total sales from a 2D array
    int TotalSales(int[][] productSales);

    // Method to calculate the average sales from a 2D array
    double AverageSales(int[][] productSales);

    // Method to find the maximum sales value from the 2D array
    int MaxSales(int[][] productSales);

    // Method to find the minimum sales value from the 2D array
    int MinSales(int[][] productSales);
}
