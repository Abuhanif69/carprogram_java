public class TestCar {
    public static void main(String[] args) {
        Car car1 = new Car(32776, 40.0);
        System.out.println("Fuel consumption for car1 is " + car1.getKilometersPerLiter() + " km/liter");
        System.out.println("car1 economy? " + car1.isEconomyCar());
        System.out.println("car1 fuel guzzler? " + car1.isFuelGuttler());

        Car car2 = new Car(365, 30.0);
        System.out.println("Fuel consumption for car2 is " + car2.getKilometersPerLiter() + " km/liter");
        System.out.println("car2 economy? " + car2.isEconomyCar());
        System.out.println("car2 fuel guzzler? " + car2.isFuelGuttler());

        System.out.println("\n-- Product test --");
        Product p1 = new Product("Milk", 120.0);
        Product p2 = new Product("Bread", 80.0);
        p1.printProduct();
        p2.printProduct();
        p1.setPrice(p1.getPrice() - 5.0);
        p2.setPrice(p2.getPrice() - 5.0);
        System.out.println("After reducing each price by 5 Naira:");
        p1.printProduct();
        p2.printProduct();

        System.out.println("\n-- Circle test --");
        Circle circle = new Circle(5.0);
        System.out.println("Circle radius 5, area = " + circle.getArea());
        System.out.println("Circle radius 5, circumference = " + circle.getCircumference());
    }
}