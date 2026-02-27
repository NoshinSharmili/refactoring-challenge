package edu.iutcs.cr.ui;

import edu.iutcs.cr.persons.Buyer;
import edu.iutcs.cr.persons.Seller;

public final class PersonConsoleCreator {
    private PersonConsoleCreator() {
    }

    public static Seller createSeller() {
        String name = ConsoleInputHelper.readNonBlank("Enter name: ", "Name is mandatory!");
        String id = ConsoleInputHelper.readNonBlank("Enter id: ", "Id is mandatory!");
        String email = ConsoleInputHelper.readNonBlank("Enter email: ", "Email is mandatory!");
        return new Seller(name, id, email);
    }

    public static Buyer createBuyer() {
        String name = ConsoleInputHelper.readNonBlank("Enter name: ", "Name is mandatory!");
        String id = ConsoleInputHelper.readNonBlank("Enter id: ", "Id is mandatory!");
        String email = ConsoleInputHelper.readNonBlank("Enter email: ", "Email is mandatory!");
        String paymentMethod = ConsoleInputHelper.readNonBlank("Enter new payment method: ", "Payment method is mandatory!");
        return new Buyer(name, id, email, paymentMethod);
    }
}
