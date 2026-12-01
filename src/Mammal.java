import java.util.List;

public class Mammal extends Animal{
    private double Weight;
    private boolean isAgressive;

    public Mammal(String species, String condition, int count, List<String> specialRequirements, boolean isAgressive, double Weight) {
        super(species, condition, count, specialRequirements);
        this.Weight = Weight;
        this.isAgressive = isAgressive;
    }

    public boolean isAgressive(){
        return this.isAgressive;
    }

    @Override
    public int calculateRiskFactor(){
        int score=10;
        if(isAgressive){
            score+=20;
        }
        if (Weight>15){
            score+=15;
        }
        return score;
    }
    @Override
    public String getAnimalType(){
        return "Mammal";
    }
}
