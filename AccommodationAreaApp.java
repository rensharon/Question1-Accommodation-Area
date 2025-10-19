package com.mycompany.accommodationareaapp;

import java.util.Scanner;

abstract class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights;

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
        this.lights = new boolean[3];
    }

    public String getName() { return name; }
    public int getOccupants() { return occupants; }

    public void addOccupants(int n) {
        if (n >= 0) occupants += n;
    }

    public void removeOccupants(int n) {
        if (n >= 0) {
            occupants -= n;
            if (occupants < 0) occupants = 0;
        }
    }

    public void switchOn(int lightNo) {
        if (lightNo >= 1 && lightNo <= 3) lights[lightNo - 1] = true;
    }

    public void switchOff(int lightNo) {
        if (lightNo >= 1 && lightNo <= 3) lights[lightNo - 1] = false;
    }

    public String lightsStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lights.length; i++) {
            sb.append("Light ").append(i + 1)
              .append(": ").append(lights[i] ? "ON" : "OFF");
            if (i < lights.length - 1) sb.append(" | ");
        }
        return sb.toString();
    }

    public String report() {
        return name + " - Occupants: " + occupants + " - " + lightsStatus();
    }
}

class GymArea extends Area {
    public GymArea() { super("Gym Area"); }
}

class SwimmingArea extends Area {
    public SwimmingArea() { super("Swimming Area"); }
}

public class AccommodationAreaApp {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Area gym = new GymArea();
        Area pool = new SwimmingArea();
        Area active = gym;
        boolean running = true;

        while (running) {
            printMenu(active);
            String cmd = sc.nextLine().trim().toUpperCase();

            switch (cmd) {
                case "S":
                    System.out.print("Select active area (G = Gym, P = Swimming): ");
                    String choice = sc.nextLine().trim().toUpperCase();
                    if (choice.equals("G")) {
                        active = gym;
                        System.out.println("Active area set to Gym.");
                    } else if (choice.equals("P")) {
                        active = pool;
                        System.out.println("Active area set to Swimming.");
                    } else {
                        System.out.println("Invalid selection. Use G or P.");
                    }
                    break;

                case "W":
                    System.out.print("Enter number of occupants to add: ");
                    int add = readInt();
                    active.addOccupants(add);
                    System.out.println(add + " occupants added to " + active.getName());
                    break;

                case "X":
                    System.out.print("Enter number of occupants to remove: ");
                    int remove = readInt();
                    active.removeOccupants(remove);
                    System.out.println(remove + " occupants removed from " + active.getName());
                    break;

                case "Y":
                    System.out.print("Enter light number to switch ON (1–3): ");
                    int on = readInt();
                    active.switchOn(on);
                    System.out.println("Light " + on + " switched ON in " + active.getName());
                    break;

                case "Z":
                    System.out.print("Enter light number to switch OFF (1–3): ");
                    int off = readInt();
                    active.switchOff(off);
                    System.out.println("Light " + off + " switched OFF in " + active.getName());
                    break;

                case "R":
                    System.out.println("---- STATUS REPORT ----");
                    System.out.println(gym.report());
                    System.out.println(pool.report());
                    System.out.println("-----------------------");
                    break;

                case "Q":
                    System.out.println("Program ended successfully.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void printMenu(Area active) {
        System.out.println("=== Accommodation Area Control ===");
        System.out.println("Active area: " + active.getName());
        System.out.println("S – Select active area (G/P)");
        System.out.println("W – Add occupants");
        System.out.println("X – Remove occupants");
        System.out.println("Y – Switch ON light (1–3)");
        System.out.println("Z – Switch OFF light (1–3)");
        System.out.println("R – Report status");
        System.out.println("Q – Quit");
        System.out.print("Enter option: ");
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }
}
