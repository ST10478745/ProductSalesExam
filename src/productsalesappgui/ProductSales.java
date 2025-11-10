/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productsalesappgui;

/**
 *
 * @author KatlegoMabe
 */
public class ProductSales implements IProductSales {
    
    // 2D array for product sales (Year 1 & Year 2, 3 products)
    private int[][] productSales = {
        {300, 150, 700},
        {250, 200, 600}
    };

    // Sales limit (threshold)
    private final int SALES_LIMIT = 500;

    // ====== Implement Interface Methods ======

    @Override
    public int[][] GetProductSales() {
        return productSales;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }

    @Override
    public double GetAverageSales() {
        int total = GetTotalSales();
        int count = productSales.length * productSales[0].length;
        return (double) total / count;
    }

    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > SALES_LIMIT) count++;
            }
        }
        return count;
    }

    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < SALES_LIMIT) count++;
            }
        }
        return count;
    }

    @Override
    public int GetProductsProcessed() {
        return productSales.length; // number of years processed
    }
}
