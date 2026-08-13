package com.bootcamp18.training.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/v1/test")
public class TestController {
    @GetMapping("/hello")
    public String helloWorld(){
        return "Hello World";
    }

    @GetMapping("/products")
    public List<String> products(){
        List<String> productName = new ArrayList<>();
        productName.add("TV");
        productName.add("Mobil");
        productName.add("Laptop");
        return productName;
    }

    @GetMapping("/toko")
    public Map<String, String> toko(){
        String namaToko = "Bootcamp";
        int totalItem = 5;

        Map<String, String> dataToko = new HashMap<>();
        dataToko.put("namaToko", namaToko);
        dataToko.put("totalItem", Integer.toString(totalItem));
        dataToko.put("statusToko", totalItem > 3 ? "Buka" : "Tutup");
        return dataToko;
    }
}
