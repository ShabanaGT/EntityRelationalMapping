package com.example.EntityRelationalMapping.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Applications {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    public int id;
    public String status;
    public String position;
    @ManyToOne
    @JoinColumn(name = "userId",nullable=false)
    @JsonIgnore
    private User user;
    public void setUser(User user){
        this.user=user;
    }

}
