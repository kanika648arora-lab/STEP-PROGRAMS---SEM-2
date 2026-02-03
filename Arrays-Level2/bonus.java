import java.util.Scanner;

class ZaraEmployeeBonusPayout {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalEmployees = 10;
        double[] salaries = new double[totalEmployees];
        double[] yearsOfService = new double[totalEmployees];
        double[] bonuses = new double[totalEmployees];
        double[] newSalaries = new double[totalEmployees];

        // Input loop with validation
        for (int i = 0; i < totalEmployees; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            System.out.print("Enter salary: ");
            double salary = input.nextDouble();
            System.out.print("Enter years of service: ");
            double service = input.nextDouble();

            if (salary <= 0 || service < 0) {
                System.out.println("Invalid salary or years of service. Re-enter details for this employee.");
                i--; // Decrement counter to re-enter
                continue;
            }

            salaries[i] = salary;
            yearsOfService[i] = service;
        }

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Calculate bonus and salaries
        for (int i = 0; i < totalEmployees; i++) {
            double bonusRate = (yearsOfService[i] > 5) ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * bonusRate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        // Display summary
        System.out.println("\n--- Zara Payroll Summary ---");
        System.out.println("Total Old Salary Payout: INR " + totalOldSalary);
        System.out.println("Total Bonus Payout: INR " + totalBonus);
        System.out.println("Total New Salary Payout: INR " + totalNewSalary);

        input.close();
    }
}