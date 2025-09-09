 package com.example.filemanager.controller;

import com.example.filemanager.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class ViewController {

    @Autowired
    private FileStorageService fileService;

    @GetMapping("/admin")
    public String adminPage(Model model) {
        model.addAttribute("files", fileService.getAllFiles());
        return "admin";
    }

    @PostMapping("/admin/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        fileService.storeFile(file);
        return "redirect:/admin";
    }

    @PostMapping("/admin/delete/{id}")
    public String deleteFile(@PathVariable Long id) throws IOException {
        fileService.deleteFile(id);
        return "redirect:/admin";
    }

    @GetMapping("/")
    public String userPage(Model model) {
        model.addAttribute("files", fileService.getAllFiles());
        return "user";
    }
}
