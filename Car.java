class Car {
    int initialOdometerReading, finalOdometerReading;
    double litersUsed;

    public Car(int finalReading, double liters) {
        finalOdometerReading = finalReading;
        litersUsed = liters;
    }

    public double getKilometersPerLiter() {
        return (finalOdometerReading - initialOdometerReading) / litersUsed;
    }
}
