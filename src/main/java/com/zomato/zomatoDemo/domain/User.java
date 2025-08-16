package com.zomato.zomatoDemo.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "ZOMATO_USERS")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String userId;

    private String userName;

    private String userPassword;

    private String email;

    private LocalDateTime createdTime;

    private String createdBy;


}
