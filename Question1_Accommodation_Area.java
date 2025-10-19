
package question1_accommodation_area;

import java.util.Scanner;

// Abstract parent class for any accommodation area
abstract class AccommodationArea {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public AccommodationArea(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public void switchLightOn(int n) {
        lights[n - 1] = true;
    }

    public void switchLightOff(int n) {
        lights[n - 1] = false;
    }

    public void reportStatus() {
        System.out.println("\n--- STATUS REPORT ---");
        System.out.println("Area: " + name);
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
        System.out.println("----------------------");
    }
}

// Gym area subclass
class GymArea extends AccommodationArea {
    public GymArea() {
        super("Gym Area");
    }
}

// Swimming area subclass
class SwimmingArea extends AccommodationArea {
    public SwimmingArea() {
        super("Swimming Area");
    }
}

// Main class for Estates Manager system
public class Question1_Accommodation_Area {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccommodationArea gym = new GymArea();
        AccommodationArea swim = new SwimmingArea();
        AccommodationArea active = gym;

        String choice;

        do {
            System.out.println("\n=== ESTATES MANAGER MENU ===");
            System.out.println("Active Area: " + active.name);
            System.out.println("S - Select Area (G = Gym, P = Swimming)");
            System.out.println("W - Add Occupants");
            System.out.println("X - Remove Occupants");
            System.out.println("Y - Switch ON Light (1-3)");
            System.out.println("Z - Switch OFF Light (1-3)");
            System.out.println("R - Report Status");
            System.out.println("Q - Quit");
            System.out.print("Enter option: ");
            choice = scanner.next().toUpperCase();

            switch (choice) {
                case "S":
                    System.out.print("Select area (G=Gym, P=Swimming): ");
                    String area = scanner.next().toUpperCase();
                    if (area.equals("G")) active = gym;
                    else if (area.equals("P")) active = swim;
                    else System.out.println("Invalid area.");
                    break;

                case "W":
                    System.out.print("Enter number of occupants to add: ");
                    if (scanner.hasNextInt()) active.addOccupants(scanner.nextInt());
                    else { System.out.println("Invalid input."); scanner.next(); }
                    break;

                case "X":
                    System.out.print("Enter number of occupants to remove: ");
                    if (scanner.hasNextInt()) active.removeOccupants(scanner.nextInt());
                    else { System.out.println("Invalid input."); scanner.next(); }
                    break;

                case "Y":
                    System.out.print("Enter light number (1–3) to switch ON: ");
                    if (scanner.hasNextInt()) {
                        int n = scanner.nextInt();
                        if (n >= 1 && n <= 3) active.switchLightOn(n);
                        else System.out.println("Invalid light number.");
                    } else { System.out.println("Invalid input."); scanner.next(); }
                    break;

                case "Z":
                    System.out.print("Enter light number (1–3) to switch OFF: ");
                    if (scanner.hasNextInt()) {
                        int n = scanner.nextInt();
                        if (n >= 1 && n <= 3) active.switchLightOff(n);
                        else System.out.println("Invalid light number.");
                    } else { System.out.println("Invalid input."); scanner.next(); }
                    break;

                case "R":
                    active.reportStatus();
                    break;

                case "Q":
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

        } while (!choice.equals("Q"));

        scanner.close();
    }
}

