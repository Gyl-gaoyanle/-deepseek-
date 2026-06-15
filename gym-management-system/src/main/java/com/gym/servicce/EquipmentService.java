package com.gym.servicce;

import com.gym.pojo.Equipment;

import java.util.List;

public interface EquipmentService {

    Integer selectTotalCount();

    List<Equipment> findAll();

    Equipment selectById(Integer equipmentId);

    Boolean insertEquipment(Equipment equipment);

    Boolean deleteById(Integer equipmentId);

    Boolean updateEquipment(Equipment equipment);
}
