package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.Applications;
import com.example.EntityRelationalMapping.Models.User;
import com.example.EntityRelationalMapping.Repository.ApplicationRepository;
import com.example.EntityRelationalMapping.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AppServiceImpl implements ApplicationService{
    @Autowired
    UserRepository userRepo;
    @Autowired
    ApplicationRepository appRepo;

    @Override
    public Applications addAppln(int userId, Applications application) {
     Optional<User> optUser=userRepo.findById(userId);
     if(optUser.isPresent()){
         User user=optUser.get();
         application.setUser(user);
         return appRepo.save(application);
     }
else
    throw new RuntimeException("No user found in "+userId);
    }
}
