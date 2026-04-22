class EmployeeBonus {

    public static double[][] generateEmployeeData() {

        double[][] employees = new double[10][2];

        for (int i = 0; i < 10; i++) {

            employees[i][0] = (int)(Math.random() * 90000) + 10000;

            employees[i][1] = (int)(Math.random() * 10) + 1;
        }

        return employees;
    }

    public static double[][] calculateBonus(double[][] employees) {

        double[][] result = new double[10][2];

        for (int i = 0; i < 10; i++) {

            double salary = employees[i][0];

            double years = employees[i][1];

            double bonus;

            if (years > 5) {
                bonus = salary * 0.05;
            }
            else {
                bonus = salary * 0.02;
            }

            double newSalary = salary + bonus;

            result[i][0] = newSalary;

            result[i][1] = bonus;
        }

        return result;
    }

    public static void displaySalary(
            double[][] employees, double[][] result) {

        double oldSalarySum = 0;

        double newSalarySum = 0;

        double totalBonus = 0;

        System.out.println("\nEmployee Salary Details");

        System.out.println("Employee\tOld Salary\tYears\tNew Salary\tBonus");

        for (int i = 0; i < 10; i++) {

            System.out.println(
                    (i + 1) + "\t\t" +
                    employees[i][0] + "\t" +
                    employees[i][1] + "\t" +
                    result[i][0] + "\t" +
                    result[i][1]
            );

            oldSalarySum += employees[i][0];

            newSalarySum += result[i][0];

            totalBonus += result[i][1];
        }

        System.out.println("\nTotal Old Salary: " + oldSalarySum);

        System.out.println("Total New Salary: " + newSalarySum);

        System.out.println("Total Bonus Amount: " + totalBonus);
    }

    public static void main(String[] args) {

        double[][] employees = generateEmployeeData();

        double[][] result = calculateBonus(employees);

        displaySalary(employees, result);
    }
}