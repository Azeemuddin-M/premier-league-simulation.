import { useState, useEffect } from 'react'

function App() {
  const [teams, setTeams] = useState([])

  useEffect(() => {
    fetch('http://localhost:8080/teams')
      .then(response => response.json())
      .then(data => setTeams(data))
      .catch(error => console.error("Error fetching data:", error));
  }, [])

  return (
    <div style={{ padding: "20px", fontFamily: "Arial", backgroundColor: "#f0f2f5", minHeight: "100vh" }}>
      <h1 style={{ textAlign: "center", color: "#333", marginBottom: "30px" }}>⚽ Premier League 2026 Simulation</h1>

      {/* CHANGED: maxWidth is now "100%" so it fills the whole screen */}
      <div style={{ display: "grid", gridTemplateColumns: "repeat(auto-fit, minmax(300px, 1fr))", gap: "20px", maxWidth: "100%", margin: "0" }}>
        {teams.map(team => (
          <div key={team.id} style={{ background: "white", borderRadius: "10px", padding: "20px", boxShadow: "0 4px 8px rgba(0,0,0,0.1)" }}>

            {/* Header: Logo & Name */}
            <div style={{ display: "flex", alignItems: "center", marginBottom: "15px", borderBottom: "2px solid #f0f0f0", paddingBottom: "10px" }}>
                <img
                  src={team.logoUrl}
                  alt={team.name}
                  style={{ width: "60px", height: "60px", objectFit: "contain", marginRight: "15px" }}
                />
                <div>
                    <h2 style={{ margin: "0", fontSize: "1.4rem", color: "#222" }}>{team.name}</h2>
                    <span style={{ fontSize: "1rem", color: "#555", fontWeight: "bold" }}>Rank: {team.ranking}</span>
                </div>
            </div>

            {/* Squad List */}
            <h3 style={{ fontSize: "1.1rem", margin: "15px 0 10px 0", color: "#444" }}>Squad 25/26:</h3>
            <ul style={{ listStyle: "none", padding: 0, maxHeight: "250px", overflowY: "auto", border: "1px solid #eee", borderRadius: "5px" }}>
                {team.players.map(player => (
                    <li key={player.id} style={{ color: "#333", padding: "10px", borderBottom: "1px solid #eee", fontSize: "0.95rem", display: "flex", justifyContent: "space-between" }}>
                        <strong>{player.name}</strong>
                        <span style={{ color: "#666", fontSize: "0.85rem", fontStyle: "italic" }}>{player.position}</span>
                    </li>
                ))}
            </ul>

          </div>
        ))}
      </div>
    </div>
  )
}

export default App