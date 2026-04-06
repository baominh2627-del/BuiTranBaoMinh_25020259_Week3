import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateBonus() {
        return this.baseSalary * 0.10; 
    }

    @Override
    public String toString() {
        return this.name + " - Bonus: " + calculateBonus();
    }
}

class Developer extends Employee {
    private int overtimeHours; // SO gio lam them

    public Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    public double calculateBonus() {
        return super.calculateBonus() + (this.overtimeHours * 200000);
    }
}

class Tester extends Employee {
    private int bugsFound;

    public Tester(String name, double baseSalary, int bugsFound) {
        super(name, baseSalary);
        this.bugsFound = bugsFound;
    }

    @Override // Tien thuong
    public double calculateBonus() {
        return super.calculateBonus() + (this.bugsFound * 50000);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("INPUT: ");
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<Employee> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String type = parts[0];
            String name = parts[1];
            double baseSalary = Double.parseDouble(parts[2]);

            if (type.equals("E")) {
                list.add(new Employee(name, baseSalary));
            } else if (type.equals("D")) {
                int overtime = Integer.parseInt(parts[3]);
                list.add(new Developer(name, baseSalary, overtime));
            } else if (type.equals("T")) {
                int bugs = Integer.parseInt(parts[3]);
                list.add(new Tester(name, baseSalary, bugs));
            }
        }

        System.out.println("OUTPUT: ");
        for (Employee emp : list) {
            System.out.println(emp.toString());
            
            if (emp instanceof Developer) {
                System.out.println("Tang khoa hoc AWS");
            } else if (emp instanceof Tester) {
                System.out.println("Tang tool Test");
            } else {
                System.out.println(); 
            }
        }
        sc.close();
    }
}

/*
5
E NguyenVanA 10000000
D TranThiB 12000000 10
T LeVanC 9000000 20
D PhamVanD 15000000 5
T HoangThiE 8000000 10

*/