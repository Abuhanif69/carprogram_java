class Car {
    int initialOdometerReading, finalOdometerReading;
    double litersUsed;

    public Car(int finalReading, double liters) {
        initialOdometerReading = 0;
        finalOdometerReading = finalReading;
        litersUsed = liters;
    }

    public double getKilometersPerLiter() {
        if (litersUsed <= 0) {
            return 0.0;
        }
        return (finalOdometerReading - initialOdometerReading) / litersUsed;
    }

    public boolean isEconomyCar() {
        return getKilometersPerLiter() < 5.0;
    }

    public boolean isFuelGuttler() {
        return getKilometersPerLiter() > 15.0;
    }
}
