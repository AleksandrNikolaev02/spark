package com.senla.spark.model;

import java.io.Serializable;

// month;country;code;value;netto;quantity;region;district;direction_eng;measure_eng;load_date
// 01/2016;IT;6204695000;131;1;7;46000;01;IM;ShT;2024-07-01T00:00:00.000+03:00
public class Data implements Serializable {
    private String month;
    private String country;
    private String code;
    private String value;
    private String netto;
    private String quantity;
    private String region;
    private String district;
    private String direction_eng;
    private String measure_eng;
    private String load_date;

    @Override
    public String toString() {
        return "Data{" +
                "month='" + month + '\'' +
                ", country='" + country + '\'' +
                ", code='" + code + '\'' +
                ", value='" + value + '\'' +
                ", netto='" + netto + '\'' +
                ", quantity='" + quantity + '\'' +
                ", region='" + region + '\'' +
                ", district='" + district + '\'' +
                ", direction_eng='" + direction_eng + '\'' +
                ", measure_eng='" + measure_eng + '\'' +
                ", load_date='" + load_date + '\'' +
                '}';
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setNetto(String netto) {
        this.netto = netto;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public void setDirection_eng(String direction_eng) {
        this.direction_eng = direction_eng;
    }

    public void setMeasure_eng(String measure_eng) {
        this.measure_eng = measure_eng;
    }

    public void setLoad_date(String load_date) {
        this.load_date = load_date;
    }

    public String getMonth() {
        return month;
    }

    public String getCountry() {
        return country;
    }

    public String getCode() {
        return code;
    }

    public String getValue() {
        return value;
    }

    public String getNetto() {
        return netto;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getRegion() {
        return region;
    }

    public String getDistrict() {
        return district;
    }

    public String getDirection_eng() {
        return direction_eng;
    }

    public String getMeasure_eng() {
        return measure_eng;
    }

    public String getLoad_date() {
        return load_date;
    }
}
