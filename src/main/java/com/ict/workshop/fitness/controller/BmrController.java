package com.ict.workshop.fitness.controller;

import com.ict.workshop.fitness.dto.BmrRequest;
import com.ict.workshop.fitness.dto.BmrResponse;
import com.ict.workshop.fitness.model.BmrRecord;
import com.ict.workshop.fitness.service.BmrService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/fitness")
//@Tag(name = "BMR Calculator", description = "จัดการคำนวณค่า BMR และบันทึกประวัติค่า BMR")
public class BmrController {

    private final BmrService bmrService;

    // ใช้ Constructor Injection (IoC/DI Concept)
    public BmrController(BmrService bmrService) {
        this.bmrService = bmrService;
    }

    @GetMapping("/info")
    public Map<String, Object> getBmrInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("title", "Basal Metabolic Rate (BMR)");
        info.put("description", "อัตราการความต้องการเผาผลาญของร่างกายในชีวิตประจำวันพื้นฐาน");
        info.put("formula_used", "Mifflin-St Jeor Equation");
        info.put("note", "ค่าที่ได้เป็นเพียงการประมาณการเบื้องต้น");
        return info;
    }

    @PostMapping("/calculate-bmr")
    public BmrResponse getBmr(@RequestBody BmrRequest request) {
        double result = bmrService.calculateBmr(request);

        BmrResponse response = new BmrResponse();
        response.setBmr(result);
        response.setMessage("คำนวณค่า BMR สำเร็จ");

        return response;
    }
    @GetMapping("/history")
    public List<BmrRecord> getAllHistory(){
        return bmrService.getAllHistory();
    }

    @GetMapping("/history/{gender}")
    public List<BmrRecord> getAllGender(@PathVariable String gender){
        return bmrService.getAllByGender(gender);
    }

    @GetMapping("/history/{id}")
    public BmrRecord getHistoryById(@PathVariable Integer id){
        return bmrService.getHistoryById(id);
    }

    @DeleteMapping("delete/{id}")
    public Map<String, String> deleteHistory(@PathVariable Integer id){
        bmrService.delleteHistory(id);

        Map<String, String> response = new HashMap<>();
        response.put("Message","ลบidที่ "+id+" สำเร็จ");
        return response;
    }
}