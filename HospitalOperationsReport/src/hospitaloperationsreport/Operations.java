/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitaloperationsreport;

/**
 *
 * @author RC_Supps
 */
public class Operations implements IOperations {

    @Override
    public int TotalOperations(int[][] operations) {
        int total = 0;
        // Iterate over the years (rows)
        for (int i = 0; i < operations.length; i++) {
            // Iterate over the quarters (columns)
            for (int j = 0; j < operations[i].length; j++) {
                total += operations[i][j];
            }
        }
        return total;
    }

    @Override
    public double AverageOperations(int[][] operations) {
        // Calculate the total first
        int total = TotalOperations(operations);

        // Calculate the total number of data points
        int count = 0;
        for (int[] year : operations) {
            count += year.length;
        }

        // Return the average (ensure double division)
        if (count > 0) {
            return (double) total / count;
        } else {
            return 0.0; // Avoid division by zero
        }
    }

    @Override
    public int MaxOperations(int[][] operations) {
        // Initialize max with the first element for comparison
        int max = operations[0][0];

        for (int[] year : operations) {
            for (int quarterOperations : year) {
                if (quarterOperations > max) {
                    max = quarterOperations;
                }
            }
        }
        return max;
    }

    @Override
    public int MinOperations(int[][] operations) {
        // Initialize min with the first element for comparison
        int min = operations[0][0];

        for (int[] year : operations) {
            for (int quarterOperations : year) {
                if (quarterOperations < min) {
                    min = quarterOperations;
                }
            }
        }
        return min;
    }
}
