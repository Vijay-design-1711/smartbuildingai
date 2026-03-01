package com.smartbuilding.smartbuildingai.controller;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.smartbuilding.smartbuildingai.model.AiResult;
import com.smartbuilding.smartbuildingai.service.PythonAIService;

@Controller
public class HomeController {

    @Autowired
    PythonAIService AiService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/analyze")
    public String analyze(@RequestParam("image") MultipartFile file, Model model) throws Exception {

        String path = "uploaded.jpg";
        file.transferTo(new File(path));

        AiResult result = AiService.analyzeImage(path);

        model.addAttribute("r", result);
        return "result";
    }
}