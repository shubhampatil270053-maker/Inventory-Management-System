package com.Controller;

import com.DTO.UserDTO;
import com.Entity.User;
import com.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class UserController
{
    @Autowired
    UserService service;
    @PostMapping("/register")
    public String register(@RequestBody User u)
    {
        return service.register(u);
    }
    @PostMapping("/login")
    public ResponseEntity<?>login(@RequestBody UserDTO userdto)
    {
        User existinguser=service.login(userdto);
        if(existinguser!=null)
        {
            return ResponseEntity.ok(existinguser);
        }
        else
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password");
        }
    }

}
