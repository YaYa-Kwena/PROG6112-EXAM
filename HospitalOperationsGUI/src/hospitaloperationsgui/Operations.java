/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitaloperationsgui;

/**
 *
 * @author RC_Supps
 */
public class Operations implements IOperations {

    // Private static data member for hospital operations
    private static final int[][] OPERATIONS_DATA = {
        {300, 150, 700}, // Year 1: Planned, Unplanned, Emergency
        {250, 200, 600}  // Year 2
    };

    @Override
    public int[][] GetOperationsData() {
        return OPERATIONS_DATA;
    }

    @Override
    public int GetTotalOperations() {
        int total = 0;
        for (int[] year : OPERATIONS_DATA) {
            for (int count : year) {
                total += count;
            }
        }
        return total; // Expected: 2200
    }

    @Override
    public int GetTotalOperationsForYearOne() {
        int yearOneTotal = 0;
        for (int count : OPERATIONS_DATA[0]) {
            yearOneTotal += count;
        }
        return yearOneTotal; // Expected: 1150
    }

    @Override
    public int GetTotalOperationsForYearTwo() {
        int yearTwoTotal = 0;
        for (int count : OPERATIONS_DATA[1]) {
            yearTwoTotal += count;
        }
        return yearTwoTotal; // Expected: 1050
    }
}
