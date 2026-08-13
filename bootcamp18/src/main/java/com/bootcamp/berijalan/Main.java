package com.bootcamp.berijalan;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int panjang = 10;
        int lebar = 5;

        System.out.println("Panjang " + panjang );
        System.out.println("Lebar " + lebar );

        if (panjang > 5){
            System.out.println("Panjang bgt");
        } else if(panjang > 3){
            System.out.println("Oke");
        } else {
            System.out.println("Kecil");
        }

        int hari = 8;
        switch (hari) {
            case 1:
                System.out.println("Senin");
                break;
            case 2:
                System.out.println("Selasa");
                break;
            case 3:
                System.out.println("Rabu");
                break;
            case 4:
                System.out.println("Kamis");
                break;
            case 5:
                System.out.println("Jumat");
                break;
            case 6:
                System.out.println("Sabtu");
                break;
            case 7:
                System.out.println("Minggu");
                break;
            default:
                System.out.println("Undetected");
        }

        int umur = 9;
        boolean punyaKtp = true;

        if(umur < 18){
            System.out.println("Gabisa Masuk");
        } else if(umur >= 18 && punyaKtp) {
            System.out.println("Bisa Masuk");
        }else if(umur >= 18 && !punyaKtp) {
            System.out.println("Gabisa Masuk");
        } else if(umur < 18 && punyaKtp) {
            System.out.println("Gabisa Masuk");
        }

        String hari2 = "Minggu";

        if(hari2.equalsIgnoreCase("minggu")) {
            System.out.println("Yey hari minggu");
        } else {
            System.out.println("Yah.. tidak libur");
        }

        switch (hari2.toLowerCase()) {
            case "minggu":
                System.out.println("Yey hari minggu");
                break;
            default:
                System.out.println("Yah.. tidak libur");
                break;
        }

        for (int i = 1; i<= 20; i++){
            System.out.println("Perulangan ke: " + i);
            if(i % 2 == 0) {
                System.out.println("Angka genap\n");
            } else {
                System.out.println("Angka ganjil\n");
            }
        }

        int nilai100 = 0;
        for(int i = 1; i<=100; i++){
            nilai100 += i;
        }

        System.out.println(nilai100);

        Mobil mobil = new Mobil("Merah", "Suzuki");
        mobil.printDeskripsi();

        BukuFiksi bukuFiksi = new BukuFiksi("ABCD", "Test123", "Fantasy");
        bukuFiksi.deskripsiBuku();

        List<Integer> daftarAngka = new ArrayList<>();
        daftarAngka.add(1);
        daftarAngka.add(2);
        daftarAngka.add(3);

        System.out.println(daftarAngka);
        System.out.println(daftarAngka.get(1));

        Set<Integer> setAngka = new HashSet<>();
        setAngka.add(1);
        setAngka.add(1);
        setAngka.add(2);
        setAngka.add(3);

        System.out.println(setAngka);

        Map<String, String> keyValue = new HashMap<>();
        keyValue.put("Nama", "Yusuf");
        keyValue.put("Kampus", "UPN");
        System.out.println(keyValue);
        System.out.println(keyValue.get("Nama"));
    }
}