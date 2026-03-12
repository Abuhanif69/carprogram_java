public class TestCar {
    public static void main(String[] args) {
        Car car1 = new Car(32776, 40.0);
        System.out.println("Fuel consumption for car1 is" + car1.getKilometersPerLiter() + "km/liter");
        Car car2 = new Car(365, 30.0);
        System.out.println("Fuel consumption for car2 is" + car2.getKilometersPerLiter() + "km/liter");
    }
}