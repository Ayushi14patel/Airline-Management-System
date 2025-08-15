//passenger 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Passenger {
    private String passengerId;
    private String name;
    private String email;
    private String phone;
    private String passportNumber;

    private Connection conn;

     public Passenger(String passengerId, String name, String email, String phone, String passportNumber,
            Connection conn) throws SQLException {
        this.passengerId = passengerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.passportNumber = passportNumber;
        this.conn = DatabaseConnection.getConnection(); 
    }

    public Passenger() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Passenger(String passengerId, String name, String email, String phone, String passportNumber) {
        this.passengerId = passengerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.passportNumber = passportNumber;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public Connection getConn() {
        return conn;
    }

    public void setConn(Connection conn) {
        this.conn = conn;
    }

    public void addPassenger(Connection conn) {
        String query = "INSERT INTO Passenger (name, email, phone, passport_number) VALUES (?, ?, ?, ?)";
    
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, passportNumber);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Passenger added successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   /*  public List<Passenger> viewPassengers() {
        String query = "SELECT * FROM Passenger";
        List<Passenger> passengers = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Passenger passenger = new Passenger(rs.getString("passenger_id"), rs.getString("name"), rs.getString("email"), rs.getString("phone"), rs.getString("passport_number"));
                passengers.add(passenger);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return passengers;
    }   */
    public List<Passenger> viewPassengers() {
        String query = "SELECT * FROM Passenger";
        List<Passenger> passengers = new ArrayList<>();
    
        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
    
            // Print table header
            System.out.println("+------------+----------+-------------+--------------+----------------+");
            System.out.println("|Passenger_id| name     | email       | phone        | passport_number|");
            System.out.println("+------------+----------+-------------+--------------+----------------+");
            // Fetch and print each passenger's details
            while (rs.next()) {
                Passenger passenger = new Passenger(rs.getString("passenger_id"), rs.getString("name"), rs.getString("email"), rs.getString("phone"), rs.getString("passport_number"));
                passengers.add(passenger);
    
                // Print the current passenger's data
                System.out.printf("| %-9s | %-11s | %-10s | %-12s | %-12s |\n",
                        passenger.getPassengerId(),
                        passenger.getName(),
                        passenger.getEmail(),
                        passenger.getPhone(),
                        passenger.getPassportNumber());
            }
            System.out.println("+------------+----------+-------------+--------------+----------------+");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    
        return passengers;
    }
    

    public void removePassenger(int passengerId) {
        String query = "DELETE FROM Passenger WHERE passenger_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, passengerId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Passenger removed successfully.");
            } else {
                System.out.println("Passenger not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
     
    
    
    public void updatePassenger(int passengerId, String newName, String newEmail, String newPhone, String newPassportNumber) {
        String query = "UPDATE Passenger SET name = ?, email = ?, phone = ?, passport_number = ? WHERE passenger_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, newName);
            stmt.setString(2, newEmail);
            stmt.setString(3, newPhone);
            stmt.setString(4, newPassportNumber);
            stmt.setInt(5, passengerId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Passenger updated successfully.");
            } else {
                System.out.println("Passenger not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void generatePassengerReport(String filename) {
        List<Passenger> passengers = viewPassengers();
        List<String> reportData = new ArrayList<>();

        for (Passenger passenger : passengers) {
            reportData.add("Passenger ID: " + passenger.passengerId);
            reportData.add("Name: " + passenger.name);
            reportData.add("Email: " + passenger.email);
            reportData.add("Phone: " + passenger.phone);
            reportData.add("Passport Number: " + passenger.passportNumber);
            reportData.add("---------------------------");
        }

        FileIO.generateReport(filename, reportData);
    }
    
    
    public String getPassengerId() {
        // TODO Auto-generated method stub
        return passengerId;

    }

    public String getName() {
        // TODO Auto-generated method stub
        return name;
    }
}

