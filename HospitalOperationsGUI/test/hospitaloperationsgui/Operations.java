/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package hospitaloperationsgui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Supps
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Example import, adjust to your actual package
import hospitaloperationsgui.Operations; 

public class Operations {

    private final Operations operations = new Operations();

    @Test
    void OperationsYearOne_ReturnsTotalOperations() {
        int expected = 1150; // 300 + 150 + 700
        int actual = operations.GetTotalOperationsForYearOne();
        assertEquals(expected, actual, "Year 1 Total should be 1150");
    }

    @Test
    void OperationsYearTwo_ReturnsTotalOperations() {
        int expected = 1050; // 250 + 200 + 600
        int actual = operations.GetTotalOperationsForYearTwo();
        assertEquals(expected, actual, "Year 2 Total should be 1050");
    }
}
