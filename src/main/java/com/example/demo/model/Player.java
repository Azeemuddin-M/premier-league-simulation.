package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
@NoArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String position;

    // The Relationship: Many Players -> One Team
    @ManyToOne
    @JoinColumn(name = "team_id")
    @JsonIgnore // Prevents errors when converting to JSON
    private Team team;

    public Player(String name, String position, Team team) {
        this.name = name;
        this.position = position;
        this.team = team;
    }
}