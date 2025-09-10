package Subject;

import Observer.Observer;

/**
 * The Subject interface defines the contract for objects that maintain 
 * a list of observers and notify them of state changes. In the Coffee 
 * Cooperative system, this represents the cooperative that manages 
 * barista subscriptions and notifies them about new coffee batches.
 */
public interface Subject {
    
    /**
     * Registers an observer to receive notifications about state changes.
     * 
     * @param observer The observer to be registered for notifications
     */
    public void registerObserver(Observer observer);
    
    /**
     * Removes an observer from the notification list. The observer will
     * 
     * @param observer The observer to be removed from notifications
     */
    public void removeObserver(Observer observer);
    
    /**
     * Notifies all registered observers about a state change.
     */
    public void notifyObservers();
}