package edu.iutcs.cr.system;

import edu.iutcs.cr.Invoice;
import edu.iutcs.cr.persons.Buyer;
import edu.iutcs.cr.persons.Seller;
import edu.iutcs.cr.vehicles.Vehicle;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

/**
 * @author Raian Rahman
 * @since 4/19/2024
 */
public class DataStore {
    private static final String INVOICES_FILE = "invoices.txt";
    private static final String BUYERS_FILE = "buyers.txt";
    private static final String SELLERS_FILE = "sellers.txt";
    private static final String VEHICLES_FILE = "cars.txt";

    public void saveInvoices(Set<Invoice> invoices) {
        saveSet(INVOICES_FILE, invoices);
    }

    @SuppressWarnings("unchecked")
    public Set<Invoice> loadInvoices() {
        return (Set<Invoice>) loadSet(INVOICES_FILE);
    }

    public void saveBuyers(Set<Buyer> buyers) {
        saveSet(BUYERS_FILE, buyers);
    }

    @SuppressWarnings("unchecked")
    public Set<Buyer> loadBuyers() {
        return (Set<Buyer>) loadSet(BUYERS_FILE);
    }

    public void saveSellers(Set<Seller> sellers) {
        saveSet(SELLERS_FILE, sellers);
    }

    @SuppressWarnings("unchecked")
    public Set<Seller> loadSellers() {
        return (Set<Seller>) loadSet(SELLERS_FILE);
    }

    public void saveVehicles(Set<Vehicle> vehicles) {
        saveSet(VEHICLES_FILE, vehicles);
    }

    @SuppressWarnings("unchecked")
    public Set<Vehicle> loadVehicles() {
        return (Set<Vehicle>) loadSet(VEHICLES_FILE);
    }

    private void saveSet(String fileName, Set<?> dataSet) {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(fileName))) {
            outputStream.writeObject(dataSet);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Set<?> loadSet(String fileName) {
        Set<?> loadedValues = new HashSet<>();
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(fileName))) {
            loadedValues = (Set<?>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            saveSet(fileName, loadedValues);
        }
        return loadedValues;
    }
}
