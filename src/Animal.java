import java.util.List;

public abstract class Animal {
    private String species;
    private String condition;
    private int count;
    private List<String> specialRequirements;

    public  Animal(String species, String condition, int count, List<String> specialRequirements) {
        this.species=species;
        this.condition=condition;
        this.count=count;
        this.specialRequirements=specialRequirements;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public List<String> getSpecialRequirements() {
        return specialRequirements;
    }

    public void setSpecialRequirements(List<String> specialRequirements) {
        this.specialRequirements = specialRequirements;
    }

    public abstract int calculateRiskFactor();
    public abstract String getAnimalType();

    @Override
    public String toString(){
        return species+","+condition+","+count+","+specialRequirements;
    }
}
