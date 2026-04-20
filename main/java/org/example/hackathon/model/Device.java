package org.example.hackathon.model;

import jakarta.validation.constraints.*;

public class Device {
    private Long id;

    @NotBlank(message = "Không được để trống")
    @Size(min = 3, max = 100, message = "Phải dài từ 3 đến 100")
    private String deviceName;

    @NotBlank(message = "Không được để trống")
    private String brand;

    @NotNull(message = "Không được để trống")
    @DecimalMin(value = "0.0", message = "Phải lớn hơn 0")
    @DecimalMax(value = "10000.0", message = "phải nhỏ hơn 10000")
    private Double price;


    public Device() {}

    public Device(Long id, String deviceName, String brand, Double price){
        this.id = id;
        this.deviceName = deviceName;
        this.brand = brand;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
