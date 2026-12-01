import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static IncidentManager manager=new IncidentManager();
    private static Scanner scanner=new Scanner(System.in);

    public static void main(String[] args) {
        seedSampleTeams();
        boolean running=true;
        while(running){
            System.out.println("1.Report Incident");
            System.out.println("2.View Incidents");
            System.out.println("3.View Teams");
            System.out.println("4.Match & Assign Team");
            System.out.println("5.Update Incident Status");
            System.out.println("6.Resgister Rescue Team");
            System.out.println("7.Generate a summery report");
            System.out.println("0.Exit");

            int choice=readIntInRange("Select an option (0-7): ",0,7);
        }
    }
}
