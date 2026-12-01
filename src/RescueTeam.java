import java.util.List;

public class RescueTeam {
    private String teamId;
    private List<String> members;
    private List<String> supportedAnimals;
    private List<String> skills;
    private List<Equipment> equipment;
    private String status;
    private int maxCapacity;
    private int currentWorkload;

    public RescueTeam(String teamId, List<String> members, List<String> supportedAnimals, List<String> skills, List<Equipment> equipment, int maxCapacity) {
        this.teamId = teamId;
        this.members = members;
        this.supportedAnimals = supportedAnimals;
        this.skills = skills;
        this.equipment = equipment;
        this.status = "Available";
        this.maxCapacity = maxCapacity;
        this.currentWorkload = 0;
    }

    public boolean isAvailable() {
        if (this.status.equalsIgnoreCase("available") && (this.currentWorkload < this.maxCapacity)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean canHandleAnimal(String animalType) {
        if (animalType == null || animalType.isBlank()) {
            return false;
        } else {
            for (String animal : this.supportedAnimals) {
                if (animal.trim().equalsIgnoreCase(animalType.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasRequiredSkill(List<String> requiredSkills) {
        if (requiredSkills == null || requiredSkills.isEmpty()) {
            return true;
        }
        for (String req : requiredSkills) {
            if (req.trim().isEmpty()) {
                continue;
            }
            boolean found = false;
            for (String skill : this.skills) {
                if (skill.trim().equalsIgnoreCase(req.trim())) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    public boolean hadRequiredEquipment(List<String> requiredEquipment) {
        if (requiredEquipment == null || requiredEquipment.isEmpty()) {
            return true;
        }
        for (String req : requiredEquipment) {
            if (req.trim().isEmpty()) {
                continue;
            }
            boolean foundOperational = false;
            for (Equipment eq : equipment) {
                if (eq.getName().trim().equalsIgnoreCase(req.trim()) && eq.isOperational()) {
                    foundOperational = true;
                    break;
                }
            }
            if (!foundOperational) {
                return false;
            }
        }
        return true;
    }

    public void increaseWorkload() {
        this.currentWorkload++;
        if (this.currentWorkload >= this.maxCapacity) {
            this.status = "Assigned";
        }
    }

    public void decreaseWorkload() {
        if (this.currentWorkload > 0) {
            this.currentWorkload--;
        }
        if (this.currentWorkload < this.maxCapacity && this.status.equalsIgnoreCase("Assigned")) {
            this.status = "Available";
        }
    }

    public String getTeamId() {
        return teamId;
    }

    public List<String> getMembers() {
        return members;
    }

    public List<String> getSupportedAnimals() {
        return supportedAnimals;
    }

    public List<String> getSkills() {
        return skills;
    }

    public List<Equipment> getEquipment() {
        return equipment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public int getCurrentWorkload() {
        return currentWorkload;
    }

    public void setCurrentWorkload(int currentWorkload) {
        this.currentWorkload = currentWorkload;
    }

    @Override
    public String toString() {
        return teamId + "," + status + "," + currentWorkload + " out of " + maxCapacity + " assigned," + supportedAnimals + "," + skills + "," + equipment;
    }
}