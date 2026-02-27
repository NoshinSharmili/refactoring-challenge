package edu.iutcs.cr.vehicles;

/**
 * @author Raian Rahman
 * @since 4/19/2024
 */
public class Hatchback extends Vehicle {

    private boolean isCompact;

    public Hatchback() {
    }

    public Hatchback(String make, String model, String year, double price, String registrationNumber, boolean isCompact) {
        super(make, model, year, price, registrationNumber);
        setCompact(isCompact);
    }

    public boolean isCompact() {
        return isCompact;
    }

    public void setCompact(boolean compact) {
        this.isCompact = compact;
    }

    @Override
    public String toString() {
        return "Hatchback{" + super.toString() + ", " +
                "isCompact=" + isCompact() +
                "}";
    }
}
