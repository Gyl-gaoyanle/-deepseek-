package com.gym.mapper;

import com.gym.pojo.Equipment;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EquipmentMapper {

    Integer selectTotalCount();

    List<Equipment> findAll();

    Equipment selectById(Integer equipmentId);

    Boolean insertEquipment(Equipment equipment);

    Boolean deleteById(Integer equipmentId);

    Boolean updateEquipment(Equipment equipment);
}
