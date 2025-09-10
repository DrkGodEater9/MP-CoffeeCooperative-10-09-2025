package Control;

import Observer.Barista;
import Subject.CoffeeCooperative;
import Model.CoffeeBatch;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main launcher class for the Coffee Cooperative Observer Pattern demonstration.
 * Provides a menu-driven interface to manage baristas and coffee batches.
 * 
 * @author Estudiantes
 */
public class Launcher {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(" --COFFEE COOPERATIVE OBSERVER PATTERN SYSTEM-- \n");
        
        // Initialize system components
        CoffeeCooperative cooperative = new CoffeeCooperative();
        List<Barista> registeredBaristas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        // Menu loop
        int option;
        do {
            System.out.println("\n=== COFFEE COOPERATIVE MENU ===");
            System.out.println("1. Create new barista");
            System.out.println("2. Subscribe barista to cooperative");
            System.out.println("3. Register new coffee batch");
            System.out.println("4. Notify baristas about new batch");
            System.out.println("5. Remove barista subscription");
            System.out.println("6. Show registered baristas");
            System.out.println("7. Show current batch info");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");
            
            option = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (option) {
                case 1:
                    // Create new barista
                    System.out.print("Enter barista name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter barista identification: ");
                    String identification = scanner.nextLine();
                    
                    // Check if barista already exists
                    boolean exists = false;
                    for (Barista barista : registeredBaristas) {
                        if (barista.getIdentification().equals(identification)) {
                            System.out.println("Barista with ID " + identification + " already exists!");
                            exists = true;
                            break;
                        }
                    }
                    
                    if (!exists) {
                        Barista newBarista = new Barista(name, identification, cooperative);
                        registeredBaristas.add(newBarista);
                        System.out.println("Barista " + name + " created and subscribed successfully!");
                    }
                    break;
                    
                case 2:
                    // Subscribe barista to cooperative
                    if (registeredBaristas.isEmpty()) {
                        System.out.println("No baristas registered. Create a barista first.");
                    } else {
                        System.out.println("Available baristas:");
                        for (int i = 0; i < registeredBaristas.size(); i++) {
                            Barista barista = registeredBaristas.get(i);
                            System.out.println((i + 1) + ". " + barista.getName() + " (ID: " + barista.getIdentification() + ")");
                        }
                        
                        System.out.print("Select barista number to subscribe: ");
                        int baristaIndex = scanner.nextInt() - 1;
                        scanner.nextLine();
                        
                        if (baristaIndex >= 0 && baristaIndex < registeredBaristas.size()) {
                            Barista selectedBarista = registeredBaristas.get(baristaIndex);
                            cooperative.registerObserver(selectedBarista);
                            System.out.println("Barista " + selectedBarista.getName() + " subscribed to cooperative.");
                        } else {
                            System.out.println("Invalid barista selection.");
                        }
                    }
                    break;
                    
                case 3:
                    // Register new coffee batch
                    System.out.print("Enter coffee variety: ");
                    String variety = scanner.nextLine();
                    System.out.print("Enter tasting notes: ");
                    String tastingNotes = scanner.nextLine();
                    System.out.print("Enter origin: ");
                    String origin = scanner.nextLine();
                    System.out.print("Enter altitude (masl): ");
                    int altitude = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter producer name: ");
                    String producerName = scanner.nextLine();
                    System.out.print("Enter available quantity (lbs): ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine();
                    
                    cooperative.setNewBatch(variety, tastingNotes, origin, altitude, producerName, quantity);
                    System.out.println("New coffee batch registered and all baristas notified!");
                    break;
                    
                case 4:
                    // Notify baristas about batch
                    if (cooperative.getCurrentBatch() == null) {
                        System.out.println("No coffee batch available. Register a batch first.");
                    } else {
                        cooperative.notifyObservers();
                        System.out.println("All baristas have been notified about the current batch!");
                    }
                    break;
                    
                case 5:
                    // Remove barista subscription
                    if (registeredBaristas.isEmpty()) {
                        System.out.println("No baristas registered.");
                    } else {
                        System.out.println("Registered baristas:");
                        for (int i = 0; i < registeredBaristas.size(); i++) {
                            Barista barista = registeredBaristas.get(i);
                            System.out.println((i + 1) + ". " + barista.getName() + " (ID: " + barista.getIdentification() + ")");
                        }
                        
                        System.out.print("Select barista number to unsubscribe: ");
                        int baristaIndex = scanner.nextInt() - 1;
                        scanner.nextLine();
                        
                        if (baristaIndex >= 0 && baristaIndex < registeredBaristas.size()) {
                            Barista selectedBarista = registeredBaristas.get(baristaIndex);
                            selectedBarista.unsubscribe();
                        } else {
                            System.out.println("Invalid barista selection.");
                        }
                    }
                    break;
                    
                case 6:
                    // Show registered baristas
                    if (registeredBaristas.isEmpty()) {
                        System.out.println("No baristas registered.");
                    } else {
                        System.out.println("\n --REGISTERED BARISTAS--");
                        for (Barista barista : registeredBaristas) {
                            System.out.println("Name: " + barista.getName() + " | ID: " + barista.getIdentification());
                        }
                        System.out.println("Total baristas: " + registeredBaristas.size());
                        System.out.println("Active subscribers: " + cooperative.getObserverCount());
                    }
                    break;
                    
                case 7:
                    // Show current batch info
                    CoffeeBatch currentBatch = cooperative.getCurrentBatch();
                    if (currentBatch == null) {
                        System.out.println("No coffee batch currently available.");
                    } else {
                        System.out.println("\n --CURRENT COFFEE BATCH--");
                        System.out.println(currentBatch.toString());
                    }
                    break;
                    
                case 0:
                    System.out.println("Exiting system...");
                    break;
                    
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (option != 0);
        
        scanner.close();
        System.out.println("\n --COFFEE COOPERATIVE SYSTEM CLOSED-- ");
    }
}