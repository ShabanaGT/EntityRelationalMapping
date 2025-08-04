package com.example.EntityRelationalMapping.Repository;

import com.example.EntityRelationalMapping.Models.Applications;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Applications,Integer> {
}
