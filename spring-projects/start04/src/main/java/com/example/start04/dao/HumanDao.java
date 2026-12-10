package com.example.start04.dao;

import com.example.start04.dto.HumanDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;

@Mapper
public interface HumanDao {
    void humanInsert(HumanDto humanDto);
    ArrayList<HumanDto> humanSelectAll();
    HumanDto humanSelectName(@Param("name") String name);
    void humanDelete(int id);
    void humanUpdate(HumanDto humanDto);
}
