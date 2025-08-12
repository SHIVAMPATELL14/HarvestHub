package com.example.harvesthub;

public class Grocery {
    public String gid;
    public String name;
    public String unit;
    public int price;
    public int stock;
    public String image;

    public Grocery() {
    }

    public String toString()
    {
        return""+name+" , "+price;
    }


    public Grocery(String gid, String name, String unit, int price, int stock, String image) {
        this.gid = gid;
        this.name = name;
        this.unit = unit;
        this.price = price;
        this.stock = stock;
        this.image = image;
    }

    public String getGid() {
        return gid;
    }

    public void setGid(String gid) {
        this.gid = gid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}