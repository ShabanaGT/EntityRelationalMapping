package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.Applications;
import com.example.EntityRelationalMapping.Repository.ApplicationRepository;

public interface ApplicationService {
    public Applications addAppln(int userId,Applications application);
}
