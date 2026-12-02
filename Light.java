class TrafficLight {
    String color;

    // Constructor
    public TrafficLight(String color) {
        this.color = color.toLowerCase();
    }

    // Method using switch statement
    public String getAction() {
        switch (color) {
            case "red":
                return "Stop";
            case "yellow":
                return "Prepare to stop";
            case "green":
                return "Go";
            default:
                return "Invalid light color";
        }
    }
} 

public class Light {
    public static void main(String[] args) {
        TrafficLight light1 = new TrafficLight("Green");
        TrafficLight light2 = new TrafficLight("RED");

        System.out.println("Light 1 action: " + light1.getAction()); // Output: Go
        System.out.println("Light 2 action: " + light2.getAction()); // Output: Stop
    }
}

