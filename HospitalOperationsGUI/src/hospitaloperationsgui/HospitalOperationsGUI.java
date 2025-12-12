/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitaloperationsgui;

/**
 *
 * @author RC_Supps
 */
// Assuming your package name is 'hospitaloperationsgui'
// package hospitaloperationsgui; 

import javax.swing.*;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class HospitalOperationsGUI extends JFrame {

    private final Operations operations;
    private JComboBox<String> operationResultsCbx;
    private JTextArea displayArea;
    private JButton processBtn;
    private JButton saveBtn;

    // Menu Components
    private JMenuBar menuBar;
    private JMenu fileMenu, toolsMenu;
    private JMenuItem exitItem, processItem, saveItem, clearItem;

    // --- Constructor to set up the GUI ---
    public HospitalOperationsGUI() {
        this.operations = new Operations();

        // 1. Setup Frame
        setTitle("Hospital Operations");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); 

        // 2. Setup Menu (Q.2.3)
        setupMenu();

        // 3. Setup Components (Q.2.1)

        // ComboBox
        JLabel label = new JLabel("Operation Results:");
        label.setBounds(20, 20, 150, 25);
        add(label);

        String[] options = {"Total operations", "Total operations for year 1", "Total operations for year 2"};
        operationResultsCbx = new JComboBox<>(options); // Combo box to select total operations for year 1, year 2, or total
        operationResultsCbx.setBounds(180, 20, 180, 25);
        add(operationResultsCbx);

        // Process Button
        processBtn = new JButton("PROCESS");
        processBtn.setBounds(20, 60, 170, 30);
        add(processBtn);

        // Save Data Button
        saveBtn = new JButton("SAVE DATA");
        saveBtn.setBounds(190, 60, 170, 30);
        add(saveBtn);

        // Text Area to display selected operations data
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(20, 110, 340, 130);
        add(scrollPane);

        // 4. Attach Listeners (Event Handling)
        attachListeners();

        setLocationRelativeTo(null); 
        setVisible(true);
    }

    // --- Menu Setup (Q.2.3) ---
    private void setupMenu() {
        menuBar = new JMenuBar();

        // File Menu
        fileMenu = new JMenu("File");
        exitItem = new JMenuItem("Exit");
        fileMenu.add(exitItem);

        // Tools Menu
        toolsMenu = new JMenu("Tools");
        processItem = new JMenuItem("Process");
        saveItem = new JMenuItem("Save Data");
        clearItem = new JMenuItem("Clear");
        toolsMenu.add(processItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);
    }

    // --- Event Handling (Q.2.2, Q.2.3) ---
    private void attachListeners() {
        // ActionListener for Process (Button/Menu Item)
        ActionListener processListener = e -> processOperation();
        processBtn.addActionListener(processListener);
        processItem.addActionListener(processListener);

        // ActionListener for Save Data (Button/Menu Item)
        ActionListener saveListener = e -> saveReport();
        saveBtn.addActionListener(saveListener);
        saveItem.addActionListener(saveListener);

        // ActionListener for Clear menu item (removes items in text area)
        clearItem.addActionListener(e -> displayArea.setText(null)); 

        // ActionListener for Exit menu item (closes application)
        exitItem.addActionListener(e -> System.exit(0)); 
    }

    // Handles calculation based on ComboBox selection (Q.2.2)
    private void processOperation() {
        String selection = (String) operationResultsCbx.getSelectedItem();
        String resultText = "HOSPITAL OPERATIONS APPLICATION\n*************************\n";
        String value;

        if (selection.equals("Total operations")) {
            value = String.valueOf(operations.GetTotalOperations());
            resultText += "Total operations: " + value; // Total operations
        } else if (selection.equals("Total operations for year 1")) {
            value = String.valueOf(operations.GetTotalOperationsForYearOne());
            resultText += "Total operations for year 1: " + value; // Total operations for year 1
        } else if (selection.equals("Total operations for year 2")) {
            value = String.valueOf(operations.GetTotalOperationsForYearTwo());
            resultText += "Total operations for year 2: " + value; // Total operations for year 2
        } else {
            return;
        }

        // Display the result in the text area
        displayArea.setText(resultText);
    }

    // Saves the content of the text area to data.txt (Q.2.2)
    private void saveReport() {
        String reportContent = displayArea.getText();
        if (reportContent.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data to save. Please Process first.", "Save Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Saves the information in the text area to a file called data.txt
        try (PrintWriter out = new PrintWriter(new FileWriter("data.txt"))) {

            // Format for data.txt sample
            out.println("DATA 1.06");
            out.println("*********");
            // The content from the displayArea is written next
            out.println(reportContent.replace("HOSPITAL OPERATIONS APPLICATION\n", "")); 
            out.flush();
            JOptionPane.showMessageDialog(this, "Report saved successfully to data.txt!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HospitalOperationsGUI());
    }
}