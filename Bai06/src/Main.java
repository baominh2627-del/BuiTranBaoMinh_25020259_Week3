import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

class Product{
    protected int id;
    protected String name;
    protected double finalPrice;

    public Product(String name, double finalPrice){
        this.name = name;
        this.finalPrice = finalPrice;
    }
    
    public Product(int id, String name, double finalPrice) {
        this.id = id;
        this.name = name;
        this.finalPrice = finalPrice;
    }

    public double getFinalPrice(){
        return this.finalPrice;
    }
}

class Electronics extends Product{
    protected String type;
    protected double warrantyFee; // Phi bao hanh

    public Electronics(String type, String name, double finalPrice, double warrantyFee){
        super(name, finalPrice);
        this.type = type;
        this.warrantyFee = warrantyFee;
    }

    public double price(){
        double temp = 1.1 * this.finalPrice + this.warrantyFee;
        return temp;
    }

    public String toString(){
        return this.name + " - " + "Electronics" + " - " + String.format("%.1f", price());
    }

}

class Food extends Product{
    protected LocalDate expiryDate;
    protected String type;

    public Food(String type, String name, double finalPrice, LocalDate expiryDate){
        super(name, finalPrice);
        this.type = type;
        this.expiryDate = expiryDate;
    }

    public double price(LocalDate currenDate){  
            long count = ChronoUnit.DAYS.between(currenDate, expiryDate);
            double temp;
            if (count < 7){
                temp = 0.8 * this.finalPrice;
            }
            else {
                temp = this.finalPrice;
            }
            return temp;
    }

    public String toString(){
        return this.name + " - " + "Food" + " - " + String.format("%.1f", price(LocalDate.now()));
    }
}


class Main{
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("BAT DAU: ");
        int n = sc.nextInt();
        sc.nextLine();
        LocalDate currDate = LocalDate.now();

        Product[] arr = new Product[n];
        int count = 0;

        while (count < n) {
            String line = sc.nextLine();

            String type = line.substring(0, 1);

            int first = line.indexOf("\"");
            int last = line.lastIndexOf("\"");

            String name = line.substring(first + 1, last);

            String line_2 = line.substring(last + 2, line.length());
            String[] a = line_2.split(" ");

            if (type.equals("E")){
                double finalPrice = Double.parseDouble(a[0].trim());
                double warrantyFee = Double.parseDouble(a[1].trim());
                
                arr[count] = new Electronics(type, name, finalPrice, warrantyFee);
            }

            else if (type.equals("F")){
                double finalPrice = Double.parseDouble(a[0].trim());
                LocalDate expiryDate = LocalDate.parse(a[1].trim());
                
                arr[count]= new Food(type, name, finalPrice, expiryDate);
            }
            count++;
        }
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.println("KET QUA: ");

        double total = 0;
        for (Product x : arr){
            if (x instanceof Electronics){
                total += ((Electronics)x).price();
            }
            else if (x instanceof Food){
                total += ((Food)x).price(currDate);
            }
            System.out.println(x);
        }
        System.out.println(String.format("%.1f", total));

    }
}
