package com.example.retrofitdemoapptwo;

public class address
{
    private String street,suite,city,zipcode;
    private geo geo;

    public address() {
    }


    public address(geo geo, String zipcode, String city, String suite, String street) {
        this.geo = geo;
        this.zipcode = zipcode;
        this.city = city;
        this.suite = suite;
        this.street = street;
    }


    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public geo getGeo() {
        return geo;
    }

    public void setGeo(geo geo) {
        this.geo = geo;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getSuite() {
        return suite;
    }

    public void setSuite(String suite) {
        this.suite = suite;
    }
}
