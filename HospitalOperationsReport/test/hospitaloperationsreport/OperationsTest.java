/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package hospitaloperationsreport;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author RC_Supps
 */
public class OperationsTest {
    private final int[][] TEST_DATA = {
        {320, 175, 380},
        {210, 125, 360}
    };
    // Ensure you create an instance of the Operations class
    private final Operations operations = new Operations(); 

    @Test
    void TotalOperations_ReturnsValue() {
        int expected = 1570;
        int actual = operations.TotalOperations(TEST_DATA);
        assertEquals(expected, actual, "TotalOperations should return 1570");
    }

    @Test
    void AverageOperations_ReturnsValue() {
        double expected = 261.6666666666667;
        double actual = operations.AverageOperations(TEST_DATA);
        assertEquals(expected, actual, 0.01, "AverageOperations should return approximately 261.67");
    }
    
    public OperationsTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void t    /**
     * Test of TotalOperations method, of class Operations.
     */
    @Test
    public void testTotalOperations() {
        System.out.println("TotalOperations");
        int[][] operations = null;
        Operations instance = new Operations();
        int expResult = 0;
        int result = instance.TotalOperations(operations);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of AverageOperations method, of class Operations.
     */
    @Test
    public void testAverageOperations() {
        System.out.println("AverageOperations");
        int[][] operations = null;
        Operations instance = new Operations();
        double expResult = 0.0;
        double result = instance.AverageOperations(operations);
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of MaxOperations method, of class Operations.
     */
    @Test
    public void testMaxOperations() {
        System.out.println("MaxOperations");
        int[][] operations = null;
        Operations instance = new Operations();
        int expResult = 0;
        int result = instance.MaxOperations(operations);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of MinOperations method, of class Operations.
     */
    @Test
    public void testMinOperations() {
        System.out.println("MinOperations");
        int[][] operations = null;
        Operations instance = new Operations();
        int expResult = 0;
        int result = instance.MinOperations(operations);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

earDown() {
    }
    
}
