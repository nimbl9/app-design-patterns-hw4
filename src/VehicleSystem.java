import java.util.Scanner;

public class VehicleSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================");
        System.out.println("введи тип транспорта (car, motorcycle, truck, bus, scooter): ");
        String type = scanner.nextLine().toLowerCase();

        VehicleFactory factory = null;

        switch (type) {
            case "car":
                System.out.println("========================");
                System.out.println("введи марку: ");
                String brand = scanner.nextLine();
                System.out.println("введи модель: ");
                String model = scanner.nextLine();
                System.out.println("введи тип топлива: ");
                String fuelType = scanner.nextLine();
                factory = new CarFactory(brand, model, fuelType);
                break;

            case "motorcycle":
                System.out.println("========================");
                System.out.println("введи тип (спортивный, туристический): ");
                String mType = scanner.nextLine();
                System.out.println("введи объем двигателя: ");
                int engineVolume = scanner.nextInt();
                scanner.nextLine();
                factory = new MotorcycleFactory(mType, engineVolume);
                break;

            case "truck":
                System.out.println("========================");
                System.out.println("введи грузоподъемность (тонн): ");
                int loadCapacity = scanner.nextInt();
                System.out.println("введи количество осей: ");
                int axleCount = scanner.nextInt();
                scanner.nextLine();
                factory = new TruckFactory(loadCapacity, axleCount);
                break;

            case "bus":
                System.out.println("========================");
                System.out.println("введи вместимость пассажиров: ");
                int capacity = scanner.nextInt();
                scanner.nextLine();
                System.out.println("введи тип топлива: ");
                String busFuelType = scanner.nextLine();
                factory = new BusFactory(capacity, busFuelType);
                break;

            case "scooter":
                System.out.println("========================");
                System.out.println("введи емкость батареи (Wh): ");
                int batteryCapacity = scanner.nextInt();
                scanner.nextLine();
                factory = new ScooterFactory(batteryCapacity);
                break;
        }

        if (factory != null) {
            IVehicle vehicle = factory.createVehicle();
            System.out.println("========================");
            vehicle.drive();
            vehicle.refuel();
            System.out.println("========================");
        } else {
            System.out.println("========================");
            System.out.println("неизвестный тип транспорта.");
            System.out.println("========================");
        }

        scanner.close();
    }
}