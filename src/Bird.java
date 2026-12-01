import java.util.List;

public class Bird extends Animal{
    private boolean canFly;
    private double rescueHeight;

    public Bird(String species, String condition, int count, List<String> specialRequirements,boolean canFly, double rescueHeight) {
        super(species,condition,count,specialRequirements);
        this.canFly=canFly;
        this.rescueHeight=rescueHeight;
    }

    public boolean isCanFly(){
        return this.canFly;
    }

    @Override
    public int calculateRiskFactor(){
        int score=10;
        if(!canFly){
            score+=10;
        }
        if (rescueHeight>5){
            score+=5;
        }
        return score;
    }
    @Override
    public String getAnimalType(){
        return "Bird";
    }
}
