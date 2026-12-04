package com.joyfe.motorcycles.model;

import java.math.BigDecimal;

public class Motorcycle {
    private Long id;
    private String vin;
    private String brand;
    private String model;
    private Integer year;
    private Integer displacementCc;
    private BigDecimal price;
    private boolean sold;
    private MotorcycleCategory category;
    private Long dealershipId;

    public Motorcycle() {
    }

    public Motorcycle(Long id, String vin, String brand, String model, Integer year,
                      Integer displacementCc, BigDecimal price, boolean sold,
                      MotorcycleCategory category, Long dealershipId) {
        this.id = id;
        this.vin = vin;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.displacementCc = displacementCc;
        this.price = price;
        this.sold = sold;
        this.category = category;
        this.dealershipId = dealershipId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getDisplacementCc() { return displacementCc; }
    public void setDisplacementCc(Integer displacementCc) { this.displacementCc = displacementCc; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public boolean isSold() { return sold; }
    public void setSold(boolean sold) { this.sold = sold; }

    public MotorcycleCategory getCategory() { return category; }
    public void setCategory(MotorcycleCategory category) { this.category = category; }

    public Long getDealershipId() { return dealershipId; }
    public void setDealershipId(Long dealershipId) { this.dealershipId = dealershipId; }
}