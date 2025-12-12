/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Supps
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// This file should be placed in a test directory/package
public class TestOperations {

    private final int[][] TEST_DATA = {
        {320, 175, 380},
        {210, 125, 360}
    };
    private final Operations operations = new Operations(); // Instantiate the class under test

    @Test
    void TotalOperations_ReturnsValue() {
        int expected = 1570; // 320+175+380+210+125+360
        int actual = operations.TotalOperations(TEST_DATA);
        assertEquals(expected, actual, "TotalOperations should return 1570");
    }

    @Test
    void AverageOperations_ReturnsValue() {
        // Expected average is 1570 / 6 = 261.666...
        double expected = 261.6666666666667;
        double actual = operations.AverageOperations(TEST_DATA);
        // Use a delta (0.01) for comparing floating-point numbers
        assertEquals(expected, actual, 0.01, "AverageOperations should return approximately 261.67");
    }
}
