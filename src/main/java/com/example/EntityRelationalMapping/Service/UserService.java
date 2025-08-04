package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.User;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface UserService {

    User createUser(User user);
    List<User> getUser();
    Iterable<User> getPage(int page,int size);
    List<User> getByStatus(String status);
    List<User> orderNamesbyStatus(String Status);
}
