package com.example.crudupimage;

public class Config {
    // Nama folder proyek PHP aktif di C:/xampp/htdocs/
    public static final String FOLDER_NAME = "itemlab";

    // Isikan IP Wi-Fi Laptop masing-masing di bawah ini:
    public static final String LAPTOP_IP = "";

    public static String getBaseUrl() {
        return "http://" + LAPTOP_IP + "/" + FOLDER_NAME + "/";
    }

    public static final String BASE_URL = getBaseUrl();
}
