package com.example.start04.service;

import com.example.start04.dao.HumanDao;
import com.example.start04.dto.HumanDto;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class HumanService {
    @Autowired
    private HumanDao humanDao;

    public void humanInsert(HumanDto humanDto){
        humanDao.humanInsert(humanDto);
    }

    public ArrayList<HumanDto> humanSelectAll(){
        return humanDao.humanSelectAll();
    }

    public HumanDto humanSelectName(String name){
        return humanDao.humanSelectName(name);
    }

    public void humanDelete(int id){
        humanDao.humanDelete(id);
    }

    public void humanUpdate(HumanDto humanDto){
        humanDao.humanUpdate(humanDto);
    }
}
