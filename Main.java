  abstract class Vehicle {
    abstract void calculateMileage();
}
class Car extends Vehicle {
    int distance = 300;
    int fuel = 15;
    @Override
    void calculateMileage() {
        int mileage = distance / fuel;
        System.out.println("Car Mileage = " + mileage + " km/l");
    }
}
public class Main  {
    public static void main(String[] args) {
        Car obj = new Car();
        obj.calculateMileage();
    }
}





