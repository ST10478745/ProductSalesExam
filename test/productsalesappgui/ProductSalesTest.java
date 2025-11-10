/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package productsalesappgui;

import org.junit.Test;
import static org.junit.Assert.*;
import productsalesappgui.ProductSales;

/**
 *
 * @author KatlegoMabe
 */
public class ProductSalesTest {
    
    public ProductSalesTest() {
    }
ProductSales ps = new ProductSales();

    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        int expected = 2; // 700, 600 are over 500
        int actual = ps.GetSalesOverLimit();
        assertEquals(expected, actual);
    }

    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        int expected = 4; // 300,150,250,200 are under 500
        int actual = ps.GetSalesUnderLimit();
        assertEquals(expected, actual);
    }
    
    
}
