package com.Service;

import com.Entity.Staff;
import com.Repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService {

    @Autowired
    StaffRepository sresp;

    public String addstaff(Staff s){
        sresp.save(s);
        return "Staff record added successfully";
    }

    public List<Staff> findallstaff(){
        return   sresp.findAll();
    }

}