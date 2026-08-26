package com.rikkei.mcp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Shipment {
    private Long id;
    private String trackingCode;
    private String customerFullName;
    private String customerPhone;
    private String customerAddress;
    private BigDecimal customerWalletBalance;
    private String shipperName;
    private String currentLocation;
    private String status;
    private LocalDate estimatedDeliveryDate;

    public Shipment() {
    }

    public Shipment(Long id, String trackingCode, String customerFullName, String customerPhone, 
                    String customerAddress, BigDecimal customerWalletBalance, String shipperName, 
                    String currentLocation, String status, LocalDate estimatedDeliveryDate) {
        this.id = id;
        this.trackingCode = trackingCode;
        this.customerFullName = customerFullName;
        this.customerPhone = customerPhone;
        this.customerAddress = customerAddress;
        this.customerWalletBalance = customerWalletBalance;
        this.shipperName = shipperName;
        this.currentLocation = currentLocation;
        this.status = status;
        this.estimatedDeliveryDate = estimatedDeliveryDate;
    }

    public Long getId() { return id; }
    public String getTrackingCode() { return trackingCode; }
    public String getCustomerFullName() { return customerFullName; }
    public String getCustomerPhone() { return customerPhone; }
    public String getCustomerAddress() { return customerAddress; }
    public BigDecimal getCustomerWalletBalance() { return customerWalletBalance; }
    public String getShipperName() { return shipperName; }
    public String getCurrentLocation() { return currentLocation; }
    public String getStatus() { return status; }
    public LocalDate getEstimatedDeliveryDate() { return estimatedDeliveryDate; }
}
