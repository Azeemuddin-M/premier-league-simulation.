package com.example.demo.controller;

import com.example.demo.model.Team;
import com.example.demo.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // Tells Spring: "This class handles web requests"
@CrossOrigin(origins = "http://localhost:5173") // Allow React (running on different port) to access this
public class TeamController {

    @Autowired
    private TeamRepository teamRepository; // We need the repository to talk to the DB

    // When someone visits http://localhost:8080/teams
    @GetMapping("/teams")
    public List<Team> getAllTeams() {
        return teamRepository.findAll(); // Fetch everything from the 'teams' table
    }
}