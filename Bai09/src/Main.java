import java.util.ArrayList;
import java.util.Scanner;

interface IPayable {
    double getPaymentAmount();
}
// Tien luong nhan vien
abstract class Staff implements IPayable {
    protected String id;
    protected String name;

    public Staff(String id, String name) {
        this.id = id;
        this.name = name;
    }
}

class PartTimeStaff extends Staff {
    private int workingHours;
    private double hourlyRate;

    public PartTimeStaff(String id, String name, int workingHours, double hourlyRate) {
        super(id, name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double getPaymentAmount() {
        return this.workingHours * this.hourlyRate;
    }

    @Override
    public String toString() {
        return "PartTimeStaff " + this.name + " - Payment: " + getPaymentAmount();
    }
}
// Hoa don
class Invoice implements IPayable {
    private String itemName;
    private int quantity;
    private double pricePerItem;

    public Invoice(String itemName, int quantity, double pricePerItem) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    @Override
    public double getPaymentAmount() {
        return this.quantity * this.pricePerItem;
    }

    @Override
    public String toString() {
        return "Invoice " + this.itemName + " - Payment: " + getPaymentAmount();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("INPUT: ");
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<IPayable> payableList = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String type = parts[0];

            if (type.equals("S")) {
                String id = parts[1];
                String name = parts[2];
                int hours = Integer.parseInt(parts[3]);
                double rate = Double.parseDouble(parts[4]);
                payableList.add(new PartTimeStaff(id, name, hours, rate));
                
            } else if (type.equals("I")) {
                String itemName = parts[1];
                int quantity = Integer.parseInt(parts[2]);
                double price = Double.parseDouble(parts[3]);
                payableList.add(new Invoice(itemName, quantity, price));
            }
        }

        double totalPayment = 0;
        System.out.println("OUTPUT: ");
        for (IPayable x : payableList) {
            System.out.println(x.toString());
            totalPayment += x.getPaymentAmount();
        }
        
        System.out.println("Total Payment = " + totalPayment);
        sc.close();
    }
}