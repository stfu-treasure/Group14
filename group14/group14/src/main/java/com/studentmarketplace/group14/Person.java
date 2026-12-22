package com.studentmarketplace.group14;
import java.time.LocalDate;

public abstract class Person {

    private String Fname;
    private String Lname;
    private long PhoneNo;
    private LocalDate Dob;
    private String Address;
    private String Email;

    public Person() {
    }

    public Person(String Fname, String Lname, long PhoneNo,
                  LocalDate Dob, String Address, String Email) {
        this.Fname = Fname;
        this.Lname = Lname;
        this.PhoneNo = PhoneNo;
        this.Dob = Dob;
        this.Address = Address;
        this.Email = Email;
    }

    public String getFname() {
        return Fname;
    }

    public void setFname(String Fname) {
        this.Fname = Fname;
    }

    public String getLname() {
        return Lname;
    }

    public void setLname(String Lname) {
        this.Lname = Lname;
    }

    public long getPhoneNo() {
        return PhoneNo;
    }

    public void setPhoneNo(long PhoneNo) {
        this.PhoneNo = PhoneNo;
    }

    public LocalDate getDob() {
        return Dob;
    }

    public void setDob(LocalDate Dob) {
        this.Dob = Dob;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }
}
