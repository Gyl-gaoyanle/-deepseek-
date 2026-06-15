package com.gym.controller;

import com.gym.pojo.Equipment;
import com.gym.servicce.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/equipment")
public class ApiEquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @GetMapping("/selEquipment")
    public Map<String, Object> selectEquipment() {
        List<Equipment> equipmentList = equipmentService.findAll();
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("equipmentList", equipmentList);
        return resp;
    }

    @PostMapping("/addEquipment")
    public ResponseEntity<Map<String, Object>> addEquipment(Equipment equipment) {
        if (equipment.getEquipmentStatus() == null || equipment.getEquipmentStatus().isEmpty()) {
            equipment.setEquipmentStatus("正常");
        }
        equipmentService.insertEquipment(equipment);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/delEquipment")
    public ResponseEntity<Map<String, Object>> deleteEquipment(Integer equipmentId) {
        equipmentService.deleteById(equipmentId);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @PutMapping("/updateEquipment")
    public ResponseEntity<Map<String, Object>> updateEquipment(Equipment equipment) {
        equipmentService.updateEquipment(equipment);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/toUpdateEquipment")
    public Map<String, Object> toUpdateEquipment(Integer equipmentId) {
        Equipment equipment = equipmentService.selectById(equipmentId);
        HashMap<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("equipment", equipment);
        return resp;
    }
}
