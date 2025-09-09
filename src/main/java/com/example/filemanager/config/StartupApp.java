 package com.example.filemanager.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupApp implements CommandLineRunner {
    @Override
    public void run(String... args) {
        // No need to create folders for Cloudinary
        System.out.println("Cloudinary file manager started.");
    }
}
