import java.util.ArrayList;
import java.util.List;

public class IncidentManager {
    private List<RescueIncident> incidents;
    private List<RescueTeam> teams;
    private PriorityCalculator priorityCalculator;
    private TeamMatcher teamMatcher;

    public IncidentManager() {
        this.incidents = new ArrayList<RescueIncident>();
        this.teams = new ArrayList<RescueTeam>();
        this.priorityCalculator = new PriorityCalculator();
        this.teamMatcher = new TeamMatcher();
    }

    public void addIncident(RescueIncident incident){
        if(incident==null){
            return;
        }
        this.priorityCalculator.calculatePriority(incident);
        this.incidents.add(incident);
    }
    public void addTeam(RescueTeam team){
        if(team==null){
            return;
        }
        this.teams.add(team);
    }
    public RescueIncident findIncidentById(String incId){
        if(incId==null){
            return null;
        }
        for(RescueIncident inc: incidents){
            if (inc.getIncidentId().equalsIgnoreCase(incId.trim())){
                return inc;
            }
        }
        return null;
    }
    public RescueTeam findTeamById(String teamId){
        if(teamId==null){
            return null;
        }
        for(RescueTeam team: teams){
            if(team.getTeamId().equalsIgnoreCase(teamId.trim())){
                return team;
            }
        }
        return null;
    }
    public List<RescueTeam> getSuitableTeams(String incidentId,List<String> requiredSkills,List<String> requiredEquipment){
        RescueIncident incident = findIncidentById(incidentId);
        if(incident == null){
            return new ArrayList<>();
        }
        return this.teamMatcher.findSuitableTeams(incident,this.teams,requiredSkills,requiredEquipment);
    }
    public boolean assignTeamToIncident(String incidentId,String teamId){
        RescueIncident incident = findIncidentById(incidentId);
        RescueTeam team = findTeamById(teamId);
        if(incident==null || team==null || !team.isAvailable() || incident.getStatus()!="Available"){
            return false;
        }
        incident.assignTeam(team);
        return true;
    }
    public boolean updateIncidentStatus(String incidentId,String newStatus){
        RescueIncident incident = findIncidentById(incidentId);
        if(incident == null || newStatus == null || newStatus.trim().isEmpty()){
            return false;
        }
        incident.updateStatus(newStatus.trim());
        return true;
    }
    public List<RescueIncident> getAllIncidents(){
        return new ArrayList<>(this.incidents);
    }
    public List<RescueTeam> getAllTeams(){
        return new ArrayList<>(this.teams);
    }
}
