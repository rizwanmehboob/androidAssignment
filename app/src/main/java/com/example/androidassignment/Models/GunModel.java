package com.example.androidassignment.Models;

public class GunModel {

    int gunImage;
    String gunName;

    public GunModel(int gunImage, String gunName) {
        this.gunImage = gunImage;
        this.gunName = gunName;
    }

    public int getGunImage() {
        return gunImage;
    }

    public void setGunImage(int gunImage) {
        this.gunImage = gunImage;
    }

    public String getGunName() {
        return gunName;
    }

    public void setGunName(String gunName) {
        this.gunName = gunName;
    }
}
