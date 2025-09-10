package Model;

/**
 * Represents a coffee batch with all its characteristics
 * @author Estudiantes
 */
public class CoffeeBatch {
    private String variety;           // Varietal 
    private String tastingNotes;      // Tasting notes 
    private String origin;            // Origin location 
    private int altitude;             // Cultivation altitude in meters above sea level 
    private String producerName;      // Producer name
    private int availableQuantity;    // Available quantity in pounds
    
    // Constructor
    public CoffeeBatch(String variety, String tastingNotes, String origin, 
                      int altitude, String producerName, int availableQuantity) {
        this.variety = variety;
        this.tastingNotes = tastingNotes;
        this.origin = origin;
        this.altitude = altitude;
        this.producerName = producerName;
        this.availableQuantity = availableQuantity;
    }
    
    // Getters
    public String getVariety() {
        return variety;
    }
    
    public String getTastingNotes() {
        return tastingNotes;
    }
    
    public String getOrigin() {
        return origin;
    }
    
    public int getAltitude() {
        return altitude;
    }
    
    public String getProducerName() {
        return producerName;
    }
    
    public int getAvailableQuantity() {
        return availableQuantity;
    }
    
    // Setters
    public void setVariety(String variety) {
        this.variety = variety;
    }
    
    public void setTastingNotes(String tastingNotes) {
        this.tastingNotes = tastingNotes;
    }
    
    public void setOrigin(String origin) {
        this.origin = origin;
    }
    
    public void setAltitude(int altitude) {
        this.altitude = altitude;
    }
    
    public void setProducerName(String producerName) {
        this.producerName = producerName;
    }
    
    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
    
    /**
     * Returns a string representation of the coffee batch.
     * @return A formatted string containing all coffee batch information
     */
    @Override
    public String toString() {
        return "CoffeeBatch{" +
                "variety='" + variety + '\'' +
                ", tastingNotes='" + tastingNotes + '\'' +
                ", origin='" + origin + '\'' +
                ", altitude=" + altitude + " masl" +
                ", producerName='" + producerName + '\'' +
                ", availableQuantity=" + availableQuantity + " lbs" +
                '}';
    }
}