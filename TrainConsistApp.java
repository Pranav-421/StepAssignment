import java.util.ArrayList;
import java.util.List;

//TrainConsistApp - UC1: Initialize Train and Display Consist Summary
public class TrainConsistApp {

    public static void main(String[] args) {
        // 1. Application prints welcome message
        System.out.println("=== Train Consist Management App ===\n");

        // 2. Train consist is initialized
        // Using List interface with ArrayList implementation for dynamic sizing
        List<String> trainConsist = new ArrayList<>();

        System.out.println("Train initialized successfully...");

        // 3. Initial bogie count is displayed
        // Using the size() method to show the count of elements in the list
        System.out.println("Initial Bogie Count : " + trainConsist.size());

        // 4. Display the current consist (empty list at this stage)
        System.out.println("Current Train Consist : " + trainConsist);

        // 5. Program continues
        System.out.println("\nSystem ready for operations...");
    }
}