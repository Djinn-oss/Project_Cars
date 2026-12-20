import Object_Cars.Cars;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cars c1 = new Cars("BMW", "Red", 56995.76, true, 250);
        System.out.println(c1.getName() + " | " + c1.getColor() + " | " + c1.getMileage() + " km | " + c1.getMaxSpeed() + " km/h");
        c1.drive(100);
        System.out.println("After drive: " + c1.getMileage() + " km");
        System.out.println("Time for 500 km: " + c1.travelTime(500) + " hours");

        Cars c2 = new Cars("Mercedes", "Blue", 760667.45, false, 225);
        System.out.println(c2.getName() + " | " + c2.getColor() + " | " + c2.getMileage() + " km | " + c2.getMaxSpeed() + " km/h");

        Cars c3 = new Cars();
        System.out.print("Enter car name: ");
        c3.setName(sc.nextLine());
        System.out.print("Enter color: ");
        c3.setColor(sc.nextLine());
        System.out.print("Enter mileage: ");
        c3.setMileage(sc.nextDouble());
        System.out.print("Is manual (true or false): ");
        c3.setIsManual(sc.nextBoolean());
        System.out.print("Enter max speed: ");
        c3.setMaxSpeed(sc.nextInt());

        System.out.println(c3.getName() + " | " + c3.getColor() + " | " + c3.getMileage() + " km | " + c3.getMaxSpeed() + " km/h");

        System.out.println("Total cars: " + Cars.getTotalCars());

        sc.close();
    }
}
