package com.bootcamp.berijalan;

public class Mobil {
    private String warna;
    private String merk;

    public Mobil(String warna, String merk) {
        this.warna = warna;
        this.merk = merk;
    }

    public Mobil(String merk) {
        this.merk = merk;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public void printDeskripsi() {
        System.out.println("Mobil ini berwarna " + this.warna);
        String stringformat = String.format("cara lain: Mobil lini berwarna %s", this.warna);
        System.out.println("Cara lain: Mobil ini berwarna %s".formatted(this.warna));

    }
}
