//flight 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Flight {
    private String flightId;
    
    private String flightName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int seatCapacity;
    private double price;

    private Connection conn;

    public Flight(String flightId, String flightName, String source, String destination, String departureTime,
            String arrivalTime, int seatCapacity,double price, Connection conn) {
        this.flightId = flightId;
        this.flightName = flightName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.seatCapacity = seatCapacity;
        this.price=price;
        this.conn = conn;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public String getFlightName() {
        return flightName;
    }

    public void setFlightName(String flightName) {
        this.flightName = flightName;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public void setSeatCapacity(int seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    public Connection getConn() {
        return conn;
    }

    public void setConn(Connection conn) {
        this.conn = conn;
    }

    public Flight() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Flight(String flightId, String flightName, String source, String destination, String departureTime, String arrivalTime, int seatCapacity,double  price) {
        this.flightId = flightId;
        this.flightName = flightName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.seatCapacity = seatCapacity;
        this.price=price;
    }

    public void addFlight(Connection conn) {
        String query = "INSERT INTO Flight (flight_name, source, destination, departure_time, arrival_time, seat_capacity,price) VALUES (?, ?, ?, ?, ?, ?,?)";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, flightName);
            stmt.setString(2, source);
            stmt.setString(3, destination);
            stmt.setString(4, departureTime);
            stmt.setString(5, arrivalTime);
            stmt.setInt(6, seatCapacity);
            stmt.setDouble(7, price);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Flight added successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /*public List<Flight> viewFlights() {
        String query = "SELECT * FROM Flight";
        List<Flight> flights = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Flight flight = new Flight(rs.getString("flight_id"), rs.getString("flight_name"), rs.getString("source"), rs.getString("destination"), rs.getString("departure_time"), rs.getString("arrival_time"), rs.getInt("seat_capacity"));
                flights.add(flight);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flights;
    }  */

  /*   public List<Flight> viewFlights() {
    String query = "SELECT * FROM Flight";
    List<Flight> flights = new ArrayList<>();

    try (PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+------------+");
        System.out.println("| Flight_ID | Flight_Name | Source    | Destination  | Departure_Time | Arrival_Time | Seat_Capacity | price      |");
        System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+-------------+");

        while (rs.next()) {
            Flight flight = new Flight(
                    rs.getString("flight_id"),
                    rs.getString("flight_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getString("departure_time"),
                    rs.getString("arrival_time"),
                    rs.getInt("seat_capacity"),
                    rs.getDouble(8)
            );
            flights.add(flight);
            System.out.printf("| %-9s | %-11s | %-10s | %-12s | %-12s | %-12s | %-14d | %-12s |\n",
                    rs.getString("flight_id"),
                    rs.getString("flight_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getString("departure_time"),
                    rs.getString("arrival_time"),
                    rs.getInt("seat_capacity"),
                    rs.getDouble("price")
            );
        }

        System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+");

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return flights;
}  */
public void viewFlights() {
    String query = "SELECT * FROM Flight";
    DoublyNode head = null;
    DoublyNode tail = null;

    try (PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        // Print table header
        System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+-------------+");
        System.out.println("| Flight_ID | Flight_Name | Source    | Destination  | Departure_Time | Arrival_Time | Seat_Capacity | Price       |");
        System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+-------------+");

        while (rs.next()) {
            Flight flight = new Flight(
                    rs.getString("flight_id"),
                    rs.getString("flight_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getString("departure_time"),
                    rs.getString("arrival_time"),
                    rs.getInt("seat_capacity"),
                    rs.getDouble("price")
            );

            // Create a new doubly linked node
            DoublyNode newNode = new DoublyNode(flight);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }

            // Print flight details
            System.out.printf("| %-9s | %-11s | %-9s | %-12s | %-14s | %-12s | %-13d | %-14.2f |\n",
                    flight.getFlightId(),
                    flight.getFlightName(),
                    flight.getSource(),
                    flight.getDestination(),
                    flight.getDepartureTime(),
                    flight.getArrivalTime(),
                    flight.getSeatCapacity(),
                    flight.getPrice()
            );
        }

        System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+-------------+");

        // Optional: Traverse the list backwards
        if (head != null) {
            System.out.println("Traversing the list backwards:");
            DoublyNode current = tail;
            while (current != null) {
                Flight flight = current.flight;
                System.out.printf("| %-9s | %-11s | %-9s | %-12s | %-14s | %-12s | %-13d | %-14.2f |\n",
                        flight.getFlightId(),
                        flight.getFlightName(),
                        flight.getSource(),
                        flight.getDestination(),
                        flight.getDepartureTime(),
                        flight.getArrivalTime(),
                        flight.getSeatCapacity(),
                        flight.getPrice()
                );
                current = current.prev;
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    public void removeFlight(int flightId) {
        String query = "DELETE FROM Flight WHERE flight_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, flightId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Flight removed successfully.");
            } else {
                System.out.println("Flight not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateFlight(int flightId, String newFlightName, String newSource, String newDestination, String newDepartureTime, String newArrivalTime, int newSeatCapacity,double newprice) {
        String query = "UPDATE Flight SET flight_name = ?, source = ?, destination = ?, departure_time = ?, arrival_time = ?, seat_capacity = ?,price=? WHERE flight_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, newFlightName);
            stmt.setString(2, newSource);
            stmt.setString(3, newDestination);
            stmt.setString(4, newDepartureTime);
            stmt.setString(5, newArrivalTime);
            stmt.setInt(6, newSeatCapacity);
            stmt.setInt(7, flightId);
            stmt.setDouble(8, newprice);


            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Flight updated successfully.");
            } else {
                System.out.println("Flight not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void generatePassengerReport(String filename) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'generatePassengerReport'");
    }

   
}

class DoublyNode {
    Flight flight;
    DoublyNode next;
    DoublyNode prev;

    DoublyNode(Flight flight) {
        this.flight = flight;
        this.next = null;
        this.prev = null;
    }
}
