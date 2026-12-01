public class PriorityCalculator {
    public void calculatePriority(RescueIncident incident) {
        if (incident == null) {
            return;
        }
        int score = 0;
        score += incident.getAnimal().calculateRiskFactor();

        String cond = incident.getAnimal().getCondition().trim().toLowerCase();
        if (cond.equals("injured")) {
            score += 20;
        } else if (cond.equals("trapped")) {
            score += 15;
        } else if (cond.equals("abandoned")) {
            score += 10;
        }

        if (incident.getAnimal().getCount() > 1) {
            score += incident.getAnimal().getCount() * 2;
        }

        if (incident.isImmediateDanger()) {
            score += 40;
        }

        String loc = incident.getLocation().trim().toLowerCase();
        if (loc.contains("school") || loc.contains("hospital") || loc.contains("public")) {
            score += 20;
        } else if (loc.contains("residence") || loc.contains("private") || loc.contains("commercial")) {
            score += 15;
        }

        incident.setPriorityScore(score);
        if (score >= 80) {
            incident.setPriorityLevel("Critical");
        } else if (score >= 50) {
            incident.setPriorityLevel("High");
        } else if (score >= 25) {
            incident.setPriorityLevel("Medium");
        } else {
            incident.setPriorityLevel("Low");
        }
    }
}