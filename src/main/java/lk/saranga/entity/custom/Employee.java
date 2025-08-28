package lk.saranga.entity.custom;

import lk.saranga.entity.SuperEntity;

public class Employee implements SuperEntity {
    private int id;
    private String fName;
    private String lName;
    private String password;
    private String dob;
    private String email;
    private String phoneNumber;
    private String position;
    private String imagePath;

    public Employee() {
    }

    public Employee(int id, String fName, String lName, String password, String dob, String email, String phoneNumber, String position, String imagePath) {
        this.id = id;
        this.fName = fName;
        this.lName = lName;
        this.password = password;
        this.dob = dob;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.position = position;
        this.imagePath = imagePath;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
