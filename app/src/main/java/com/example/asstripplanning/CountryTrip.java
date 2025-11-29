package com.example.asstripplanning;

public class CountryTrip {

    private String id;            // A unique ID for each trip
    private String countryName;   // The name of the country (which appears in the list)
    private String fromCity;      // From any city
    private String toCity;        // إTo any city/airport
    private String travelDate;    // Date (from DatePicker)
    private String travelType;    // Travel method : Plane / Bus / Train
    private boolean roundTrip;    // Back and forth
    private boolean includeHotel; // Includes hotel?
    private double price;         // The price
    private String notes;         // Notes

    public CountryTrip(String id, String countryName, String fromCity, String toCity,
                       String travelDate, String travelType,
                       boolean roundTrip, boolean includeHotel,
                       double price, String notes) {
        this.id = id;
        this.countryName = countryName;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.travelDate = travelDate;
        this.travelType = travelType;
        this.roundTrip = roundTrip;
        this.includeHotel = includeHotel;
        this.price = price;
        this.notes = notes;
    }

    public String getId() { return id; }

    public String getCountryName() { return countryName; }
    public void setCountryName(String countryName) { this.countryName = countryName; }

    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }

    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }

    public String getTravelDate() { return travelDate; }
    public void setTravelDate(String travelDate) { this.travelDate = travelDate; }

    public String getTravelType() { return travelType; }
    public void setTravelType(String travelType) { this.travelType = travelType; }

    public boolean isRoundTrip() { return roundTrip; }
    public void setRoundTrip(boolean roundTrip) { this.roundTrip = roundTrip; }

    public boolean isIncludeHotel() { return includeHotel; }
    public void setIncludeHotel(boolean includeHotel) { this.includeHotel = includeHotel; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}

