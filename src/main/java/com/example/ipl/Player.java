package com.example.ipl;//package pkg_1;

import java.io.Serializable;
import java.math.BigDecimal;

public class Player implements Serializable {
    private String Name;
    private String Country;
    private int Age;
    private String Position;
    private double Height;
    private String Club;
    private int Number;
    private BigDecimal Salary;

    public Player(String name, String country, int age, String position, double height, String club, int number,
            BigDecimal salary) {
        // this.name=name.toLowerCase();
        this.Name = name;
        this.Country = country;
        this.Age = age;
        this.Position = position;
        this.Height = height;
        this.Club = club;
        this.Number = number;
        this.Salary = salary;
    }

    public Player(String line) {
        if (line == null || line.trim().isEmpty()) {
            // Create a default empty player to avoid crashes when encountering blank lines
            this.Name = "";
            this.Country = "";
            this.Age = -1;
            this.Height = 0.0;
            this.Club = "";
            this.Position = "";
            this.Number = -1;
            this.Salary = BigDecimal.ZERO;
            return;
        }
        String[] tokens = line.split(",");
        // defensively assign tokens
        this.Name = tokens.length > 0 ? tokens[0].trim() : "";
        this.Country = tokens.length > 1 ? tokens[1].trim() : "";
        this.Age = tokens.length > 2 && !tokens[2].trim().isEmpty() ? Integer.parseInt(tokens[2].trim()) : -1;
        this.Height = tokens.length > 3 && !tokens[3].trim().isEmpty() ? Double.parseDouble(tokens[3].trim()) : 0.0;
        this.Club = tokens.length > 4 ? tokens[4].trim() : "";
        this.Position = tokens.length > 5 ? tokens[5].trim() : "";
        if (tokens.length > 6 && !tokens[6].trim().isEmpty())
            this.Number = Integer.parseInt(tokens[6].trim());
        else
            this.Number = -1;
        this.Salary = tokens.length > 7 && !tokens[7].trim().isEmpty() ? new BigDecimal(tokens[7].trim())
                : BigDecimal.ZERO;
    }

    public String getName() {
        return Name;
    }

    public String getCountry() {
        return Country;
    }

    public int getAge() {
        return Age;
    }

    public String getPosition() {
        return Position;
    }

    public double getHeight() {
        return Height;
    }

    public String getClub() {
        return Club;
    }

    public int getNumber() {
        return Number;
    }

    public BigDecimal getSalary() {
        return Salary;
    }

    @Override
    public String toString() {
        return "Name: " + Name + " " + "Country: " + Country + " " + "Age: " + Age + " " + "Position: " + Position + " "
                + "Height: " + " " + Height + " " + "Club: " + Club + " " + "Number: " + Number + " " + "Salary: "
                + Salary;
    }

}
