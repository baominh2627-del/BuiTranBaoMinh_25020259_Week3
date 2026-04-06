import java.util.Scanner;

class Employee{
    protected String name;
    protected String birth;
    protected int id;

    public Employee(String name){
        this.name = name;
    }

    public Employee(String name, String birth, int id) {
        this.name = name;
        this.birth = birth;
        this.id = id;
    }
}

class FullTimeEmployee extends Employee{
    protected String type;
    protected double baseSalary;
    protected double bonus;
    protected double penalty;

    public FullTimeEmployee(String type, String name, double baseSalary, double bonus, double penalty){
        super(name);
        this.type = type;
        this.name = name;
        this.bonus = bonus;
        this.baseSalary = baseSalary;
        this.penalty = penalty;
    }

    public String salary(){
        double temp = this.baseSalary + (this.bonus - this.penalty);
        return String.format("%.1f", temp);
    }

    public String toString(){
        return this.name + " - " + "Full-time" + " - " + salary();
    }
}

class PartTimeEmployee extends Employee{
    protected String type;
    protected double workingHours;
    protected double hourlyRate;

    public PartTimeEmployee(String type, String name, double workingHours, double hourlyRate){
        super(name);
        this.type = type;
        this.name = name;
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public String salary(){
        double temp = this.workingHours * this.hourlyRate;
        return String.format("%.1f", temp);
    }

    public String toString(){
        return this.name + " - " + "Part-time" + " - " + salary();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("BAT DAU: ");
        int n = sc.nextInt();
        sc.nextLine();
        Employee[] arr = new Employee[n];
        int count = 0; // Bien dem

        while (count < n){
            String line = sc.nextLine();

            String type = line.substring(0, 1);

            int first = line.indexOf("\"");
            int last = line.lastIndexOf("\"");

            String name = line.substring(first + 1, last);

            String line_2 = line.substring(last + 2, line.length());
            String[] a = line_2.split(" ");
            if (type.equals("F")){
                double baseSalary = Double.parseDouble(a[0].trim());
                double bonus = Double.parseDouble(a[1].trim());
                double penalty = Double.parseDouble(a[2].trim());

                arr[count] = new FullTimeEmployee(type, name, baseSalary, bonus, penalty);
                }
            else if (type.equals("P")){
                double workingHours = Double.parseDouble(a[0].trim());
                double HourlyRate = Double.parseDouble(a[1].trim());

                arr[count] = new PartTimeEmployee(type, name, workingHours, HourlyRate);
            }
            count += 1;
    }
    System.out.println("--------------------------------------------------------------------------------------------");
    System.out.println("KET QUA: ");
    for (Employee x : arr){
        System.out.println(x);
    }
}
}

