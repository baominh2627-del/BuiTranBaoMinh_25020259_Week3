import java.util.Scanner;

class Room{
    protected String type;
    protected int numberOfNights;
    protected double price;

    public Room(String type, int numberOfNights) {
        this.type = type;
        this.numberOfNights = numberOfNights;
    }
}

class Standard extends Room{

    public Standard(String type, int numberOfNights){
        super(type, numberOfNights);
        this.price = 500000;
    }

    public Double tinhTien(){
        if (this.numberOfNights > 3){
            return this.price * this.numberOfNights * 0.95;
        }
        else {
            return this.price * this.numberOfNights;
        }
    }

    public String toString(){
        return String.valueOf(tinhTien());
    }
}

class VIP extends Room{

    public VIP(String type, int numberOfNights){
        super(type, numberOfNights);
        this.price = 2000000;
    }

    public Double tinhTien(){
        return this.price * this.numberOfNights;
    }

    public String toString(){
        return String.valueOf(tinhTien());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("BAT DAU: ");
        int n = sc.nextInt();
        sc.nextLine();

        Room[] arr = new Room[n];

        for (int i = 0; i < n; i++){
            String line = sc.nextLine();
            String type = line.substring(0, 1);
            int number = Integer.parseInt(line.substring(2));

            if (type.equals("S")){
                arr[i] = new Standard(type, number);
            }
            else if (type.equals("V")){
                arr[i] = new VIP(type, number);
            }
        }

        System.out.println("KET QUA: ");
        for (Room x : arr){
            System.out.println(x);
        }
    }
}