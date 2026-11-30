import java.util.ArrayList;
import java.util.List;

public class TeamMatcher {
    public List<RescueTeam>findSuitableTeams(RescueIncident incident,List<RescueTeam> allTeams,List<String> requiredSkills,List<String> requiredEquipment){
        List<RescueTeam> suitableTeams=new ArrayList<>();
        if (incident==null||allTeams==null){
            return suitableTeams;
        }
        String animalType=incident.getAnimal().getAnimalType();
        for(RescueTeam Res:allTeams){
            if(Res.isAvailable()
            && Res.canHandleAnimal(animalType)
            && Res.hasRequiredSkill(requiredSkills)
            && Res.hadRequiredEquipment(requiredEquipment)){
                suitableTeams.add(Res);
            }
        }
        return suitableTeams;
    }
}
