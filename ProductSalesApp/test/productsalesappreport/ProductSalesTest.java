/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package productsalesappreport;

import org.junit.Test;
import static org.junit.Assert.*;
import productsalesappreport.ProductSales;
/**
 *
 * @author KatlegoMabe
 */
public class ProductSalesTest {
    
    public ProductSalesTest() {
    }

    // CHATGPT was consulted for this piece of code to help with unit testing
    // Sample sales data for testing (same as main program)
    int[][] productSales = {
        {300, 150, 700},
        {250, 200, 600}
    };

    // Create an object of ProductSales to test its methods
    ProductSales ps = new ProductSales();
    
    // ========== TEST 1: Test for Total Sales ==========
    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        // Manually calculate expected result
        int expected = 300 + 150 + 700 + 250 + 200 + 600;
        // Call actual method from ProductSales
        int actual = ps.TotalSales(productSales);
        // Check if they are equal
        assertEquals(expected, actual);
    }

    // ========== TEST 2: Test for Average Sales ==========
    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        double expected = (300 + 150 + 700 + 250 + 200 + 600) / 6.0;
        double actual = ps.AverageSales(productSales);

        // Third parameter = tolerance (difference allowed for doubles)
        assertEquals(expected, actual, 0.001);
    }
    
}
