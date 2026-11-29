public class Equipment {
    private String equipmentId;
    private String name;
    private boolean operational;

    public Equipment(String equipmentId, String name, boolean operational) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.operational = operational;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isOperational() {
        return operational;
    }

    public void setOperational(boolean operational) {
        this.operational = operational;
    }

    @Override
    public String toString(){
        return equipmentId+","+name+","+(operational?"Operational":"Out of Service");
    }
}
