package Subject;

import Observer.Observer;
import Model.CoffeeBatch;
import java.util.ArrayList;
import java.util.List;

/**
 * The CoffeeCooperative class represents a coffee cooperative that manages
 * specialty coffee batches and notifies subscribed baristas when new 
 * batches become available.
 * 
 * @author Estudiantes
 */
public class CoffeeCooperative implements Subject {
    private List<Observer> observers = new ArrayList<Observer>();
    private CoffeeBatch currentBatch;
    
    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
        System.out.println("New barista subscribed to the Coffee Cooperative!");
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("A barista unsubscribed to the Coffee Cooperative!");
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(currentBatch);
        }
        displayNewBatchNotification();
    }
    
    /**
     * Sets a new coffee batch and notifies all subscribed baristas.
     * 
     * @param variety The coffee variety
     * @param tastingNotes The tasting notes
     * @param origin The origin location
     * @param altitude The cultivation altitude
     * @param producerName The producer's name
     * @param availableQuantity The available quantity in pounds
     */
    public void setNewBatch(String variety, String tastingNotes, String origin, 
                           int altitude, String producerName, int availableQuantity) {
        this.currentBatch = new CoffeeBatch(variety, tastingNotes, origin, 
                                          altitude, producerName, availableQuantity);
        batchChanged();
    }
    
    /**
     * Sets a new coffee batch using a CoffeeBatch object and notifies all subscribers.
     * 
     * @param coffeeBatch The new coffee batch
     */
    public void setNewBatch(CoffeeBatch coffeeBatch) {
        this.currentBatch = coffeeBatch;
        batchChanged();
    }
    
    /**
     * Called when a new batch is available. Triggers notification to all observers.
     */
    public void batchChanged() {
        notifyObservers();
    }
    
    /**
     * Displays information about the new batch notification.
     */
    private void displayNewBatchNotification() {
        System.out.println("\n=== NEW SPECIALTY COFFEE BATCH AVAILABLE ===");
        System.out.println("Variety: " + currentBatch.getVariety());
        System.out.println("Tasting Notes: " + currentBatch.getTastingNotes());
        System.out.println("Origin: " + currentBatch.getOrigin());
        System.out.println("Altitude: " + currentBatch.getAltitude() + " masl");
        System.out.println("Producer: " + currentBatch.getProducerName());
        System.out.println("Available: " + currentBatch.getAvailableQuantity() + " lbs");
        System.out.println("All subscribed baristas have been notified!");
        System.out.println();
    }
    
    /**
     * Gets the current coffee batch.
     * 
     * @return The current coffee batch, or null if no batch is set
     */
    public CoffeeBatch getCurrentBatch() {
        return currentBatch;
    }
    
    /**
     * Gets the number of subscribed observers.
     * 
     * @return The number of registered observers
     */
    public int getObserverCount() {
        return observers.size();
    }
}