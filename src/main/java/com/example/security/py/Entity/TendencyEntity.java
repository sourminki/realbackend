package com.example.security.py.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tendency")
public class TendencyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nickname;

    private String morningNight;

    private int focus;

    private int maxFocus;

    private String sleep;

    private String rising;
}
