import java.util.List;

public class Reptile extends Animal{

    private boolean isVenomous;

    public Reptile(String species, String condition, int count, List<String> specialRequirements, boolean isVenomous){
        super(species, condition, count, specialRequirements);
        this.isVenomous = isVenomous;
    }

    public boolean isVenomous(){
        return this.isVenomous;
    }

    @Override
    public int calculateRiskFactor(){
        int score=10;
        if(isVenomous){
            score+=20;
        }
        return score;
    }
    @Override
    public String getAnimalType(){
        return "Reptile";
    }
    
}
