package com.Service;

import com.DTO.UserDTO;
import com.Entity.User;
import com.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
    @Autowired
    UserRepository uresp;

    public String register(User u)
    {
        User existinguser=uresp.findByusername(u.getUsername());
        if(existinguser==null)
        {
            User existingstaff=uresp.findBystaffid(u.getStaffid());
            if(existingstaff==null)
            {
                u.setRole("Staff");
                uresp.save(u);
                return "Registration sucessful";
            }
            else
            {
                return "You already register with this staffid.please go for login";
            }
        }
        else
        {
            return "This is username is  already exist.please use another one";
        }
    }

    public User login(UserDTO userdto)
    {
        User existinguser=uresp.findByusername(userdto.getUsername());
        if(existinguser!=null)
        {
            if(existinguser.getPassword().equals(userdto.getPassword()))
            {
                return existinguser;
            }
            else
            {
                return null;
            }
        }
        else
        {
            return null;
        }
    }


}
