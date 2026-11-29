public class RescueIncident {
    private static int idcount=1000;
    private String incidentId;
    private Animal animal;
    private String location;
    private boolean immediateDanger;
    private String reporterContact;
    private int priorityScore;
    private String priorityLevel;
    private String status;
    private RescueTeam assignedTeam;

    public RescueIncident(Animal animal,String location,boolean immediateDanger,String reporterContact){
        this.incidentId="INC-"+idcount++;
        this.animal=animal;
        this.location=location;
        this.immediateDanger=immediateDanger;
        this.reporterContact=reporterContact;
        this.priorityScore=0;
        this.priorityLevel="Unassigned";
        this.status="Pending Assignment";
        this.assignedTeam=null;
    }

    public RescueIncident(String incidentId,Animal animal,String location,boolean immediateDanger,String reporterContact,int priorityScore,String priorityLevel,String status,RescueTeam assignedTeam){
        this.incidentId=incidentId;
        int loadedNum=Integer.parseInt(incidentId.replace("INC-","").trim());
        if(loadedNum>idcount){
            idcount=loadedNum+1;
        }
        this.animal=animal;
        this.location=location;
        this.immediateDanger=immediateDanger;
        this.reporterContact=reporterContact;
        this.priorityScore=priorityScore;
        this.priorityLevel=priorityLevel;
        this.status=status;
        this.assignedTeam=assignedTeam;
    }
    public void assignTeam(RescueTeam team){
        if(team!=null && team.isAvailable()){
            this.assignedTeam=team;
            this.status="Assigned";
            team.increaseWorkload();
        }
    }
    public void updateStatus(String newStatus){
        this.status=newStatus;
        if(newStatus.trim().equalsIgnoreCase("Completed")||newStatus.trim().equalsIgnoreCase("Cancelled")){
            if(this.assignedTeam!=null){
                this.assignedTeam.decreaseWorkload();
            }
        }
    }

    public String getIncidentId() {
        return incidentId;
    }

    public Animal getAnimal() {
        return animal;
    }

    public String getLocation() {
        return location;
    }

    public boolean isImmediateDanger() {
        return immediateDanger;
    }

    public String getReporterContact() {
        return reporterContact;
    }

    public int getPriorityScore() {
        return priorityScore;
    }

    public void setPriorityScore(int priorityScore) {
        this.priorityScore = priorityScore;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public String getStatus() {
        return status;
    }

    public RescueTeam getAssignedTeam() {
        return assignedTeam;
    }

    public String toString(){
        return incidentId+","+location+","+(immediateDanger?"Yes":"No")+","+reporterContact+","+priorityLevel+"("+priorityScore+")"+","+status+","+(assignedTeam!=null?assignedTeam.getTeamId():"None")+","+animal.toString();
    }
}
