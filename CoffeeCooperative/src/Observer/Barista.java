package Observer;

import Model.CoffeeBatch;
import Subject.Subject;

/**
 * The Barista class represents a coffee barista who can subscribe to the 
 * Coffee Cooperative to receive notifications about new specialty coffee 
 * batches. Each barista has a name and identification for personalized 
 * notifications.
 */
public class Barista implements Observer {
    private String name;
    private String identification;
    private CoffeeBatch currentBatch;
    private Subject coffeeCooperative;
    
    /**
     * Constructs a new Barista with the specified details.
     * Note: The barista is NOT automatically subscribed to the cooperative.
     * 
     * @param name The barista's name
     * @param identification The barista's identification number
     * @param coffeeCooperative The coffee cooperative reference for future subscription
     */
    public Barista(String name, String identification, Subject coffeeCooperative) {
        this.name = name;
        this.identification = identification;
        this.coffeeCooperative = coffeeCooperative;
        // Removed automatic subscription
    }
    
    /**
     * Called when the coffee cooperative notifies about a new coffee batch.
     * Updates the barista's current batch information. The cooperative
     * handles the notification display.
     * 
     * @param coffeeBatch The new coffee batch that has become available
     */
    @Override
    public void update(CoffeeBatch coffeeBatch) {
        this.currentBatch = coffeeBatch;
    }
    
    /**
     * Unsubscribes the barista from the coffee cooperative.
     * After calling this method, the barista will no longer receive
     * notifications about new coffee batches.
     */
    public void unsubscribe() {
        coffeeCooperative.removeObserver(this);
        System.out.println("Barista " + name + " has unsubscribed from the Coffee Cooperative.");
    }
    
    /**
     * Subscribes the barista to the coffee cooperative.
     * After calling this method, the barista will receive notifications
     * about new coffee batches.
     */
    public void subscribe() {
        coffeeCooperative.registerObserver(this);
    }
    
    // Getter methods
    
    /**
     * Gets the barista's name.
     * @return The barista's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Gets the barista's identification.
     * @return The barista's identification number
     */
    public String getIdentification() {
        return identification;
    }
    
    /**
     * Gets the current coffee batch information.
     * @return The current coffee batch, or null if no batch has been received
     */
    public CoffeeBatch getCurrentBatch() {
        return currentBatch;
    }
}