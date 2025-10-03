class Car implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() {
        System.out.println("автомобиль " + brand + " " + model + " поехал.");
    }

    @Override
    public void refuel() {
        System.out.println("автомобиль заправлен " + fuelType + ".");
    }
}

class Motorcycle implements IVehicle {
    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() {
        System.out.println("мотоцикл (" + type + "), двигатель " + engineVolume + "cc — движется.");
    }

    @Override
    public void refuel() {
        System.out.println("мотоцикл заправлен бензином.");
    }
}

class Truck implements IVehicle {
    private int loadCapacity;

    public Truck(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void drive() {
        System.out.println("грузовик с грузоподъёмностью " + loadCapacity + " тонн поехал.");
    }

    @Override
    public void refuel() {
        System.out.println("грузовик заправлен дизелем.");
    }
}

class Bus implements IVehicle {
    private int passengerCapacity;
    private String fuelType;

    public Bus(int passengerCapacity, String fuelType) {
        this.passengerCapacity = passengerCapacity;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() {
        System.out.println("автобус на " + passengerCapacity + " мест поехал.");
    }

    @Override
    public void refuel() {
        System.out.println("автобус заправлен " + fuelType + ".");
    }
}

class Scooter implements IVehicle {
    private int batteryCapacity;

    public Scooter(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void drive() {
        System.out.println("электросамокат с батареей " + batteryCapacity + "Wh поехал.");
    }

    @Override
    public void refuel() {
        System.out.println("электросамокат заряжен.");
    }
}