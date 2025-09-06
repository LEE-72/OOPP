import java.util.Scanner;

public class Medicine {
    // Data fields
    private String name;
    private String manufacturer;
    private String expiryDate;
    private int cost;
    private int count;
    
    public Medicine() {}
    
    public Medicine(String name, String manufacturer, String expiryDate, int cost, int count) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.expiryDate = expiryDate;
        this.cost = cost;
        this.count = count;
    }

    // Method to input new medicine details
    public void newMedicine() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter medicine name: ");
        name = sc.nextLine();

        System.out.print("Enter manufacturer: ");
        manufacturer = sc.nextLine();

        System.out.print("Enter expiry date (dd/mm/yyyy): ");
        expiryDate = sc.nextLine();

        System.out.print("Enter cost: ");
        cost = sc.nextInt();

        System.out.print("Enter number of units: ");
        count = sc.nextInt();
    }

    // Method to display medicine details
    public void findMedicine() {
        System.out.println(name + "   " + manufacturer + "   " + expiryDate + "   " + cost);
    }

    // (Optional) Main method for testing
    public static void main(String[] args) {
        Medicine med = new Medicine();
        med.newMedicine();
        System.out.println("\nMedicine Information:");
        med.findMedicine();
    }
}
