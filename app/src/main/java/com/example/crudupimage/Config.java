package com.example.crudupimage;

public class Config {
    // Isikan nama folder proyek PHP masing-masing di C:/xampp/htdocs/ (Contoh: "itemlab"):
    public static final String FOLDER_NAME = "";

    // Isikan IP Wi-Fi Laptop masing-masing di bawah ini:
    public static final String LAPTOP_IP = "";

    public static String getBaseUrl() {
        return "http://" + LAPTOP_IP + "/" + FOLDER_NAME + "/";
    }

    public static final String BASE_URL = getBaseUrl();
}
