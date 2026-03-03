package com.smartbuilding.smartbuildingai.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import org.springframework.stereotype.Service;

import com.smartbuilding.smartbuildingai.model.AiResult;

@Service
public class PythonAIService {

    public AiResult analyzeImage(String imagePath) {  
        AiResult result = new AiResult();  
        // Initialize with default values to avoid nulls in UI
        result.bhk = "Processing Error";
        result.plotSuggestion = "Unknown";

        try {  
            // IMPORTANT: If "python" doesn't work, use full path like "C:/Python39/python.exe"
            ProcessBuilder pb = new ProcessBuilder(  
                    "python",  
                    "C:/Users/acer/Downloads/smartbuildingai/smartbuildingai/python-ai/ai_model.py",  
                    imagePath  
            );  
            
            pb.redirectErrorStream(true); // Merges error logs into the main output
            Process p = pb.start();  

            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));  
            String line = br.readLine();  
            
            System.out.println("PYTHON RAW OUTPUT: " + line);  

            if (line != null && line.contains(",")) {
                String[] data = line.split(",");  
                if (data.length >= 5) {
                    result.area = Integer.parseInt(data[0].trim());  
                    result.bhk = data[1].trim();  
                    result.floors = Integer.parseInt(data[2].trim());  
                    result.cost = Integer.parseInt(data[3].trim());  
                    result.plotSuggestion = data[4].trim();  
                }
            } else {
                System.err.println("Python script failed or returned invalid data: " + line);
            }

        } catch (Exception e) {  
            System.err.println("Critical Error in Java Service: " + e.getMessage());
            e.printStackTrace();  
        }  
        return result;  
    }
}