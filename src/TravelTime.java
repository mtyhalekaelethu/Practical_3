import java.util.Scanner;

public class TravelTime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double distance;
        double speed;
        double time;

        System.out.print("Enter distance (km): ");
        distance = input.nextDouble();

        System.out.print("Enter speed (km/h): ");
        speed = input.nextDouble();
        time = distance / speed;
        System.out.println("Travel time = " + time + " hours");

        input.close();
    }
}