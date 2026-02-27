package edu.iutcs.cr;

import edu.iutcs.cr.persons.Buyer;
import edu.iutcs.cr.persons.Seller;
import edu.iutcs.cr.system.SystemDatabase;
import edu.iutcs.cr.ui.ConsoleInputHelper;
import edu.iutcs.cr.ui.PersonConsoleCreator;
import edu.iutcs.cr.ui.SystemReportView;
import edu.iutcs.cr.vehicles.Vehicle;
import edu.iutcs.cr.vehicles.VehicleCatalogCreator;

/**
 * @author Raian Rahman
 * @since 4/19/2024
 */
public class SystemFlowRunner {
    private static final MainMenu MAIN_MENU = new MainMenu();

    public static void run() {
        printStartupMessage();
        SystemDatabase.getInstance();

        while (true) {
            System.out.println("\n\n\n");
            int selectedOperation = MAIN_MENU.showAndSelectOperation();
            if (handleMainOperation(selectedOperation)) {
                return;
            }
        }
    }

    private static void printStartupMessage() {
        System.out.println("Welcome to Car Hut");
        System.out.println("Loading existing system");
        System.out.println("Existing system loaded");
    }

    private static boolean handleMainOperation(int selectedOperation) {
        switch (selectedOperation) {
            case 1:
                handleAddSeller();
                return false;
            case 2:
                handleAddBuyer();
                return false;
            case 3:
                handleAddVehicle();
                return false;
            case 4:
                handleShowInventory();
                return false;
            case 5:
                handleShowSellers();
                return false;
            case 6:
                handleShowBuyers();
                return false;
            case 7:
                handleCreateOrder();
                return false;
            case 8:
                handleShowInvoices();
                return false;
            case 9:
                handleSaveAndExit();
                return true;
            default:
                return false;
        }
    }

    private static void handleAddSeller() {
        printSectionTitle("Add new seller");
        database().getSellers().add(PersonConsoleCreator.createSeller());
        pauseForMainMenu();
    }

    private static void handleAddBuyer() {
        printSectionTitle("Add new customer");
        database().getBuyers().add(PersonConsoleCreator.createBuyer());
        pauseForMainMenu();
    }

    private static void handleAddVehicle() {
        printSectionTitle("Add new vehicle");
        addVehicleToInventory();
        pauseForMainMenu();
    }

    private static void addVehicleToInventory() {
        VehicleCatalogCreator.printVehicleTypeMenu();
        int vehicleType = ConsoleInputHelper.readIntInRange("Enter your choice: ", 1, 5, "Enter a valid vehicle type!");
        printVehicleCreationMessage(vehicleType);
        Vehicle createdVehicle = VehicleCatalogCreator.createVehicle(vehicleType);
        database().getVehicles().add(createdVehicle);
    }

    private static void printVehicleCreationMessage(int vehicleType) {
        if (vehicleType == 1) {
            System.out.println("\n\nCreate new bus");
            return;
        }
        if (vehicleType == 2) {
            System.out.println("\n\nCreate new car");
            return;
        }
        if (vehicleType == 3) {
            System.out.println("\n\nCreate new hatchback");
            return;
        }
        if (vehicleType == 4) {
            System.out.println("\n\nCreate new sedan");
            return;
        }
        System.out.println("\n\nCreate new SUV");
    }

    private static void handleShowInventory() {
        printSectionTitle("Inventory list");
        SystemReportView.showInventory(database().getVehicles());
        pauseForMainMenu();
    }

    private static void handleShowSellers() {
        printSectionTitle("Seller's list");
        SystemReportView.showSellerList(database().getSellers());
        pauseForMainMenu();
    }

    private static void handleShowBuyers() {
        printSectionTitle("Customer's list");
        SystemReportView.showBuyerList(database().getBuyers());
        pauseForMainMenu();
    }

    private static void handleShowInvoices() {
        printSectionTitle("Invoice list");
        SystemReportView.showInvoices(database().getInvoices());
        pauseForMainMenu();
    }

    private static void handleCreateOrder() {
        printSectionTitle("Create order");
        createOrder();
    }

    private static void handleSaveAndExit() {
        database().saveSystem();
    }

    private static void createOrder() {
        ShoppingCart cart = new ShoppingCart();
        while (true) {
            int selectedOperation = readCartOperation();
            if (handleCartOperation(selectedOperation, cart)) {
                return;
            }
        }
    }

    private static int readCartOperation() {
        System.out.println("Please enter the type of operation: [1-5]");
        System.out.println("1. Add new vehicle to cart");
        System.out.println("2. Remove vehicle from cart");
        System.out.println("3. View cart");
        System.out.println("4. Confirm purchase");
        System.out.println();
        System.out.println("5. Return to main menu");
        return ConsoleInputHelper.readIntInRange("Enter your choice: ", 1, 5, "Please select a valid operation: ");
    }

    private static boolean handleCartOperation(int selectedOperation, ShoppingCart cart) {
        if (selectedOperation == 1) {
            cart.addItem();
            return false;
        }
        if (selectedOperation == 2) {
            cart.removeItem();
            return false;
        }
        if (selectedOperation == 3) {
            cart.viewCart();
            return false;
        }
        if (selectedOperation == 4) {
            createInvoice(cart);
        }
        return true;
    }

    private static void createInvoice(ShoppingCart cart) {
        Buyer buyer = requestBuyer();
        Seller seller = requestSeller();
        boolean isPaid = ConsoleInputHelper.readBoolean("Is payment done (true/false): ", "Enter either true or false.");
        Invoice invoice = new Invoice(buyer, seller, cart, isPaid);
        invoice.printInvoice();
        database().getInvoices().add(invoice);
    }

    private static Buyer requestBuyer() {
        do {
            String buyerId = ConsoleInputHelper.readNonBlank("Enter buyer id: ", "Buyer id is mandatory!");
            Buyer buyer = database().findBuyerById(buyerId);
            if (buyer == null) {
                System.out.println("Buyer not found. Try again!");
            } else {
                return buyer;
            }
        } while (true);
    }

    private static Seller requestSeller() {
        do {
            String sellerId = ConsoleInputHelper.readNonBlank("Enter seller id: ", "Seller id is mandatory!");
            Seller seller = database().findSellerById(sellerId);
            if (seller == null) {
                System.out.println("Seller not found. Try again!");
            } else {
                return seller;
            }
        } while (true);
    }

    private static void printSectionTitle(String title) {
        System.out.println("\n\n\n" + title);
    }

    private static void pauseForMainMenu() {
        ConsoleInputHelper.waitForMainMenu();
    }

    private static SystemDatabase database() {
        return SystemDatabase.getInstance();
    }
}
