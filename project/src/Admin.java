//admin
import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class Admin {
    private Connection conn;
    
    public Admin() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Admin Username:");
        String username = scanner.next();
        System.out.println("Enter Password:");
        String password = scanner.next();

        String query = "SELECT * FROM Admin WHERE username = ? AND password = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("Login successful.");
                adminMenu();
            } else {
                System.out.println("Invalid credentials.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void adminMenu() {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("1. Add Flight");
            System.out.println("2. View Flights");
            System.out.println("3. Remove Flight");
            System.out.println("4. Update Flight");
            System.out.println("5. Add Pilot");
            System.out.println("6. View Pilots");
            System.out.println("7. Remove Pilot");
            System.out.println("8. Update Pilot");
            System.out.println("9. Add Passenger");
            System.out.println("10. View Passengers");
            System.out.println("11. Remove Passenger");
            System.out.println("12. Update Passenger");
            System.out.println("13. Generate Passenger Report");
            System.out.println("14. show booking details");
            System.out.println("15. Exit");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    addFlight();
                    break;
                case 2:
                    viewFlights();
                    break;
                case 3:
                    removeFlight();
                    break;
                case 4:
                    updateFlight();
                    break;
                case 5:
                    addPilot();
                    break;
                case 6:
                    viewPilots();
                    break;
                case 7:
                    removePilot();
                    break;
                case 8:
                    updatePilot();
                    break;
                case 9:
                    addPassenger();
                    break;
                case 10:
                    viewPassengers();
                    break;
                case 11:
                    removePassenger();
                    break;
                case 12:
                    updatePassenger();
                    break;
                case 13:
                    generatePassengerReport();
                   // generateFlightReport();
                    break;
                    case 14:
                    showBookingDetails();
                    break;
                case 15:
                    System.out.println("Exiting Admin Menu.");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addFlight() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Flight Name:");
        String flightName = scanner.next();
        System.out.println("Enter Source:");
        String source = scanner.next();
        System.out.println("Enter Destination:");
        String destination = scanner.next();
        System.out.println("Enter Departure Time:");
        String departureTime = scanner.next();
        System.out.println("Enter Arrival Time:");
        String arrivalTime = scanner.next();
        System.out.println("Enter Seat Capacity:");
        int seatCapacity = scanner.nextInt();
        System.out.println("Enter price");
        double price=scanner.nextDouble();

        Flight flight = new Flight(null, flightName, source, destination, departureTime, arrivalTime, seatCapacity,price);
        flight.addFlight(conn);
    }

    private void viewFlights() {
        Flight flight = new Flight();
      //  List<Flight> flights = flight.viewFlights();
      flight.viewFlights();

      /*  for (Flight f : flights) {
            System.out.println("Flight ID: " + f.getFlightId() + ", Name: " + f.getFlightName() + 
                               ", Source: " + f.getSource() + ", Destination: " + f.getDestination());
        } */
    }

    private void removeFlight() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Flight ID to remove:");
        int flightId = scanner.nextInt();

        Flight flight = new Flight();
        flight.removeFlight(flightId);
    }

    private void updateFlight() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Flight ID to update:");
        int flightId = scanner.nextInt();
        System.out.println("Enter New Flight Name:");
        String newFlightName = scanner.next();
        System.out.println("Enter New Source:");
        String newSource = scanner.next();
        System.out.println("Enter New Destination:");
        String newDestination = scanner.next();
        System.out.println("Enter New Departure Time:");
        String newDepartureTime = scanner.next();
        System.out.println("Enter New Arrival Time:");
        String newArrivalTime = scanner.next();
        System.out.println("Enter New Seat Capacity:");
        int newSeatCapacity = scanner.nextInt();
        System.out.println("Enter new price");
        double newprice=scanner.nextDouble();

        Flight flight = new Flight();
        flight.updateFlight(flightId, newFlightName, newSource, newDestination, newDepartureTime, newArrivalTime, newSeatCapacity,newprice);
    }

    private void addPilot() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Pilot Name:");
        String pilotName = scanner.next();
        System.out.println("Enter Years of Experience:");
        int experienceYears = scanner.nextInt();
        System.out.println("Enter License Number:");
        String licenseNumber = scanner.next();

        Pilot pilot = new Pilot(null, pilotName, experienceYears, licenseNumber);
        pilot.addPilot(conn);
    }

    private void viewPilots() {
        Pilot pilot = new Pilot();
        List<Pilot> pilots = pilot.viewPilots();

        for (Pilot p : pilots) {
            System.out.println("Pilot ID: " + p.getPilotId() + ", Name: " + p.getPilotName() + 
                               ", Experience: " + p.getExperienceYears() + " years, License: " + p.getLicenseNumber());
        }
    }

    private void removePilot() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Pilot ID to remove:");
        int pilotId = scanner.nextInt();

        Pilot pilot = new Pilot();
        pilot.removePilot(pilotId);
    }

    private void updatePilot() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Pilot ID to update:");
        int pilotId = scanner.nextInt();
        System.out.println("Enter New Pilot Name:");
        String newPilotName = scanner.next();
        System.out.println("Enter New Years of Experience:");
        int newExperienceYears = scanner.nextInt();
        System.out.println("Enter New License Number:");
        String newLicenseNumber = scanner.next();

        Pilot pilot = new Pilot();
        pilot.updatePilot(pilotId, newPilotName, newExperienceYears, newLicenseNumber);
    }

    private void addPassenger() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Passenger Name:");
        String name = scanner.next();
        System.out.println("Enter Email:");
        String email = scanner.next();
        System.out.println("Enter Phone:");
        String phone = scanner.next();
        System.out.println("Enter Passport Number:");
        String passportNumber = scanner.next();

        Passenger passenger = new Passenger(null, name, email, phone, passportNumber);
        passenger.addPassenger(conn);
    }

    private void viewPassengers() {
        Passenger passenger = new Passenger();
        List<Passenger> passengers = passenger.viewPassengers();

     /*    for (Passenger p : passengers) {
            System.out.println("Passenger ID: " + p.getPassengerId() + ", Name: " + p.getName() + 
                               ", Email: " + p.getEmail() + ", Phone: " + p.getPhone() + 
                               ", Passport: " + p.getPassportNumber());
        }  */
    }

    private void removePassenger() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Passenger ID to remove:");
        int passengerId = scanner.nextInt();

        Passenger passenger = new Passenger();
        passenger.removePassenger(passengerId);
    }

    private void updatePassenger() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Passenger ID to update:");
        int passengerId = scanner.nextInt();
        System.out.println("Enter New Name:");
        String newName = scanner.next();
        System.out.println("Enter New Email:");
        String newEmail = scanner.next();
        System.out.println("Enter New Phone:");
        String newPhone = scanner.next();
        System.out.println("Enter New Passport Number:");
        String newPassportNumber = scanner.next();

        Passenger passenger = new Passenger();
        passenger.updatePassenger(passengerId, newName, newEmail, newPhone, newPassportNumber);
    }

    private void generatePassengerReport() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter filename for the report:");
        String filename = scanner.next();

        Passenger passenger = new Passenger();
        passenger.generatePassengerReport(filename);
    }
  
    private void showBookingDetails() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Booking ID to view details:");
        int bookingId = scanner.nextInt();
    
        String query = "SELECT b.booking_id, f.flight_name, f.source, f.destination, f.departure_time, f.arrival_time, " +
                       "p.name AS passenger_name, p.email, p.phone, p.passport_number, s.seat_number " +
                       "FROM Booking b " +
                       "JOIN Flight f ON b.flight_id = f.flight_id " +
                       "JOIN Passenger p ON b.passenger_id = p.passenger_id " +
                       "JOIN Seats s ON b.flight_id = s.flight_id " +
                       "WHERE b.booking_id = ?";
    
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, bookingId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Print table header
                    System.out.println("+---------------------+------------------------------+");
                    System.out.printf("| %-20s | %-25s |\n", "Booking", "details");
                    System.out.println("+---------------------+-------------------------------+");
    
                    // Print table rows with data
                    System.out.printf("| %-20s | %-25d |\n", "Booking ID", rs.getInt("booking_id"));
                    System.out.printf("| %-20s | %-25s |\n", "Flight Name", rs.getString("flight_name"));
                    System.out.printf("| %-20s | %-25s |\n", "Source", rs.getString("source"));
                    System.out.printf("| %-20s | %-25s |\n", "Destination", rs.getString("destination"));
                    System.out.printf("| %-20s | %-25s |\n", "Departure Time", rs.getString("departure_time"));
                    System.out.printf("| %-20s | %-25s |\n", "Arrival Time", rs.getString("arrival_time"));
                    System.out.printf("| %-20s | %-25s |\n", "Passenger Name", rs.getString("passenger_name"));
                    System.out.printf("| %-20s | %-25s |\n", "Email", rs.getString("email"));
                    System.out.printf("| %-20s | %-25s |\n", "Phone", rs.getString("phone"));
                    System.out.printf("| %-20s | %-25s |\n", "Passport Number", rs.getString("passport_number"));
                    System.out.printf("| %-20s | %-25s |\n", "Seat Number", rs.getString("seat_number"));
    
                    // Print table footer
                    System.out.println("+---------------------+---------------------------+");
                } else {
                    System.out.println("No booking found with ID: " + bookingId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
}

