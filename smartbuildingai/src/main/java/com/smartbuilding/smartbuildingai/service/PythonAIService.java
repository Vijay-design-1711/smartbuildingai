package com.smartbuilding.smartbuildingai.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import org.springframework.stereotype.Service;

import com.smartbuilding.smartbuildingai.model.AiResult;

@Service
public class PythonAIService {

    public AiResult analyzeImage(String imagePath) {
        AiResult result = new AiResult();
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "python",
                    "python-ai/ai_model.py",
                    imagePath
            );
            Process p = pb.start();

            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line = br.readLine();

            // output format: area,bhk,floors,cost,plot
            String[] data = line.split(",");

            result.area = Integer.parseInt(data[0]);
            result.bhk = data[1];
            result.floors = Integer.parseInt(data[2]);
            result.cost = Integer.parseInt(data[3]);
            result.plotSuggestion = data[4];

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}