package lk.saranga.dto.custom;

import lk.saranga.dto.SuperDto;

public class CustomerDetailsDto implements SuperDto {
    private int id;
    private String imagePath;
    private String name;
    private int orders;
    private double spend;
    private String gender;
    private String phoneNumber;

    public CustomerDetailsDto() {
    }

    public CustomerDetailsDto(int id, String imagePath, String name, int orders, double spend, String gender, String phoneNumber) {
        this.id = id;
        this.imagePath = imagePath;
        this.name = name;
        this.orders = orders;
        this.spend = spend;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getOrders() {
        return orders;
    }

    public void setOrders(int orders) {
        this.orders = orders;
    }

    public double getSpend() {
        return spend;
    }

    public void setSpend(double spend) {
        this.spend = spend;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
