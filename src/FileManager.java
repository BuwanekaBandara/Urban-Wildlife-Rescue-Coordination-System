import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileManager {
    private static final String TEAMS_FILE = "teams.csv";
    private static final String INCIDENTS_FILE = "incidents.csv";
    private static final String REPORTS_FILE = "reports.txt";

    public void saveTeams(List<RescueTeam> teams) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TEAMS_FILE))) {
            for (RescueTeam team : teams) {
                String membersCol = String.join(";", team.getMembers());
                String skillsCol = String.join(";", team.getSkills());
                String animalsCol = String.join(";", team.getSupportedAnimals());
                List<String> equipStrings = new ArrayList<>();
                for (Equipment eq : team.getEquipment()) {
                    equipStrings.add(eq.getEquipmentId() + ":" + eq.getName() + ":" + eq.isOperational());
                }
                String equipmentCol = String.join(";", equipStrings);
                String row = team.getTeamId() + "," + membersCol + "," + skillsCol + "," + animalsCol + "," + equipmentCol + "," + team.getMaxCapacity() + "," + team.getCurrentWorkload() + "," + team.getStatus();
                writer.write(row);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving teams: " + e.getMessage());
        }
    }

    public List<RescueTeam> loadTeams() {
        List<RescueTeam> teams = new ArrayList<>();
        File file = new File(TEAMS_FILE);
        if (!file.exists()) {
            return teams;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] cols = line.split(",", -1);
                if (cols.length < 8) {
                    throw new IllegalArgumentException("Invalid CSV data in teams.csv");
                }
                List<String> members = cols[1].isEmpty() ? new ArrayList<>() : new ArrayList<>(Arrays.asList(cols[1].split(";")));
                List<String> skills = cols[2].isEmpty() ? new ArrayList<>() : new ArrayList<>(Arrays.asList(cols[2].split(";")));
                List<String> animals = cols[3].isEmpty() ? new ArrayList<>() : new ArrayList<>(Arrays.asList(cols[3].split(";")));
                List<Equipment> equipList = new ArrayList<>();
                if (!cols[4].isEmpty()) {
                    String[] items = cols[4].split(";");
                    for (String item : items) {
                        String[] parts = item.split(":");
                        if (parts.length == 3) {
                            equipList.add(new Equipment(parts[0], parts[1], Boolean.parseBoolean(parts[2])));
                        }
                    }
                }
                int maxCapacity = Integer.parseInt(cols[5]);
                int currentWorkload = Integer.parseInt(cols[6]);
                String status = cols[7];
                RescueTeam team = new RescueTeam(cols[0], members, animals, skills, equipList, maxCapacity);
                team.setCurrentWorkload(currentWorkload);
                team.setStatus(status);
                teams.add(team);
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading teams: " + e.getMessage());
        }
        return teams;
    }

    public void saveIncidents(List<RescueIncident> incidents) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(INCIDENTS_FILE))) {
            for (RescueIncident inc : incidents) {
                String type = "";
                String specialFlag = "";
                Animal animal = inc.getAnimal();

                if (animal instanceof Bird) {
                    type = "Bird";
                    specialFlag = String.valueOf(((Bird) animal).isCanFly());
                } else if (animal instanceof Reptile) {
                    type = "Reptile";
                    specialFlag = String.valueOf(((Reptile) animal).isVenomous());
                } else if (animal instanceof Mammal) {
                    type = "Mammal";
                    specialFlag = String.valueOf(((Mammal) animal).isAgressive());
                }
                String safeInjury = animal.getCondition().replace(",", ";");
                String safeLocation = inc.getLocation().replace(",", ";");
                String reqsCol = (animal.getSpecialRequirements() != null) ? String.join(";", animal.getSpecialRequirements()) : "";
                String teamId = (inc.getAssignedTeam() != null) ? inc.getAssignedTeam().getTeamId() : "NONE";

                String row = inc.getIncidentId() + "," + type + "," + animal.getSpecies() + ","
                        + safeInjury + "," + animal.getCount() + "," + specialFlag + "," + safeLocation + ","
                        + inc.isImmediateDanger() + "," + inc.getReporterContact() + ","
                        + inc.getPriorityScore() + "," + inc.getPriorityLevel() + ","
                        + inc.getStatus() + "," + teamId + "," + reqsCol;

                writer.write(row);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving incidents: " + e.getMessage());
        }
    }

    public List<RescueIncident> loadIncidents(IncidentManager manager) {
        List<RescueIncident> incidents = new ArrayList<>();
        File file = new File(INCIDENTS_FILE);
        if (!file.exists()) {
            return incidents;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] cols = line.split(",", -1);
                if (cols.length < 13) {
                    throw new IllegalArgumentException("Invalid CSV data in incidents.csv");
                }
                String incId = cols[0];
                String type = cols[1];
                String species = cols[2];
                String condition = cols[3];
                int count = Integer.parseInt(cols[4]);
                boolean flag = Boolean.parseBoolean(cols[5]);
                String location = cols[6];
                boolean danger = Boolean.parseBoolean(cols[7]);
                String contact = cols[8];
                int score = Integer.parseInt(cols[9]);
                String level = cols[10];
                String status = cols[11];
                String teamId = cols[12];
                List<String> reqs = (cols.length > 13 && !cols[13].isEmpty())
                        ? new ArrayList<>(Arrays.asList(cols[13].split(";"))) : new ArrayList<>();

                Animal animal = null;
                if (type.equalsIgnoreCase("Bird")) {
                    animal = new Bird(species, condition, count, reqs, flag, 0.0);
                } else if (type.equalsIgnoreCase("Reptile")) {
                    animal = new Reptile(species, condition, count, reqs, flag);
                } else if (type.equalsIgnoreCase("Mammal")) {
                    animal = new Mammal(species, condition, count, reqs, flag, 0.0);
                } else {
                    throw new IllegalArgumentException("Invalid animal type in CSV: " + type);
                }

                RescueTeam assignedTeam = teamId.equals("NONE") ? null : manager.findTeamById(teamId);
                RescueIncident inc = new RescueIncident(incId, animal, location, danger, contact, score, level, status, assignedTeam);
                incidents.add(inc);
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading incidents: " + e.getMessage());
        }
        return incidents;
    }

    public void generateReport(List<RescueIncident> incidents) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(REPORTS_FILE))) {
            writer.write("URBAN WILDLIFE RESCUE REPORT");
            writer.newLine();
            writer.write("============================");
            writer.newLine();

            int pending = 0;
            int completed = 0;
            for (RescueIncident inc : incidents) {
                if (inc.getStatus().equalsIgnoreCase("Completed")) {
                    completed++;
                } else {
                    pending++;
                }
            }
            writer.write("Completed Incidents: " + completed + " | Pending/Active Incidents: " + pending);
            writer.newLine();
            writer.write("----------------------------");
            writer.newLine();

            for (RescueIncident inc : incidents) {
                writer.write(inc.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }
}