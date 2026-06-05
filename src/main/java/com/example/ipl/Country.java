package com.example.ipl;//package pkg_1;

public class Country {
    private String country;
    private int count;
    Country(String country, int count) {
        this.country = country;
        this.count = count;
    }

    public String getCountry() {
        return country;
    }

    public int getCount() {
        return count;
    }

    public void showInfo()
    {
        System.out.println(country+" : "+count);
    }
    @Override
    public String toString() {
        return country+" : "+count;
    }

}
