import java.util.Scanner;

public class AccommodationAreaController {
    private static Area activeArea;

    public static void main(String[] args) {
        GymArea gym = new GymArea();
        SwimmingArea swimmingPool = new SwimmingArea();
        activeArea = gym; // Default active area
        try (Scanner scanner = new Scanner(System.in)) {
            char choice;
            
            do {
                System.out.println("\n--- Speke Apartments Accommodation Control ---");
                System.out.println("S - Select active area (G=Gym, P=Swimming)");
                System.out.println("W - Add occupants");
                System.out.println("X - Remove occupants");
                System.out.println("Y - Switch a light ON");
                System.out.println("Z - Switch a light OFF");
                System.out.println("R - Report status");
                System.out.println("Q - Quit");
                System.out.print("Choose an option: ");
                
                choice = scanner.next().toUpperCase().charAt(0);
                
                switch (choice) {
                    case 'S' -> {
                        System.out.print("Select area (G for Gym, P for Swimming): ");
                        char areaChoice = scanner.next().toUpperCase().charAt(0);
                    switch (areaChoice) {
                        case 'G' -> {
                            activeArea = gym;
                            System.out.println("Gym is now the active area.");
                        }
                        case 'P' -> {
                            activeArea = swimmingPool;
                            System.out.println("Swimming Pool is now the active area.");
                        }
                        default -> System.out.println("Invalid area selection. Please use G or P.");
                    }
                    }
                    
                    case 'W' -> {
                        System.out.print("Enter number of occupants to add: ");
                        if (scanner.hasNextInt()) {
                            int addNum = scanner.nextInt();
                            if (addNum > 0) {
                                activeArea.addOccupants(addNum);
                            } else {
                                System.out.println("Please enter a positive number.");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter an integer.");
                            scanner.next(); // Clear the invalid input
                        }
                    }
                    
                    case 'X' -> {
                        System.out.print("Enter number of occupants to remove: ");
                        if (scanner.hasNextInt()) {
                            int removeNum = scanner.nextInt();
                            if (removeNum > 0) {
                                activeArea.removeOccupants(removeNum);
                            } else {
                                System.out.println("Please enter a positive number.");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter an integer.");
                            scanner.next();
                        }
                    }
                    
                    case 'Y' -> {
                        System.out.print("Enter light number to switch ON (1, 2, or 3): ");
                        if (scanner.hasNextInt()) {
                            int lightOn = scanner.nextInt();
                            if (lightOn >= 1 && lightOn <= 3) {
                                activeArea.switchLightOn(lightOn - 1); // Adjust for 0-based index
                            } else {
                                System.out.println("Invalid light number. Please enter 1, 2, or 3.");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter an integer.");
                            scanner.next();
                        }
                    }
                    
                    case 'Z' -> {
                        System.out.print("Enter light number to switch OFF (1, 2, or 3): ");
                        if (scanner.hasNextInt()) {
                            int lightOff = scanner.nextInt();
                            if (lightOff >= 1 && lightOff <= 3) {
                                activeArea.switchLightOff(lightOff - 1);
                            } else {
                                System.out.println("Invalid light number. Please enter 1, 2, or 3.");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter an integer.");
                            scanner.next();
                        }
                    }
                    
                    case 'R' -> activeArea.reportStatus();
                    
                    case 'Q' -> System.out.println("Thank you for using the system. Goodbye!");
                    
                    default -> System.out.println("Invalid option. Please select from the menu.");
                }
                
            } while (choice != 'Q');
        }
    }
}

abstract class Area {
    protected String areaName;
    protected int occupants;
    protected boolean[] lights;

    public Area(String name) {
        this.areaName = name;
        this.occupants = 0;
        this.lights = new boolean[3]; 
    }

    public void addOccupants(int n) {
        occupants += n;
        System.out.println(n + " occupant(s) added. Total occupants: " + occupants);
    }

    public void removeOccupants(int n) {
        if (n <= occupants) {
            occupants -= n;
            System.out.println(n + " occupant(s) removed. Total occupants: " + occupants);
        } else {
            System.out.println("Cannot remove more occupants than are present. Occupants set to 0.");
            occupants = 0;
        }
    }

    public void switchLightOn(int lightIndex) {
        lights[lightIndex] = true;
        System.out.println("Light " + (lightIndex + 1) + " is now ON.");
    }

    public void switchLightOff(int lightIndex) {
        lights[lightIndex] = false;
        System.out.println("Light " + (lightIndex + 1) + " is now OFF.");
    }

    public void reportStatus() {
        System.out.println("\n--- Status Report ---");
        System.out.println("Area: " + areaName);
        System.out.println("Occupants: " + occupants);
        System.out.print("Lights: ");
        for (int i = 0; i < lights.length; i++) {
            System.out.print("Light " + (i + 1) + "=" + (lights[i] ? "ON" : "OFF"));
            if (i < lights.length - 1) System.out.print(", ");
        }
        System.out.println();
    }
}

class GymArea extends Area {
    public GymArea() {
        super("Gym");
    }
}

class SwimmingArea extends Area {
    public SwimmingArea() {
        super("Swimming Pool");
    }
}