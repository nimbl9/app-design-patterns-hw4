abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}

class CarFactory extends VehicleFactory {
    private String brand;
    private String model;
    private String fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle createVehicle() {
        return new Car(brand, model, fuelType);
    }
}

class MotorcycleFactory extends VehicleFactory {
    private String type;
    private int engineVolume;

    public MotorcycleFactory(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public IVehicle createVehicle() {
        return new Motorcycle(type, engineVolume);
    }
}

class TruckFactory extends VehicleFactory {
    private int loadCapacity;

    public TruckFactory(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    public IVehicle createVehicle() {
        return new Truck(loadCapacity);
    }
}

class BusFactory extends VehicleFactory {
    private int passengerCapacity;
    private String fuelType;

    public BusFactory(int passengerCapacity, String fuelType) {
        this.passengerCapacity = passengerCapacity;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(passengerCapacity, fuelType);
    }
}

class ScooterFactory extends VehicleFactory {
    private int batteryCapacity;

    public ScooterFactory(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public IVehicle createVehicle() {
        return new Scooter(batteryCapacity);
    }
}