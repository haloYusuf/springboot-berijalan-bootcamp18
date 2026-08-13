package com.bootcamp.berijalan;

public class BukuFiksi extends Buku{

    private String genre;

    public BukuFiksi(String judul, String penulis, String genre) {
        super(judul, penulis);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public void deskripsiBuku() {
        System.out.println("Ini adalah buku fiksi dengan genre %s dan penulis %s".formatted(this.genre, super.getPenulis()));
    }
}
