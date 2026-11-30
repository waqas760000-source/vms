public class Vehicle {
    private String name;
    private String brand;
    private boolean available;
    private int year;
    private boolean insuranceIncluded;
    private double dailyRate;

    /** Constructor – name, brand, year, insurance flag and daily rate are supplied.
     *  Availability is set to true by default. */
    public Vehicle(String name, String brand, int year,
                   boolean insuranceIncluded, double dailyRate) {
        this.name = name;
        this.brand = brand;
        this.year = year;
        this.insuranceIncluded = insuranceIncluded;
        this.dailyRate = dailyRate;
        this.available = true;               // vehicle starts as available
    }

    // ---------- Getters ----------
    public String getName()          { return name; }
    public String getBrand()         { return brand; }
    public boolean isAvailable()     { return available; }
    public int getYear()             { return year; }
    public boolean isInsuranceIncluded() { return insuranceIncluded; }
    public double getDailyRate()     { return dailyRate; }

    // ---------- Setters ----------
    public void setName(String name)                 { this.name = name; }
    public void setBrand(String brand)               { this.brand = brand; }
    public void setAvailable(boolean available)      { this.available = available; }
    public void setYear(int year)                    { this.year = year; }
    public void setInsuranceIncluded(boolean inc)    { this.insuranceIncluded = inc; }
    public void setDailyRate(double dailyRate)       { this.dailyRate = dailyRate; }

    @Override
    public String toString() {
        return String.format(
            "%s %s (%d) – %s – $%.2f/day – Insurance: %s",
            brand, name, year,
            available ? "Available" : "Rented",
            dailyRate,
            insuranceIncluded ? "Yes" : "No"
        );
    }
}

