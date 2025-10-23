import java.util.Scanner;

abstract class TrafficLight {
    protected String color;
    protected int greenTime, yellowTime, redTime;

    public abstract void changeLight(String density);
}

class SmartTrafficLight extends TrafficLight {

    @Override
    public void changeLight(String density) {
        switch (density.toLowerCase()) {
            case "high":
                greenTime = 10;
                yellowTime = 3;
                redTime = 5;
                break;
            case "medium":
                greenTime = 7;
                yellowTime = 3;
                redTime = 7;
                break;
            default:
                greenTime = 5;
                yellowTime = 2;
                redTime = 8;
                break;
        }

        System.out.println("Traffic Density: " + density);
        System.out.println("Green Light: " + greenTime + " sec");
        System.out.println("Yellow Light: " + yellowTime + " sec");
        System.out.println("Red Light: " + redTime + " sec");
        System.out.println("-------------------------------");
    }
}

public class SmartTrafficLightSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartTrafficLight light = new SmartTrafficLight();

        System.out.println("=== SMART TRAFFIC LIGHT SIMULATOR ===");

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter traffic density for Lane " + i + " (Low/Medium/High): ");
            String density = sc.nextLine();
            System.out.println("Lane " + i + " Signal Timing:");
            light.changeLight(density);
        }

        System.out.println("Simulation Complete. Traffic flow optimized!");
        sc.close();
    }
}
