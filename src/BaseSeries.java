/**
 * BaseSeries class demonstrating inheritance concepts
 * This class serves as the base class for series-related functionality
 * 
 * @author ST10486077
 * @version 1.0
 * @since 2025
 */
public abstract class BaseSeries {
    // Protected fields for inheritance
    protected String seriesId;
    protected String seriesName;
    
    /**
     * Constructor for BaseSeries
     * @param seriesId the series identifier
     * @param seriesName the series name
     */
    public BaseSeries(String seriesId, String seriesName) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
    }
    
    /**
     * Abstract method that must be implemented by subclasses
     * @return a string representation of the series
     */
    public abstract String getSeriesInfo();
    
    /**
     * Getter for series ID
     * @return the series ID
     */
    public String getSeriesId() {
        return seriesId;
    }
    
    /**
     * Getter for series name
     * @return the series name
     */
    public String getSeriesName() {
        return seriesName;
    }
    
    /**
     * Setter for series ID
     * @param seriesId the new series ID
     */
    public void setSeriesId(String seriesId) {
        this.seriesId = seriesId;
    }
    
    /**
     * Setter for series name
     * @param seriesName the new series name
     */
    public void setSeriesName(String seriesName) {
        this.seriesName = seriesName;
    }
} 