import java.util.Scanner;

public class Facility {
    // Data field
    private String facility;
    
    public Facility() {}
    
    public Facility(String facility) {
        this.facility = facility;
    }

    // Method to input new facility
    public void newFacility() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter facility: ");
        facility = sc.nextLine();
    }

    // Method to display facility details
    public void showFacility() {
        System.out.println(facility);
    }

    // (Optional) Main method for testing
    public static void main(String[] args) {
        Facility f = new Facility();
        f.newFacility();
        System.out.println("\nFacility Information:");
        f.showFacility();
    }
}
