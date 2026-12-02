import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static IncidentManager manager = new IncidentManager();
    private static FileManager fileManager = new FileManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    reportIncident();
                    break;
                case "2":
                    viewIncidents();
                    break;
                case "3":
                    viewTeams();
                    break;
                case "4":
                    assignTeam();
                    break;
                case "5":
                    updateStatus();
                    break;
                case "6":
                    registerTeam();
                    break;
                case "7":
                    fileManager.generateReport(manager.getAllIncidents());
                    System.out.println("Summary report saved to reports.txt.");
                    break;
                case "8":
                    runConcurrencyDemo();
                    break;
                case "0":
                    saveData();
                    running = false;
                    System.out.println("All data saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 8.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Urban Wildlife Rescue System ===");
        System.out.println("1. Report Incident");
        System.out.println("2. View Incidents");
        System.out.println("3. View Rescue Teams");
        System.out.println("4. Match & Assign Team");
        System.out.println("5. Update Incident Status");
        System.out.println("6. Register Rescue Team");
        System.out.println("7. Generate Summary Report");
        System.out.println("8. Test Concurrent Processing (Threads)");
        System.out.println("0. Save & Exit");
        System.out.print("Enter choice: ");
    }

    private static void loadData() {
        List<RescueTeam> savedTeams = fileManager.loadTeams();
        if (savedTeams.isEmpty()) {
            addDefaultTeams();
        } else {
            for (RescueTeam team : savedTeams) {
                manager.addTeam(team);
            }
        }

        List<RescueIncident> savedIncidents = fileManager.loadIncidents(manager);
        for (RescueIncident inc : savedIncidents) {
            manager.addIncident(inc);
        }
    }

    private static void saveData() {
        fileManager.saveTeams(manager.getAllTeams());
        fileManager.saveIncidents(manager.getAllIncidents());
    }

    private static void addDefaultTeams() {
        List<Equipment> eq1 = new ArrayList<>();
        eq1.add(new Equipment("EQ-1", "Climbing Rope", true));
        eq1.add(new Equipment("EQ-2", "Bird Net", true));
        manager.addTeam(new RescueTeam("TEAM-01", Arrays.asList("Alice", "Bob"),
                Arrays.asList("Bird", "Mammal"), Arrays.asList("Climbing", "First Aid"), eq1, 2));

        List<Equipment> eq2 = new ArrayList<>();
        eq2.add(new Equipment("EQ-3", "Snake Hook", true));
        eq2.add(new Equipment("EQ-4", "Animal Carrier", true));
        manager.addTeam(new RescueTeam("TEAM-02", Arrays.asList("Charlie", "Diana"),
                Arrays.asList("Reptile", "Mammal"), Arrays.asList("Venom Handling", "Trapping"), eq2, 2));
    }

    private static void reportIncident() {
        try {
            System.out.print("Animal Type (Bird / Mammal / Reptile): ");
            String type = scanner.nextLine().trim();

            System.out.print("Species (e.g., Pigeon, Fox, Snake): ");
            String species = scanner.nextLine().trim();

            System.out.print("Condition (injured / trapped / displaced / abandoned): ");
            String condition = scanner.nextLine().trim();

            System.out.print("Number of animals: ");
            int count = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Special requirements (comma-separated, or press Enter): ");
            String reqInput = scanner.nextLine().trim();
            List<String> reqs = reqInput.isEmpty() ? new ArrayList<>() : Arrays.asList(reqInput.split(","));

            Animal animal;
            if (type.equalsIgnoreCase("Bird")) {
                System.out.print("Can the bird fly? (true/false): ");
                boolean canFly = Boolean.parseBoolean(scanner.nextLine().trim());
                System.out.print("Rescue height in meters: ");
                double height = Double.parseDouble(scanner.nextLine().trim());
                animal = new Bird(species, condition, count, reqs, canFly, height);

            } else if (type.equalsIgnoreCase("Mammal")) {
                System.out.print("Is the mammal aggressive? (true/false): ");
                boolean aggressive = Boolean.parseBoolean(scanner.nextLine().trim());
                System.out.print("Estimated weight in kg: ");
                double weight = Double.parseDouble(scanner.nextLine().trim());
                animal = new Mammal(species, condition, count, reqs, aggressive, weight);

            } else if (type.equalsIgnoreCase("Reptile")) {
                System.out.print("Is the reptile venomous? (true/false): ");
                boolean venomous = Boolean.parseBoolean(scanner.nextLine().trim());
                animal = new Reptile(species, condition, count, reqs, venomous);

            } else {
                System.out.println("Invalid animal type. Must be Bird, Mammal, or Reptile.");
                return;
            }

            System.out.print("Location: ");
            String location = scanner.nextLine().trim();

            System.out.print("Immediate danger? (true/false): ");
            boolean danger = Boolean.parseBoolean(scanner.nextLine().trim());

            System.out.print("Reporter contact details: ");
            String contact = scanner.nextLine().trim();

            RescueIncident incident = new RescueIncident(animal, location, danger, contact);
            manager.addIncident(incident);
            saveData();

            System.out.println("Incident created! ID: " + incident.getIncidentId() + " | Priority: " + incident.getPriorityLevel() + " (Score: " + incident.getPriorityScore() + ")");

        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered. Please try again.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewIncidents() {
        List<RescueIncident> incidents = manager.getAllIncidents();
        if (incidents.isEmpty()) {
            System.out.println("No incidents found.");
            return;
        }
        System.out.println("\n--- All Incidents ---");
        for (RescueIncident inc : incidents) {
            System.out.println(inc);
        }
    }

    private static void viewTeams() {
        System.out.println("\n--- Rescue Teams ---");
        for (RescueTeam team : manager.getAllTeams()) {
            System.out.println(team);
        }
    }

    private static void assignTeam() {
        try {
            System.out.print("Enter Incident ID (e.g., INC-1000): ");
            String incId = scanner.nextLine().trim();

            System.out.print("Required skills (comma-separated, or press Enter): ");
            String skillStr = scanner.nextLine().trim();
            List<String> skills = skillStr.isEmpty() ? new ArrayList<>() : Arrays.asList(skillStr.split(","));

            System.out.print("Required equipment (comma-separated, or press Enter): ");
            String eqStr = scanner.nextLine().trim();
            List<String> equip = eqStr.isEmpty() ? new ArrayList<>() : Arrays.asList(eqStr.split(","));

            List<RescueTeam> matches = manager.getSuitableTeams(incId, skills, equip);
            if (matches.isEmpty()) {
                System.out.println("No suitable teams available. Incident remains in Pending Assignment.");
                return;
            }

            System.out.println("Available Suitable Teams:");
            for (RescueTeam team : matches) {
                System.out.println(" - " + team);
            }

            System.out.print("Enter Team ID to assign: ");
            String teamId = scanner.nextLine().trim();

            manager.assignTeamToIncident(incId, teamId, skills, equip);
            saveData();
            System.out.println("Team " + teamId + " assigned to " + incId + "!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 5. Update the status of an incident
    private static void updateStatus() {
        try {
            System.out.print("Enter Incident ID: ");
            String incId = scanner.nextLine().trim();

            System.out.print("Enter new status (In Progress / Completed / Cancelled): ");
            String status = scanner.nextLine().trim();

            manager.updateIncidentStatus(incId, status);
            saveData();
            System.out.println("Status updated successfully.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 6. Register a new rescue team
    private static void registerTeam() {
        try {
            System.out.print("Team ID (e.g., TEAM-03): ");
            String teamId = scanner.nextLine().trim();

            System.out.print("Team members (comma-separated): ");
            List<String> members = Arrays.asList(scanner.nextLine().trim().split(","));

            System.out.print("Supported animal types (e.g., Bird,Mammal): ");
            List<String> animals = Arrays.asList(scanner.nextLine().trim().split(","));

            System.out.print("Rescue skills (comma-separated): ");
            List<String> skills = Arrays.asList(scanner.nextLine().trim().split(","));

            System.out.print("Equipment ID: ");
            String eqId = scanner.nextLine().trim();
            System.out.print("Equipment Name: ");
            String eqName = scanner.nextLine().trim();
            List<Equipment> equip = new ArrayList<>();
            equip.add(new Equipment(eqId, eqName, true));

            System.out.print("Max simultaneous incidents: ");
            int maxCap = Integer.parseInt(scanner.nextLine().trim());

            RescueTeam newTeam = new RescueTeam(teamId, members, animals, skills, equip, maxCap);
            manager.addTeam(newTeam);
            saveData();
            System.out.println("Team registered successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid number for capacity.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 8. Demonstrate multithreading by processing two incoming reports at the same time
    private static void runConcurrencyDemo() {
        System.out.println("\nStarting concurrent report threads...");

        RescueIncident report1 = new RescueIncident(
                new Bird("Falcon", "injured", 1, Arrays.asList("Climbing Rope"), false, 8.0),
                "City School Roof", true, "0771112222");

        RescueIncident report2 = new RescueIncident(
                new Reptile("Viper", "trapped", 2, Arrays.asList("Snake Hook"), true),
                "Public Park", true, "0773334444");

        ReportWorker thread1 = new ReportWorker(report1, manager);
        ReportWorker thread2 = new ReportWorker(report2, manager);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }

        saveData();
        System.out.println("Concurrent processing complete.");
    }
}