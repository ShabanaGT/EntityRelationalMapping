package com.example.EntityRelationalMapping.Controllers;

import com.example.EntityRelationalMapping.Models.Resume;
import com.example.EntityRelationalMapping.Service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")

public class ResumeController {

    @Autowired
    ResumeService resService;
    @PostMapping("/{id}/addResume")
    public ResponseEntity<?> addResume(@PathVariable int id, @RequestBody Resume res){
        return ResponseEntity.ok(resService.addResume(id,res));
    }
}
