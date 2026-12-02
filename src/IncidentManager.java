import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class IncidentManager {
    private List<RescueIncident> incidents;
    private List<RescueTeam> teams;
    private PriorityCalculator priorityCalculator;
    private TeamMatcher teamMatcher;

    public IncidentManager() {
        this.incidents = new ArrayList<>();
        this.teams = new ArrayList<>();
        this.priorityCalculator = new PriorityCalculator();
        this.teamMatcher = new TeamMatcher();
    }

    // 'synchronized' prevents thread clashes when multiple reports arrive at once
    public synchronized void addIncident(RescueIncident incident) {
        if (incident == null || incident.getLocation().trim().isEmpty()) {
            throw new IllegalArgumentException("Incident and location cannot be empty.");
        }
        if (findIncidentById(incident.getIncidentId()) != null) {
            throw new IllegalArgumentException("Duplicate Incident ID: " + incident.getIncidentId());
        }
        this.priorityCalculator.calculatePriority(incident);
        this.incidents.add(incident);
    }

    public void addTeam(RescueTeam team) {
        if (team == null || team.getTeamId().trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid team information.");
        }
        if (findTeamById(team.getTeamId()) != null) {
            throw new IllegalArgumentException("Duplicate Team ID: " + team.getTeamId());
        }
        this.teams.add(team);
    }

    public RescueIncident findIncidentById(String incId) {
        if (incId == null) {
            return null;
        }
        for (RescueIncident inc : incidents) {
            if (inc.getIncidentId().equalsIgnoreCase(incId.trim())) {
                return inc;
            }
        }
        return null;
    }

    public RescueTeam findTeamById(String teamId) {
        if (teamId == null) {
            return null;
        }
        for (RescueTeam team : teams) {
            if (team.getTeamId().equalsIgnoreCase(teamId.trim())) {
                return team;
            }
        }
        return null;
    }

    public List<RescueTeam> getSuitableTeams(String incidentId, List<String> requiredSkills, List<String> requiredEquipment) {
        RescueIncident incident = findIncidentById(incidentId);
        if (incident == null) {
            throw new IllegalArgumentException("Incident not found.");
        }
        return this.teamMatcher.findSuitableTeams(incident, this.teams, requiredSkills, requiredEquipment);
    }

    public boolean assignTeamToIncident(String incidentId, String teamId, List<String> requiredSkills, List<String> requiredEquipment) {
        RescueIncident incident = findIncidentById(incidentId);
        RescueTeam team = findTeamById(teamId);

        if (incident == null || team == null) {
            throw new IllegalArgumentException("Incident or Team ID not found.");
        }
        if (!incident.getStatus().equalsIgnoreCase("Pending Assignment")) {
            throw new IllegalStateException("Incident is already " + incident.getStatus() + ".");
        }
        if (!team.isAvailable()) {
            throw new IllegalStateException("Team is not available.");
        }
        if (!team.canHandleAnimal(incident.getAnimal().getAnimalType())
                || !team.hasRequiredSkill(requiredSkills)
                || !team.hadRequiredEquipment(requiredEquipment)) {
            throw new IllegalArgumentException("Team does not meet the rescue requirements.");
        }

        incident.assignTeam(team);
        return true;
    }

    public boolean updateIncidentStatus(String incidentId, String newStatus) {
        RescueIncident incident = findIncidentById(incidentId);
        if (incident == null || newStatus == null || newStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid incident ID or status.");
        }
        incident.updateStatus(newStatus.trim());
        return true;
    }

    // Returns incidents sorted from highest priority score to lowest
    public List<RescueIncident> getAllIncidents() {
        List<RescueIncident> list = new ArrayList<>(this.incidents);
        Collections.sort(list, new Comparator<RescueIncident>() {
            @Override
            public int compare(RescueIncident a, RescueIncident b) {
                return Integer.compare(b.getPriorityScore(), a.getPriorityScore());
            }
        });
        return list;
    }

    public List<RescueTeam> getAllTeams() {
        return new ArrayList<>(this.teams);
    }
}