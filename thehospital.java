import java.util.Scanner;

class Hospital {

    // Instance variables
    String patientName;
    int age;
    String bloodGroup;
    String treatmentType;
    boolean needBlood;

    double treatmentCharge = 0;
    double bloodCharge = 0;
    double discountAmount = 0;
    double totalBill = 0;

    Scanner sc = new Scanner(System.in);

    // Method 1: Assign patient details
    void patientDetails() {
        System.out.print("Enter patient name: ");
        patientName = sc.nextLine();

        System.out.print("Enter age: ");
        age = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Enter blood group (O+, O-, A+, A-, B+, B-, AB+, AB-): ");
        bloodGroup = sc.nextLine();
    }

    // Method 2: Display patient details
    void showPatient() {
        System.out.println("\n--- Patient Details ---");
        System.out.println("Name        : " + patientName);
        System.out.println("Age         : " + age);
        System.out.println("Blood Group : " + bloodGroup);
    }

    // Method 3: Blood requirement and charge calculation
    void bloodNeed() {
        System.out.print("Does patient need blood? (yes/no): ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            needBlood = true;

            // Blood charges for all blood groups
            if (bloodGroup.equalsIgnoreCase("O+"))
                bloodCharge = 2000;
            else if (bloodGroup.equalsIgnoreCase("O-"))
                bloodCharge = 2500;
            else if (bloodGroup.equalsIgnoreCase("A+"))
                bloodCharge = 1800;
            else if (bloodGroup.equalsIgnoreCase("A-"))
                bloodCharge = 2300;
            else if (bloodGroup.equalsIgnoreCase("B+"))
                bloodCharge = 1700;
            else if (bloodGroup.equalsIgnoreCase("B-"))
                bloodCharge = 2200;
            else if (bloodGroup.equalsIgnoreCase("AB+"))
                bloodCharge = 2100;
            else if (bloodGroup.equalsIgnoreCase("AB-"))
                bloodCharge = 2600;
            else
                bloodCharge = 0;   // Invalid blood group
        }
    }

    // Method 4: Treatment type and charges
    void treatment() {
        System.out.print("Enter treatment type (general / surgery / icu): ");
        treatmentType = sc.nextLine();

        if (treatmentType.equalsIgnoreCase("general"))
            treatmentCharge = 3000;
        else if (treatmentType.equalsIgnoreCase("surgery"))
            treatmentCharge = 10000;
        else if (treatmentType.equalsIgnoreCase("icu"))
            treatmentCharge = 15000;
        else
            treatmentCharge = 0;
    }

    // Method 5: Discount calculation based on age
    void discount() {
        if (age >= 60) {
            discountAmount = 0.10 * (treatmentCharge + bloodCharge);
        }
    }

    // Method 6: Final bill calculation
    void showBill() {
        totalBill = treatmentCharge + bloodCharge - discountAmount;

        System.out.println("\n--- Hospital Bill ---");
        System.out.println("Treatment Charge : Rs." + treatmentCharge);
        System.out.println("Blood Charge     : Rs." + bloodCharge);
        System.out.println("Discount         : Rs." + discountAmount);
        System.out.println("Total Bill       : Rs." + totalBill);
    }
}

// Main class
public class thehospital{
    public static void main(String[] args) {

        Hospital h = new Hospital();

        h.patientDetails();
        h.showPatient();
        h.bloodNeed();
        h.treatment();
        h.discount();
        h.showBill();
    }
}
