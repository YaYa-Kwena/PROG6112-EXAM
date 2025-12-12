/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package hospitaloperationsgui;

/**
 *
 * @author RC_Supps
 */
public interface IOperations {

    // Retrieves the 2D array of operations data
    int[][] GetOperationsData(); 

    // Calculates the total operations for both years
    int GetTotalOperations(); 

    // Calculates the total operations for Year 1
    int GetTotalOperationsForYearOne(); 

    // Calculates the total operations for Year 2
    int GetTotalOperationsForYearTwo(); 
}
