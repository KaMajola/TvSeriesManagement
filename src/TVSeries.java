/**
 * TVSeries class extending BaseSeries to demonstrate inheritance
 * This class represents a TV series with additional properties
 * 
 * @author ST10486077
 * @version 1.0
 * @since 2025
 */
public class TVSeries extends BaseSeries {
    // Additional fields specific to TV series
    private String seriesAge;
    private String seriesNumberOfEpisodes;
    private String seriesId;
    private String seriesName;
    
    /**
     * Constructor for TVSeries
     * @param seriesId the series identifier
     * @param seriesName the series name
     * @param seriesAge the age restriction
     * @param seriesNumberOfEpisodes the number of episodes
     */
    public TVSeries(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        // Call parent constructor using super()
        super(seriesId, seriesName);
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
    
    /**
     * Implementation of abstract method from parent class
     * @return formatted string representation of the TV series
     */
    @Override
    public String getSeriesInfo() {
        return String.format("SERIES ID: %s\nSERIES NAME: %s\nSERIES AGE RESTRICTION: %s\nNUMBER OF EPISODES: %s",
                seriesId, seriesName, seriesAge, seriesNumberOfEpisodes);
    }
    
    /**
     * Getter for series age
     * @return the age restriction
     */
    public String getSeriesAge() {
        return seriesAge;
    }
    
    /**
     * Getter for number of episodes
     * @return the number of episodes
     */
    public String getSeriesNumberOfEpisodes() {
        return seriesNumberOfEpisodes;
    }
    
    /**
     * Setter for series age
     * @param seriesAge the new age restriction
     */
    public void setSeriesAge(String seriesAge) {
        this.seriesAge = seriesAge;
    }
    
    /**
     * Setter for number of episodes
     * @param seriesNumberOfEpisodes the new number of episodes
     */
    public void setSeriesNumberOfEpisodes(String seriesNumberOfEpisodes) {
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
    
    /**
     * Method to convert TVSeries to SeriesModel for compatibility
     * @return SeriesModel object
     */
    public SeriesModel toSeriesModel() {
        SeriesModel model = new SeriesModel();
        model.SeriesId = this.seriesId;
        model.SeriesName = this.seriesName;
        model.SeriesAge = this.seriesAge;
        model.SeriesNumberOfEpisodes = this.seriesNumberOfEpisodes;
        return model;
    }
    
    /**
     * Static method to create TVSeries from SeriesModel
     * @param model the SeriesModel to convert
     * @return TVSeries object
     */
    public static TVSeries fromSeriesModel(SeriesModel model) {
        return new TVSeries(model.SeriesId, model.SeriesName, model.SeriesAge, model.SeriesNumberOfEpisodes);
    }
} 