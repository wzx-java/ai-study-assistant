package com.wzx.aistudy.entity;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "sys_user")
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(length = 50)
    private String nickname;

    @Column(length = 100)
    private String email;

    private String avatar;

    @Column(nullable = false)
    private Integer status;

}