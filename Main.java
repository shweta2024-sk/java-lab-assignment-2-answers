package LabAssignment2;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee() {
        id = 0;
        name = "";
        salary = 0.0;
    }

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        id = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    private double bonus;

    void accept() {
        super.accept();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bonus: ");
        bonus = sc.nextDouble();
    }

    void display() {
        super.display();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + (salary + bonus));
    }

    double getTotalSalary() {
        return salary + bonus;
    }
}

public class Main {
    public static void main(String[] args) k{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of managers: ");
        int n = sc.nextInt();

        Manager[] managers = new Manager[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Manager " + (i + 1));
            managers[i] = new Manager();
            managers[i].accept();
        }

        double maxSalary = 0;
        int maxIndex = 0;
        for (int i = 0; i < n; i++) {
            double total = managers[i].getTotalSalary();
            if (total > maxSalary) {
                maxSalary = total;
                maxIndex = i;
            }
        }

        System.out.println("\nManager with highest total salary:");
        managers[maxIndex].display();
    }
}
