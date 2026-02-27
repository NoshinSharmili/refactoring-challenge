package edu.iutcs.cr.vehicles;

import edu.iutcs.cr.ui.ConsoleInputHelper;

public final class VehicleCatalogCreator {
    private VehicleCatalogCreator() {
    }

    public static void printVehicleTypeMenu() {
        System.out.println("Please enter the type of vehicle [1-5]: ");
        System.out.println("1. Bus");
        System.out.println("2. Car");
        System.out.println("3. Hatchback");
        System.out.println("4. Sedan");
        System.out.println("5. SUV");
    }

    public static Vehicle createVehicle(int vehicleType) {
        String make = ConsoleInputHelper.readNonBlank("Enter make: ", "Make is mandatory!");
        String model = ConsoleInputHelper.readNonBlank("Enter model: ", "Model is mandatory!");
        String year = ConsoleInputHelper.readNonBlank("Enter year: ", "Year is mandatory!");
        String registrationNumber = ConsoleInputHelper.readNonBlank("Enter registration number: ", "Registration number is mandatory!");
        double price = ConsoleInputHelper.readDouble("Enter price: ", "Enter a valid number for price.");

        if (vehicleType == 1) {
            int passengerCapacity = ConsoleInputHelper.readIntInRange(
                    "Enter new passenger capacity: ", 1, Integer.MAX_VALUE, "Enter a valid passenger capacity!"
            );
            return new Bus(make, model, year, price, registrationNumber, passengerCapacity);
        }

        if (vehicleType == 2) {
            int seatingCapacity = ConsoleInputHelper.readIntInRange(
                    "Enter new seating capacity: ", 1, Integer.MAX_VALUE, "Enter a valid seating capacity!"
            );
            return new Car(make, model, year, price, registrationNumber, seatingCapacity);
        }

        if (vehicleType == 3) {
            boolean isCompact = ConsoleInputHelper.readBoolean(
                    "Is the hatchback compact? (true/false): ", "Enter either true or false."
            );
            return new Hatchback(make, model, year, price, registrationNumber, isCompact);
        }

        if (vehicleType == 4) {
            boolean hasSunroof = ConsoleInputHelper.readBoolean(
                    "Does the sedan have a sunroof? (true/false): ", "Enter either true or false."
            );
            return new Sedan(make, model, year, price, registrationNumber, hasSunroof);
        }

        boolean isOffRoad = ConsoleInputHelper.readBoolean(
                "Is the SUV for off-road use? (true/false): ", "Enter either true or false."
        );
        return new SUV(make, model, year, price, registrationNumber, isOffRoad);
    }
}
