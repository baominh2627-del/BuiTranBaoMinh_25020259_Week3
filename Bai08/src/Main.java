import java.util.ArrayList;
import java.util.Scanner;

interface Flyable { void fly(); }
interface Swimmable { void swim(); }
interface GPS { void getCoordinates(); }


abstract class Robot {
    private int id;
    protected String modelName;
    private int batteryLevel;

    public Robot(int id, String modelName) {
        this.id = id;
        this.modelName = modelName;
        this.batteryLevel = 0; 
    }

    public void chargeBattery() {
        this.batteryLevel = 100;
    }

    public final void showIdentity() {
        System.out.println("ID: " + id + " - Model: " + modelName);
    }

    public abstract void performMainTask();
}

class DroneRobot extends Robot implements Flyable, GPS {
    public DroneRobot(int id, String modelName) { super(id, modelName); }
    
    @Override public void performMainTask() { System.out.println(this.modelName + " performing main task"); }
    @Override public void fly() { System.out.println(this.modelName + " flying"); }
    @Override public void getCoordinates() { System.out.println(this.modelName + " getting coordinates"); }
}

class FishRobot extends Robot implements Swimmable {
    public FishRobot(int id, String modelName) { super(id, modelName); }
    
    @Override public void performMainTask() { System.out.println(this.modelName + " performing main task"); }
    @Override public void swim() { System.out.println(this.modelName + " swimming"); }
}

class AmphibiousRobot extends Robot implements Flyable, Swimmable, GPS {
    public AmphibiousRobot(int id, String modelName) { super(id, modelName); }
    
    @Override public void performMainTask() { System.out.println(this.modelName + " performing main task"); }
    @Override public void fly() { System.out.println(this.modelName + " flying"); }
    @Override public void swim() { System.out.println(this.modelName + " swimming"); }
    @Override public void getCoordinates() { System.out.println(this.modelName + " getting coordinates"); }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("BAT DAU: ");
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<Robot> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] line = sc.nextLine().split(" ");
            String type = line[0];
            int id = Integer.parseInt(line[1]);
            String model = line[2];

            if (type.equals("DR")) list.add(new DroneRobot(id, model));
            else if (type.equals("FR")) list.add(new FishRobot(id, model));
            else if (type.equals("AR")) list.add(new AmphibiousRobot(id, model));
        }

        System.out.println("OUTPUT: ");
        System.out.println();
        for (Robot x : list) {
            x.performMainTask();
            
            if (x instanceof Flyable) {
                ((Flyable) x).fly(); 
                }
            if (x instanceof Swimmable) {
                ((Swimmable) x).swim();
            }
            if (x instanceof GPS) {
                ((GPS) x).getCoordinates();
            }
            System.out.println(); 
        }
        sc.close();
    }
}