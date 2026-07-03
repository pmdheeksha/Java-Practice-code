import java.util.Scanner;

class Car {
    String color;
    int maxspeed;
    int acceleration;
    int typefriction;

    Car(String color, int maxspeed, int acceleration, int typefriction) {
        this.color = color;
        this.maxspeed = maxspeed;
        this.acceleration = acceleration;
        this.typefriction = typefriction;
    }
}

public class TestProgram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Car car = new Car(sc.next(),sc.nextInt(),sc.nextInt(),sc.nextInt());
        System.out.println(car.color);
        System.out.println(car.maxspeed);
        System.out.println(car.acceleration);
        System.out.println(car.typefriction);

        sc.close();
    }
}
