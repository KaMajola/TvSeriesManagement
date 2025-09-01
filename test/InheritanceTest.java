import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for inheritance classes (BaseSeries and TVSeries)
 * These tests validate inheritance concepts and polymorphism
 * 
 * @author ST10486077
 * @version 1.0
 * @since 2025
 */
public class InheritanceTest {
    private TVSeries tvSeries;
    private SeriesModel seriesModel;
    
    /**
     * Set up test environment before each test
     * Creates test objects for inheritance testing
     */
    @BeforeEach
    public void setUp() {
        // Create a test TVSeries object
        tvSeries = new TVSeries("101", "Extreme Sports", "12", "10");
        
        // Create a test SeriesModel object
        seriesModel = new SeriesModel();
        seriesModel.SeriesId = "102";
        seriesModel.SeriesName = "Bargain Hunters";
        seriesModel.SeriesAge = "10";
        seriesModel.SeriesNumberOfEpisodes = "15";
    }
    
    /**
     * Test inheritance relationship between BaseSeries and TVSeries
     * Validates that TVSeries properly extends BaseSeries
     */
    @Test
    public void TestInheritanceRelationship() {
        // Act & Assert: Verify that TVSeries is an instance of BaseSeries
        assertTrue(tvSeries instanceof BaseSeries, "TVSeries should inherit from BaseSeries");
        
        // Verify that TVSeries is also an instance of TVSeries
        assertTrue(tvSeries instanceof TVSeries, "TVSeries should be an instance of TVSeries");
    }
    
    /**
     * Test constructor inheritance and super() call
     * Validates that parent constructor is properly called
     */
    @Test
    public void TestConstructorInheritance() {
        // Arrange: Create a new TVSeries with specific values
        TVSeries testSeries = new TVSeries("103", "Home Cooking", "8", "20");
        
        // Act & Assert: Verify that inherited fields are set correctly
        assertEquals("103", testSeries.getSeriesId(), "Series ID should be set via parent constructor");
        assertEquals("Home Cooking", testSeries.getSeriesName(), "Series name should be set via parent constructor");
        assertEquals("8", testSeries.getSeriesAge(), "Series age should be set via child constructor");
        assertEquals("20", testSeries.getSeriesNumberOfEpisodes(), "Series episodes should be set via child constructor");
    }
    
    /**
     * Test method overriding and polymorphism
     * Validates that abstract method is properly implemented
     */
    @Test
    public void TestMethodOverriding() {
        // Act: Call the overridden method
        String seriesInfo = tvSeries.getSeriesInfo();
        
        // Assert: Verify that the method returns the expected format
        assertNotNull(seriesInfo, "Series info should not be null");
        assertTrue(seriesInfo.contains("SERIES ID: 101"), "Series info should contain series ID");
        assertTrue(seriesInfo.contains("SERIES NAME: Extreme Sports"), "Series info should contain series name");
        assertTrue(seriesInfo.contains("SERIES AGE RESTRICTION: 12"), "Series info should contain age restriction");
        assertTrue(seriesInfo.contains("NUMBER OF EPISODES: 10"), "Series info should contain episode count");
    }
    
    /**
     * Test getter and setter methods inheritance
     * Validates that inherited getters and setters work correctly
     */
    @Test
    public void TestGetterSetterInheritance() {
        // Act: Use inherited setters to modify values
        tvSeries.setSeriesId("999");
        tvSeries.setSeriesName("Updated Series");
        
        // Assert: Verify that values were updated correctly
        assertEquals("999", tvSeries.getSeriesId(), "Series ID should be updated via inherited setter");
        assertEquals("Updated Series", tvSeries.getSeriesName(), "Series name should be updated via inherited setter");
    }
    
    /**
     * Test child-specific getter and setter methods
     * Validates that TVSeries-specific methods work correctly
     */
    @Test
    public void TestChildSpecificMethods() {
        // Act: Use child-specific setters to modify values
        tvSeries.setSeriesAge("15");
        tvSeries.setSeriesNumberOfEpisodes("25");
        
        // Assert: Verify that values were updated correctly
        assertEquals("15", tvSeries.getSeriesAge(), "Series age should be updated via child setter");
        assertEquals("25", tvSeries.getSeriesNumberOfEpisodes(), "Series episodes should be updated via child setter");
    }
    
    /**
     * Test conversion from SeriesModel to TVSeries
     * Validates the static factory method
     */
    @Test
    public void TestSeriesModelToTVSeriesConversion() {
        // Act: Convert SeriesModel to TVSeries
        TVSeries convertedSeries = TVSeries.fromSeriesModel(seriesModel);
        
        // Assert: Verify that conversion was successful
        assertNotNull(convertedSeries, "Converted TVSeries should not be null");
        assertEquals("102", convertedSeries.getSeriesId(), "Converted series ID should match");
        assertEquals("Bargain Hunters", convertedSeries.getSeriesName(), "Converted series name should match");
        assertEquals("10", convertedSeries.getSeriesAge(), "Converted series age should match");
        assertEquals("15", convertedSeries.getSeriesNumberOfEpisodes(), "Converted series episodes should match");
    }
    
    /**
     * Test conversion from TVSeries to SeriesModel
     * Validates the conversion method
     */
    @Test
    public void TestTVSeriesToSeriesModelConversion() {
        // Act: Convert TVSeries to SeriesModel
        SeriesModel convertedModel = tvSeries.toSeriesModel();
        
        // Assert: Verify that conversion was successful
        assertNotNull(convertedModel, "Converted SeriesModel should not be null");
        assertEquals("101", convertedModel.SeriesId, "Converted model series ID should match");
        assertEquals("Extreme Sports", convertedModel.SeriesName, "Converted model series name should match");
        assertEquals("12", convertedModel.SeriesAge, "Converted model series age should match");
        assertEquals("10", convertedModel.SeriesNumberOfEpisodes, "Converted model series episodes should match");
    }
    
    /**
     * Test polymorphism with BaseSeries reference
     * Validates that polymorphic behavior works correctly
     */
    @Test
    public void TestPolymorphism() {
        // Arrange: Create a BaseSeries reference to a TVSeries object
        BaseSeries baseSeries = tvSeries;
        
        // Act: Call methods through the base class reference
        String seriesId = baseSeries.getSeriesId();
        String seriesName = baseSeries.getSeriesName();
        String seriesInfo = baseSeries.getSeriesInfo();
        
        // Assert: Verify that polymorphic behavior works correctly
        assertEquals("101", seriesId, "Polymorphic getSeriesId should work correctly");
        assertEquals("Extreme Sports", seriesName, "Polymorphic getSeriesName should work correctly");
        assertNotNull(seriesInfo, "Polymorphic getSeriesInfo should work correctly");
        assertTrue(seriesInfo.contains("Extreme Sports"), "Polymorphic method should return correct implementation");
    }
    
    /**
     * Test information hiding with private fields
     * Validates that private fields are properly encapsulated
     */
    @Test
    public void TestInformationHiding() {
        // Act: Access fields through public methods only
        String seriesId = tvSeries.getSeriesId();
        String seriesName = tvSeries.getSeriesName();
        String seriesAge = tvSeries.getSeriesAge();
        String seriesEpisodes = tvSeries.getSeriesNumberOfEpisodes();
        
        // Assert: Verify that all fields are accessible through public methods
        assertNotNull(seriesId, "Series ID should be accessible through getter");
        assertNotNull(seriesName, "Series name should be accessible through getter");
        assertNotNull(seriesAge, "Series age should be accessible through getter");
        assertNotNull(seriesEpisodes, "Series episodes should be accessible through getter");
    }
} 