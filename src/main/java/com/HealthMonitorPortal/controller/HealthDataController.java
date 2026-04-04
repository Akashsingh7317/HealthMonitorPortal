package com.HealthMonitorPortal.controller;

import com.HealthMonitorPortal.entity.HealthDataEntity;
import com.HealthMonitorPortal.entity.UserEntity;
import com.HealthMonitorPortal.service.HealthDataService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Controller
public class HealthDataController {

    @Autowired
    private HealthDataService service;

    @PostMapping("/add-health-data")
    public String addHealthData(@ModelAttribute HealthDataEntity data,
                               HttpSession session) {

        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user != null) {
            data.setUser(user);
            data.setRecordedAt(LocalDateTime.now());
            service.saveHealthData(data);
            return "redirect:/index";
        }
        return "redirect:/login";
    }

    @GetMapping("/index")
    public String index(HttpSession session, Model model) {

        UserEntity user = (UserEntity) session.getAttribute("user");

        if (user != null) {

            List<HealthDataEntity> list = service.getHealthDataForUser(user);
            List<Map<String, String>> dataList = new ArrayList<>();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            for (HealthDataEntity data : list) {
                Map<String, String> map = new HashMap<>();
                map.put("metric", data.getHealthMetric());
                map.put("value", data.getDataValue());
                map.put("recordedAt", data.getRecordedAt().format(formatter));
                dataList.add(map);
            }

            model.addAttribute("healthData", dataList);
            return "index";
        }

        return "redirect:/login";
    }
}