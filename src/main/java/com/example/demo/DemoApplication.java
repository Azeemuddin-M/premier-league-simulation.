package com.example.demo;

import com.example.demo.model.Player;
import com.example.demo.model.Team;
import com.example.demo.repository.PlayerRepository;
import com.example.demo.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(TeamRepository teamRepo, PlayerRepository playerRepo) {
        return (args) -> {
            // 1. Clear the database (Delete players first to avoid foreign key errors)
            playerRepo.deleteAll();
            teamRepo.deleteAll();

            // ==========================================
            // 2. CREATE TEAMS (The 2025-26 League)
            // ==========================================
            Team city = new Team("Manchester City", "Premier League", "https://crests.football-data.org/65.png", 1);
            Team arsenal = new Team("Arsenal", "Premier League", "https://crests.football-data.org/57.png", 2);
            Team united = new Team("Manchester United", "Premier League", "https://crests.football-data.org/66.png", 3);
            Team liverpool = new Team("Liverpool", "Premier League", "https://crests.football-data.org/64.png", 4);
            Team chelsea = new Team("Chelsea", "Premier League", "https://crests.football-data.org/61.png", 5);

            // Save Teams first so they get IDs
            teamRepo.saveAll(List.of(city, arsenal, united, liverpool, chelsea));

            // ==========================================
            // 3. HIRE PLAYERS (Your Future Transfers)
            // ==========================================

            // --- MANCHESTER CITY (Post-KDB Era) ---
            List<Player> cityPlayers = List.of(
                    new Player("Erling Haaland", "Forward", city),
                    new Player("Oscar Bobb", "Forward", city),
                    new Player("Rayan Cherki", "Forward", city),
                    new Player("Savinho", "Forward", city),
                    new Player("Tijjani Reijnders", "Midfield", city),
                    new Player("Rodri", "Midfield", city),
                    new Player("Phil Foden", "Midfield", city),
                    new Player("Bernardo Silva", "Midfield", city),
                    new Player("Ruben Dias", "Defender", city),
                    new Player("Josko Gvardiol", "Defender", city),
                    new Player("Stefan Ortega", "Goalkeeper", city)
            );

            // --- ARSENAL (The Gyökeres Era) ---
            List<Player> arsenalPlayers = List.of(
                    new Player("Bukayo Saka", "Forward", arsenal),
                    new Player("Viktor Gyökeres", "Forward", arsenal),
                    new Player("Gabriel Martinelli", "Forward", arsenal),
                    new Player("Martin Odegaard", "Midfield", arsenal),
                    new Player("Declan Rice", "Midfield", arsenal),
                    new Player("Mikel Merino", "Midfield", arsenal),
                    new Player("William Saliba", "Defender", arsenal),
                    new Player("Gabriel Magalhaes", "Defender", arsenal),
                    new Player("Riccardo Calafiori", "Defender", arsenal),
                    new Player("David Raya", "Goalkeeper", arsenal)
            );

            // --- MANCHESTER UNITED (Amorim Rebuild) ---
            List<Player> unitedPlayers = List.of(
                    new Player("Benjamin Sesko", "Forward", united),
                    new Player("Bryan Mbeumo", "Forward", united),
                    new Player("Bruno Fernandes", "Midfield", united),
                    new Player("Kobbie Mainoo", "Midfield", united),
                    new Player("Manuel Ugarte", "Midfield", united),
                    new Player("Lisandro Martinez", "Defender", united),
                    new Player("Matthijs de Ligt", "Defender", united),
                    new Player("Leny Yoro", "Defender", united),
                    new Player("Senne Lammens", "Goalkeeper", united)
            );

            // --- LIVERPOOL (Wirtz Signed) ---
            List<Player> liverpoolPlayers = List.of(
                    new Player("Mohamed Salah", "Forward", liverpool),
                    new Player("Florian Wirtz", "Forward", liverpool),
                    new Player("Cody Gakpo", "Forward", liverpool),
                    new Player("Alexis Mac Allister", "Midfield", liverpool),
                    new Player("Dominik Szoboszlai", "Midfield", liverpool),
                    new Player("Trent Alexander-Arnold", "Defender", liverpool),
                    new Player("Virgil van Dijk", "Defender", liverpool),
                    new Player("Alisson Becker", "Goalkeeper", liverpool)
            );

            // --- CHELSEA (Garnacho Shock Move) ---
            List<Player> chelseaPlayers = List.of(
                    new Player("Cole Palmer", "Forward", chelsea),
                    new Player("Alejandro Garnacho", "Forward", chelsea),
                    new Player("Christopher Nkunku", "Forward", chelsea),
                    new Player("Enzo Fernandez", "Midfield", chelsea),
                    new Player("Moises Caicedo", "Midfield", chelsea),
                    new Player("Levi Colwill", "Defender", chelsea),
                    new Player("Reece James", "Defender", chelsea),
                    new Player("Robert Sanchez", "Goalkeeper", chelsea)
            );

            // 4. Save ALL Players
            playerRepo.saveAll(cityPlayers);
            playerRepo.saveAll(arsenalPlayers);
            playerRepo.saveAll(unitedPlayers);
            playerRepo.saveAll(liverpoolPlayers);
            playerRepo.saveAll(chelseaPlayers);

            System.out.println("--------------------------------");
            System.out.println("✅ 2026 FUTURE SQUADS LOADED SUCCESSFULLY");
            System.out.println("--------------------------------");
        };
    }
}