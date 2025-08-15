//booking 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.Queue;

public class Booking {
    private int bookingId;
    private int passengerId;
    private int flightId;
    private String seatNumber;
    private String bookingStatus;

    private Connection conn;

    public Booking() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Booking(int bookingId, int passengerId, int flightId, String seatNumber, String bookingStatus) {
        this.bookingId = bookingId;
        this.passengerId = passengerId;
        this.flightId = flightId;
        this.seatNumber = seatNumber;
        this.bookingStatus = bookingStatus;
    }

/*     public void bookFlight(int passengerId, int flightId, String seatNumber) {
        String query = "INSERT INTO Booking (passenger_id, flight_id, seat_number, booking_status) VALUES (?, ?, ?, 'CONFIRMED')";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, passengerId);
            stmt.setInt(2, flightId);
            stmt.setString(3, seatNumber);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Flight booked successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }  

    
    public void bookFlight(int passengerId, int flightId, String seatNumber) {
        // Check if the seat is available before booking
        if (!isSeatAvailable(flightId, seatNumber)) {
            System.out.println("Seat is not available. Please select another seat.");
            return;
        }
        
        String query = "INSERT INTO Booking (passenger_id, flight_id, seat_number) VALUES (?, ?, ?)";
        
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, passengerId);
            stmt.setInt(2, flightId);
            stmt.setString(3, seatNumber);
            int rowsAffected = stmt.executeUpdate();
        
            if (rowsAffected > 0) {
                System.out.println("Flight booked successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }  
    public void bookFlight(int passengerId, int flightId, String seatNumber) {
        // Check if the seat is available before booking
        if (!isSeatAvailable(flightId, seatNumber)) {
            System.out.println("Seat is not available. Please select another seat.");
            return;
        }
        
        String query = "INSERT INTO booking ( flight_id,passenger_id, seat_number, booking_status) VALUES (?, ?, ?, 'CONFIRMED')";
        
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(2, passengerId);
            stmt.setInt(1, flightId);
            stmt.setString(3, seatNumber); 
             // stmt.setString(4, bookingStatus);
            int rowsAffected = stmt.executeUpdate();
        
            if (rowsAffected > 0) {
                System.out.println("Flight booked successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
   /*  public void cancelBooking(int bookingId) {
        String query = "UPDATE Booking SET booking_status = 'CANCELLED' WHERE booking_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, bookingId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Booking cancelled successfully.");
            } else {
                System.out.println("Booking not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }  
    public void cancelBooking(int bookingId) {
        String query = "DELETE FROM Booking WHERE booking_id = ?";
    
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, bookingId);
    
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Booking cancelled successfully.");
            } else {
                System.out.println("Booking not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    */
    public void bookFlight(int passengerId, int flightId, String seatNumber) {
        String query = "INSERT INTO Booking (passenger_id, flight_id, seat_number, booking_status) VALUES (?, ?, ?, 'CONFIRMED')";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, passengerId);
            stmt.setInt(2, flightId);
            stmt.setString(3, seatNumber);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Flight booked successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void cancelBooking(int bookingId) {
        String query = "UPDATE Booking SET booking_status = 'CANCELLED' WHERE booking_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, bookingId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Booking cancelled successfully.");
            } else {
                System.out.println("Booking not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Queue<Booking> viewBookings(int passengerId) {
        String query = "SELECT * FROM Booking WHERE passenger_id = ?";
        Queue<Booking> bookings = new LinkedList<>();

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, passengerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking(rs.getInt("booking_id"), rs.getInt("passenger_id"), rs.getInt("flight_id"), rs.getString("seat_number"), rs.getString("booking_status"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bookings;
    }
}
