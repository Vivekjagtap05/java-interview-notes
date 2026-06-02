package em;


import java.util.Scanner;

public class emp {
    int empCode;
    String empName;
    double basicSalary;
    double bonus;
    double netSalary;

    
    emp(int empCode, String empName, double basicSalary) {
        this.empCode = empCode;
        this.empName = empName;
        this.basicSalary = basicSalary;
    }

 
    void calculateSalary() {
    	
    }
     
    void displayPayroll() {
        System.out.println("\n----- Payroll Details -----");
        System.out.println("Employee Code : " + empCode);
        System.out.println("Employee Name : " + empName);
        System.out.println("Basic Salary  : " + basicSalary);
    
    }

public class payroll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Code: ");
        int code = sc.nextInt();
        sc.nextLine();  

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        emp emp = new emp(code, name, salary);
        emp.calculateSalary();
        emp.displayPayroll();

        sc.close();
    }
}
}
