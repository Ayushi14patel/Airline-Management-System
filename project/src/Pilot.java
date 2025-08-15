//pilot 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Pilot {
    private String pilotId;
    private String pilotName;
    private int experienceYears;
    private String licenseNumber;

    private Connection conn;

    public Pilot() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Pilot(String pilotId, String pilotName, int experienceYears, String licenseNumber) {
        this.pilotId = pilotId;
        this.pilotName = pilotName;
        this.experienceYears = experienceYears;
        this.licenseNumber = licenseNumber;
    }

    public void addPilot(Connection conn)
 {
        String query = "INSERT INTO Pilot (pilot_name, experience_years, license_number) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, pilotName);
            stmt.setInt(2, experienceYears);
            stmt.setString(3, licenseNumber);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Pilot added successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Pilot> viewPilots() {
        String query = "SELECT * FROM Pilot";
        List<Pilot> pilots = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

                System.out.println("+------------+----------------------+-----------------+--------------------+");
                System.out.println("| Pilot_ID   | Pilot_Name           | Experience_Years| License_Number     |");
                System.out.println("+------------+----------------------+-----------------+--------------------+");
        
            while (rs.next()) {
                Pilot pilot = new Pilot(rs.getString("pilot_id"), rs.getString("pilot_name"), rs.getInt("experience_years"), rs.getString("license_number"));
                pilots.add(pilot);

                System.out.printf("| %-10s | %-20s | %-15d | %-18s |%n",
                pilot.getPilotId(),
                pilot.getPilotName(),
                pilot.getExperienceYears(),
                pilot.getLicenseNumber()
            );
            }
            System.out.println("+------------+----------------------+-----------------+--------------------+");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pilots;
    }

    public void removePilot(int pilotId) {
        String query = "DELETE FROM Pilot WHERE pilot_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, pilotId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Pilot removed successfully.");
            } else {
                System.out.println("Pilot not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePilot(int pilotId, String newPilotName, int newExperienceYears, String newLicenseNumber) {
        String query = "UPDATE Pilot SET pilot_name = ?, experience_years = ?, license_number = ? WHERE pilot_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, newPilotName);
            stmt.setInt(2, newExperienceYears);
            stmt.setString(3, newLicenseNumber);
            stmt.setInt(4, pilotId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Pilot updated successfully.");
            } else {
                System.out.println("Pilot not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String getPilotId() {
        // TODO Auto-generated method stub
       return pilotId;
    }



    String getPilotName() {
        return pilotName;
    }

    public int getExperienceYears() {
        // TODO Auto-generated method stub
        return experienceYears;
    }

    public String getLicenseNumber() {
        // TODO Auto-generated method stub
        return  licenseNumber;
        
    }
}

