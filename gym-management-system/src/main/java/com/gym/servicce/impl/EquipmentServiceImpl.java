package com.gym.servicce.impl;

import com.gym.mapper.EquipmentMapper;
import com.gym.pojo.Equipment;
import com.gym.servicce.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    @Autowired
    private EquipmentMapper equipmentMapper;

    @Override
    public Integer selectTotalCount() {
        return equipmentMapper.selectTotalCount();
    }

    @Override
    public List<Equipment> findAll() {
        return equipmentMapper.findAll();
    }

    @Override
    public Equipment selectById(Integer equipmentId) {
        return equipmentMapper.selectById(equipmentId);
    }

    @Override
    public Boolean insertEquipment(Equipment equipment) {
        return equipmentMapper.insertEquipment(equipment);
    }

    @Override
    public Boolean deleteById(Integer equipmentId) {
        return equipmentMapper.deleteById(equipmentId);
    }

    @Override
    public Boolean updateEquipment(Equipment equipment) {
        return equipmentMapper.updateEquipment(equipment);
    }
}
