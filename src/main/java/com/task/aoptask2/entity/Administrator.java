package com.task.aoptask2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Administrator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true,nullable = false)
    private User user;

}
