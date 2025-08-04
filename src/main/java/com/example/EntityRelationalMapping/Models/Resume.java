package com.example.EntityRelationalMapping.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
public class Resume {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    public int resId;

    public String content;
    public int getResId() {
        return resId;
    }

    public void setResId(int resId) {
        this.resId = resId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }


    public Resume() {
    }

    public Resume(int resId, String content, User user) {
        this.resId = resId;
        this.content = content;
        this.user = user;
    }

    @OneToOne
    @JoinColumn(name="userId",nullable=false)
    @JsonIgnore
    public User user;

    public void  setUser(User userObj){
        this.user=userObj;
    }
    public User getUser(){
      return user;
    }


}
