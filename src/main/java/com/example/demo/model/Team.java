package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor; // <--- This fixes your error
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "teams")
@AllArgsConstructor // <--- This creates the constructor for (name, league, logo, rank)
@NoArgsConstructor  // <--- This creates the empty constructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String league;

    private String logoUrl;

    private int ranking;

    // We need a special constructor without ID because the Database creates the ID, not us.
    public Team(String name, String league, String logoUrl, int ranking) {
        this.name = name;
        this.league = league;
        this.logoUrl = logoUrl;
        this.ranking = ranking;
    }

    // ... existing fields (id, name, etc) ...


    // One Team has Many Players
    // "mappedBy" tells Spring: "Go look at the 'team' field in the Player class to figure this out."
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private java.util.List<Player> players;
}