import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays of objects
        
//        Doctor[] doctors = new Doctor[25];
//        Patient[] patients = new Patient[100];
        Lab[] labs = new Lab[20];
        Facility[] facilities = new Facility[20];
        Medicine[] medicines = new Medicine[100];
//        Staff[] staffs = new Staff[100];

        // Initialize sample data (at least 3 each)
        
//        doctors[0] = new Doctor("Dr. Ali", "Cardiology", "10 years");
//        doctors[1] = new Doctor("Dr. Lee", "Neurology", "8 years");
//        doctors[2] = new Doctor("Dr. Kumar", "Orthopedics", "12 years");

//        patients[0] = new Patient("John", 30, "Fever");
//        patients[1] = new Patient("Mary", 45, "Diabetes");
//        patients[2] = new Patient("Ali", 22, "Injury");

        labs[0] = new Lab("X-Ray", 200);
        labs[1] = new Lab("Blood Test", 50);
        labs[2] = new Lab("MRI", 1000);

        facilities[0] = new Facility("Emergency");
        facilities[1] = new Facility("ICU");
        facilities[2] = new Facility("General Ward");

        medicines[0] = new Medicine("Paracetamol", "PharmaCo", "12/2026", 5, 100);
        medicines[1] = new Medicine("Insulin", "MediLife", "06/2027", 50, 20);
        medicines[2] = new Medicine("Amoxicillin", "HealthCare", "08/2025", 15, 60);

//        staffs[0] = new Staff("Nurse Amy", "Nurse", 3000);
//        staffs[1] = new Staff("David", "Technician", 2500);
//        staffs[2] = new Staff("Sophia", "Receptionist", 2000);

        int choice;
        do {
            // Menu
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. List Doctors");
            System.out.println("2. List Patients");
            System.out.println("3. List Labs");
            System.out.println("4. List Facilities");
            System.out.println("5. List Medicines");
            System.out.println("6. List Staff");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
//                case 1:
//                    System.out.println("\n--- Doctors ---");
//                    for (Doctor d : doctors) {
//                        if (d != null) d.showDoctor();
//                    }
//                    break;
//                case 2:
//                    System.out.println("\n--- Patients ---");
//                    for (Patient p : patients) {
//                        if (p != null) p.showPatient();
//                    }
//                    break;
            //case 3
                case 1:
                	int labChoice;
                    do {
                        System.out.println("\n--- Labs Menu ---");
                        System.out.println("1. Show Labs");
                        System.out.println("2. Add New Lab");
                        System.out.println("0. Back");
                        System.out.print("Enter choice: ");
                        labChoice = sc.nextInt();
                        sc.nextLine();

                        switch (labChoice) {
                            case 1:
                                System.out.println("\n--- Lab List ---");
                                for (Lab lab : labs) {
                                    if (lab != null) {
                                        lab.labList();
                                    }
                                }
                                break;
                            case 2:
                                System.out.println("\n--- Add New Lab ---");
                                Lab newLab = new Lab();
                                newLab.newLab();
                                for (int i = 0; i < labs.length; i++) {
                                    if (labs[i] == null) {
                                        labs[i] = newLab;
                                        break;
                                    }
                                }
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                    } while (labChoice != 0);
                    break;
                    
              //case 4
                case 2:
                	int facChoice;
                    do {
                        System.out.println("\n--- Facilities Menu ---");
                        System.out.println("1. Show Facilities");
                        System.out.println("2. Add New Facility");
                        System.out.println("0. Back");
                        System.out.print("Enter choice: ");
                        facChoice = sc.nextInt();
                        sc.nextLine();

                        switch (facChoice) {
                            case 1:
                                System.out.println("\n--- Facility List ---");
                                for (Facility fac : facilities) {
                                    if (fac != null) {
                                        fac.showFacility();
                                    }
                                }
                                break;
                            case 2:
                                System.out.println("\n--- Add New Facility ---");
                                Facility newFac = new Facility();
                                newFac.newFacility();
                                for (int i = 0; i < facilities.length; i++) {
                                    if (facilities[i] == null) {
                                        facilities[i] = newFac;
                                        break;
                                    }
                                }
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                    } while (facChoice != 0);
                    break;
                    
              //case 5
                case 3:
                	int medChoice;
                    do {
                        System.out.println("\n--- Medicines Menu ---");
                        System.out.println("1. Show Medicines");
                        System.out.println("2. Add New Medicine");
                        System.out.println("0. Back");
                        System.out.print("Enter choice: ");
                        medChoice = sc.nextInt();
                        sc.nextLine();

                        switch (medChoice) {
                            case 1:
                                System.out.println("\n--- Medicine List ---");
                                for (Medicine med : medicines) {
                                    if (med != null) {
                                        med.findMedicine();
                                    }
                                }
                                break;
                            case 2:
                                System.out.println("\n--- Add New Medicine ---");
                                Medicine newMed = new Medicine();
                                newMed.newMedicine();
                                for (int i = 0; i < medicines.length; i++) {
                                    if (medicines[i] == null) {
                                        medicines[i] = newMed;
                                        break;
                                    }
                                }
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                    } while (medChoice != 0);
                    break;

//                case 6:
//                    System.out.println("\n--- Staff ---");
//                    for (Staff s : staffs) {
//                        if (s != null) s.showStaff();
//                    }
//                    break;
                    
                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}

