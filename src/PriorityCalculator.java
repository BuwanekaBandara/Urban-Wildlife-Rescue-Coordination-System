public class PriorityCalculator {
    public void calculatePriority(RescueIncident incident){
        if (incident==null){
            return;
        }
        int score=0;
        score+=incident.getAnimal().calculateRiskFactor();
        if (incident.isImmediateDanger()){
            score+=40;
        }
        String loc=incident.getLocation().trim().trim().toLowerCase();
        if(loc.contains("school")||loc.contains("hospital")||loc.contains("public")){
            score+=20;
        }
        if(loc.contains("residence")||loc.contains("private")||(loc.contains("commercial"))){
            score+=15;
        }
        incident.setPriorityScore(score);
        if(score>=80){
            incident.setPriorityLevel("Critical");
        }
        if(score>=50){
            incident.setPriorityLevel("High");
        }else
        if(score>=25){
            incident.setPriorityLevel("Medium");
        }else{
            incident.setPriorityLevel("Low");
        }
    }
}
