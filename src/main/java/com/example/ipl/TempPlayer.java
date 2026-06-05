package com.example.ipl;//package pkg_1;

import java.math.BigDecimal;

public class TempPlayer {
    private String name;
    private String country;
    private int age;
    private String position;
    private double height;
    private String club;
    private String number;
    private BigDecimal salary;


    public TempPlayer(String name, String country, int age, String position, double height, String club, String number, BigDecimal salary) {
        //this.name=name.toLowerCase();
        this.name = name;
        this.country = country;
        this.age = age;
        this.position = position;
        this.height = height;
        this.club = club;
        if(number.equals("-1")) this.number = "Not Provided";
        else this.number = number;
        //this.number = number;
        this.salary = salary;
    }


    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    public double getHeight() {
        return height;
    }

    public String getClub() {
        //System.out.println("getClub");
        return club;
    }

    public String getNumber() {
        return number;
    }

    public BigDecimal getSalary() {
        return salary;
    }


    @Override
    public String toString() {
        return "Name: "+name+" ,"+"Country: "+country+" ,"+"Age: "+age+" ,"+"Position: "+position+" ,"+"Height: "+" ,"+height+" ,"+"Club: "+club+" ,"+"Number: "+number+" ,"+"Salary: "+salary;
    }


    public String getPlayerImagePath() {
       return (name.toLowerCase().replace(" ","_")+".png");
    }

    public String getClubImagePath() {
        return (club.toLowerCase().replace(" ","_")+".png");
    }

    public String getCountryImagePath() {
        return (country.toLowerCase().replace(" ","_")+".png");
    }
}
