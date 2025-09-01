import java.util.ArrayList;
import java.util.Scanner;

/**
 * Series class for TV Series Management Application
 * This class contains all the working methods for managing TV series
 * 
 * @author ST10486077
 * @version 1.0
 * @since 2025
 */
public class Series {
    // Private fields for information hiding
    private final ArrayList<SeriesModel> seriesList;
    private final Scanner scanner;
    
    /**
     * Constructor to initialize the Series class
     * Demonstrates constructor usage and information hiding
     */
    public Series() {
        this.seriesList = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Captures a new TV series from user input
     * Validates age restriction and saves to memory
     */
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("********************");
        
        SeriesModel newSeries = new SeriesModel();
        
        // Get series ID
        System.out.print("Enter the series id: ");
        newSeries.SeriesId = scanner.nextLine();
        
        // Get series name
        System.out.print("Enter the series name: ");
        newSeries.SeriesName = scanner.nextLine();
        
        // Get and validate age restriction
        newSeries.SeriesAge = getValidAgeRestriction();
        
        // Get number of episodes
        System.out.print("Enter the number of episodes for " + newSeries.SeriesName + ": ");
        newSeries.SeriesNumberOfEpisodes = scanner.nextLine();
        
        // Save to memory using ArrayList
        seriesList.add(newSeries);
        
        System.out.println("Series processed successfully!!!");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
    }
    
    /**
     * Validates age restriction input
     * Ensures age is between 2 and 18 and is numeric
     * @return valid age restriction string
     */
    private String getValidAgeRestriction() {
        String age;
        boolean validAge = false;
        
        do {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            // Check if input is numeric
            if (!age.matches("\\d+")) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            // Check if age is within valid range
            int ageNum = Integer.parseInt(age);
            if (ageNum < 2 || ageNum > 18) {
                System.out.println("You have entered a incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            validAge = true;
        } while (!validAge);
        
        return age;
    }
    
    /**
     * Searches for a series by ID
     * Displays series details if found, error message if not found
     */
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String searchId = scanner.nextLine();
        
        // Search through the series list
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(searchId)) {
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + searchId + " was not found!");
        }
        
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
    }
    
    /**
     * Updates an existing series
     * Allows updating name, age restriction, and number of episodes
     */
    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String updateId = scanner.nextLine();
        
        // Find the series to update
        SeriesModel seriesToUpdate = null;
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(updateId)) {
                seriesToUpdate = series;
                break;
            }
        }
        
        if (seriesToUpdate != null) {
            // Update series name
            System.out.print("Enter the series name: ");
            seriesToUpdate.SeriesName = scanner.nextLine();
            
            // Update age restriction with validation
            seriesToUpdate.SeriesAge = getValidAgeRestriction();
            
            // Update number of episodes
            System.out.print("Enter the number of episodes: ");
            seriesToUpdate.SeriesNumberOfEpisodes = scanner.nextLine();
            
            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series with Series Id: " + updateId + " was not found!");
        }
        
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
    }
    
    /**
     * Deletes a series after confirmation
     * Removes the series from memory
     */
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        // Find and delete the series
        boolean deleted = false;
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).SeriesId.equals(deleteId)) {
                System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
                String confirmation = scanner.nextLine();
                
                if (confirmation.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
                    deleted = true;
                }
                break;
            }
        }
        
        if (!deleted) {
            System.out.println("Series with Series Id: " + deleteId + " was not found!");
        }
        
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
    }
    
    /**
     * Generates and displays a report of all series
     * Shows all series data in a formatted report
     */
    public void SeriesReport() {
        System.out.println("SERIES REPORT - 2025");
        System.out.println("********************");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series data available.");
        } else {
            for (SeriesModel series : seriesList) {
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                System.out.println("---");
            }
        }
        
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
    }
    
    /**
     * Exits the series application
     * Closes the scanner and displays exit message
     */
    public void ExitSeriesApplication() {
        System.out.println("Thank you for using the TV Series Management Application!");
        scanner.close();
        System.exit(0);
    }
    
    /**
     * Displays the main menu
     * Shows all available options to the user
     */
    public void displayMenu() {
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
    }
    
    /**
     * Validates age restriction for testing purposes
     * @param age the age to validate
     * @return true if valid, false otherwise
     */
    public boolean validateAgeRestriction(String age) {
        try {
            int ageNum = Integer.parseInt(age);
            return ageNum >= 2 && ageNum <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Searches for a series and returns it (for testing)
     * @param seriesId the ID to search for
     * @return the series if found, null otherwise
     */
    public SeriesModel findSeries(String seriesId) {
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(seriesId)) {
                return series;
            }
        }
        return null;
    }
    
    /**
     * Gets the current number of series (for testing)
     * @return the number of series in the list
     */
    public int getSeriesCount() {
        return seriesList.size();
    }
} 
