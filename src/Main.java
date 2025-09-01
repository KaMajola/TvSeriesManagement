import java.util.Scanner;

/**
 * Main class for TV Series Management Application
 * This class serves as the entry point for the application
 * 
 * @author ST10486077
 * @version 1.0
 * @since 2025
 */
public class Main {
    public static void main(String[] args) {
        // Display welcome message
        try ( // Initialize scanner for user input
                Scanner scanner = new Scanner(System.in)) {
            // Display welcome message
            System.out.println("LATEST SERIES - 2025");
            System.out.println("********************");
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String choice = scanner.nextLine();
            // Check if user wants to launch the application
            if (choice.equals("1")) {
                // Create Series object to manage TV series
                Series seriesManager = new Series();
                
                // Main application loop
                boolean running = true;
                while (running) {
                    // Display menu
                    seriesManager.displayMenu();
                    
                    // Get user choice
                    String menuChoice = scanner.nextLine();
                    
                    // Process user choice using switch statement
                    switch (menuChoice) {
                        case "1" -> seriesManager.CaptureSeries();
                        case "2" -> seriesManager.SearchSeries();
                        case "3" -> seriesManager.UpdateSeries();
                        case "4" -> seriesManager.DeleteSeries();
                        case "5" -> seriesManager.SeriesReport();
                        case "6" -> {
                            seriesManager.ExitSeriesApplication();
                            running = false;
                        }
                        default -> System.out.println("Invalid choice. Please select a valid option.");
                    }
                    
                    // If not exiting, ask if user wants to continue
                    if (running) {
                        System.out.print("Enter (1) to launch menu or any other key to exit: ");
                        String continueChoice = scanner.nextLine();
                        if (!continueChoice.equals("1")) {
                            running = false;
                        }
                    }
                }
            }
            // Close scanner and exit
        }
        System.out.println("Application terminated.");
    }
} 