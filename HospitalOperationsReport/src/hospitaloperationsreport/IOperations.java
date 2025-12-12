/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package hospitaloperationsreport;

/**
 *
 * @author RC_Supps
 */
public interface IOperations {
    /**
     * Calculates the total number of operations for the given data.
     *
     * @param operations A two-dimensional array of operation counts.
     * @return The total number of operations (int).
     */
    int TotalOperations(int[][] operations);

    /**
     * Calculates the average number of operations for the given data.
     *
     * @param operations A two-dimensional array of operation counts.
     * @return The average number of operations (double).
     */
    double AverageOperations(int[][] operations);

    /**
     * Finds the maximum number of operations in the given data.
     *
     * @param operations A two-dimensional array of operation counts.
     * @return The maximum number of operations (int).
     */
    int MaxOperations(int[][] operations);

    /**
     * Finds the minimum number of operations in the given data.
     *
     * @param operations A two-dimensional array of operation counts.
     * @return The minimum number of operations (int).
     */
    int MinOperations(int[][] operations);
}
