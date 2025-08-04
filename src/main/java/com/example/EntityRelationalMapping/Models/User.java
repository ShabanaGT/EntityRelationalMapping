package com.example.EntityRelationalMapping.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name="User")
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    public int id;
    public String name;
    public String email;
    public String status;
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    public Resume resume;

    @OneToMany
    ArrayList<Applications> applications=new ArrayList<>();

    public Resume getResume() {
        return resume;
    }
    public void setResume(Resume res){
        this.resume=res;
    }


}
