import java.util.Scanner;

public class Lab {
    // Data fields
    private String lab;
    private int cost;

    public Lab() {}
    
    public Lab(String lab, int cost) {
        this.lab = lab;
        this.cost = cost;
    }
    
    // Method to input new lab details
    public void newLab() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter lab facility: ");
        lab = sc.nextLine();

        System.out.print("Enter cost: ");
        cost = sc.nextInt();
    }

    // Method to display lab details
    public void labList() {
        System.out.println(lab + "   " + cost);
    }

    // (Optional) Main method for testing
    public static void main(String[] args) {
        Lab l = new Lab();
        l.newLab();
        System.out.println("\nLab Information:");
        l.labList();
    }
}

