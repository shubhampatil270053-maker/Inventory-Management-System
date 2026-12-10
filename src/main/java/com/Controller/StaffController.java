package com.Controller;

import com.Entity.Staff;
import com.Service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class StaffController {

    @Autowired
    StaffService service;

    @PostMapping("/addstaff")
    public String addstaff(@RequestBody Staff s){
        return service.addstaff(s);
    }

    @GetMapping("/findallstaff")
    public List<Staff> findallstaff(){
        return service.findallstaff();
    }

}