package Observer;

import Model.CoffeeBatch;

/**
 * The Observer interface defines the contract for objects that want to be 
 * notified when the state of a Subject changes. In the context of the 
 * Coffee Cooperative system, observers are typically baristas who want 
 * to receive notifications about new coffee batch availability.
 */
public interface Observer {
    
    /**
     * Called by the Subject when a new coffee batch becomes available.
     * 
     * @param coffeeBatch The new coffee batch that has become available
     */
    public void update(CoffeeBatch coffeeBatch);
}