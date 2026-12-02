import java.util.ArrayList;
import java.util.List;

public class ReportWorker extends Thread {
    private RescueIncident incident;
    private IncidentManager manager;

    public ReportWorker(RescueIncident incident, IncidentManager manager) {
        this.incident = incident;
        this.manager = manager;
    }

    @Override
    public void run() {
        try {
            manager.addIncident(incident);
            System.out.println("[" + getName() + "] Added " + incident.getIncidentId()
                    + " | Priority: " + incident.getPriorityLevel() + " (" + incident.getPriorityScore() + ")");

            List<RescueTeam> teams = manager.getSuitableTeams(
                    incident.getIncidentId(), new ArrayList<>(), incident.getAnimal().getSpecialRequirements());

            if (teams.isEmpty()) {
                System.out.println("[" + getName() + "] No available team for " + incident.getIncidentId());
            } else {
                System.out.println("[" + getName() + "] Found suitable team for "
                        + incident.getIncidentId() + ": " + teams.get(0).getTeamId());
            }
        } catch (Exception e) {
            System.out.println("[" + getName() + "] Error: " + e.getMessage());
        }
    }
}