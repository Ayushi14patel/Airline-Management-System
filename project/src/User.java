//user
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class User {
    private Connection conn;

    public User() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

  /*   public void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter User Email:");
        String email = scanner.next();
        System.out.println("Enter Password:");
        String password = scanner.next();

        String query = "SELECT * FROM Passenger WHERE email = ? AND password = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("Login successful.");
                userMenu(rs.getInt("passenger_id"));
            } else {
                System.out.println("Invalid credentials.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void signup() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Email:");
        String email = scanner.next();
        System.out.println("Enter Password:");
        String password = scanner.next();
        System.out.println("Enter Name:");
        String name = scanner.next();
        System.out.println("Enter Phone:");
        String phone = scanner.next();

        String query = "INSERT INTO Passenger (email, password, name, phone) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, password);
            stmt.setString(3, name);
            stmt.setString(4, phone);
            stmt.executeUpdate();
            
            System.out.println("Signup successful. You can now login.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }  */

    public void createAccount() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Email:");
        String email = scanner.next();
        System.out.println("Enter Password:");
        String password = scanner.next();
        System.out.println("Enter Name:");
        String name = scanner.next();
        String phone;
        while (true) {
            System.out.println("Enter Phone:");
            phone = scanner.next();

            if (phone.length() == 10 && phone.chars().allMatch(Character::isDigit)) {
                //System.out.println("Phone number is valid.");
                break; // Exit the loop if the phone number is valid
            } else {
                System.out.println("Invalid phone number. It must be 10 digits long and contain only digits. Please try again.");
            }
        }
        
        String passportNumber;
        
        while (true) {
            System.out.print("Enter passport number: ");
            passportNumber = scanner.next();
            
            // Check if the passport number is exactly 9 characters long
            if (passportNumber.length() == 9) {
                boolean isValid = true;
                
                // Check if all characters are uppercase letters or digits
                for (char ch : passportNumber.toCharArray()) {
                    if (!Character.isUpperCase(ch) && !Character.isDigit(ch)) {
                        isValid = false;
                        break;
                    }
                }
                
                if (isValid) {
                    System.out.println("Passport number is valid.");
                    break; // Exit the loop if the passport number is valid
                } 
            } 
            else {
                System.out.println("Invalid passport number. It must contain only uppercase letters,exactly 9 characters long and digits.");
            }
        }
        
        String insertPassengerQuery = "INSERT INTO Passenger (name, email, phone, passport_number) VALUES (?, ?, ?, ?)";
        String insertUserQuery = "INSERT INTO authentication (email, password, passenger_id) VALUES (?, ?, ?)";

        try (PreparedStatement stmtPassenger = conn.prepareStatement(insertPassengerQuery, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement stmtUser = conn.prepareStatement(insertUserQuery)) {

            // Insert into Passenger table
            stmtPassenger.setString(1, name);
            stmtPassenger.setString(2, email);
            stmtPassenger.setString(3, phone);
            stmtPassenger.setString(4, passportNumber);
            stmtPassenger.executeUpdate();

            // Retrieve generated Passenger ID
            ResultSet rs = stmtPassenger.getGeneratedKeys();
            if (rs.next()) {
                int passengerId = rs.getInt(1);

                // Insert into authentication table
                stmtUser.setString(1, email);
                stmtUser.setString(2, password);
                stmtUser.setInt(3, passengerId);
                stmtUser.executeUpdate();

                System.out.println("Account created successfully. You can now login.");
            } else {
                System.out.println("Failed to retrieve generated Passenger ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter User Email:");
        String email = scanner.next();
        System.out.println("Enter Password:");
        String password = scanner.next();
    
        String query = "SELECT * FROM authentication WHERE LOWER(email) = LOWER(?) AND password = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("Login successful.");
                int passengerId = rs.getInt("passenger_id");
                userMenu(passengerId);
            } else {
                System.out.println("Invalid credentials.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void signup() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Email:");
        String email = scanner.next();
        System.out.println("Enter Password:");
        String password = scanner.next();
        System.out.println("Enter Name:");
        String name = scanner.next();
        System.out.println("Enter Phone:");
        String phone = scanner.next();
        System.out.println("Enter Passport Number:");
        String passportNumber = scanner.next();
    
        String insertPassengerQuery = "INSERT INTO Passenger (name, email, phone, passport_number) VALUES (?, ?, ?, ?)";
      String insertUserQuery = "INSERT INTO authentication (email, password, passenger_id) VALUES (?, ?, ?)";
    
        try (PreparedStatement stmtPassenger = conn.prepareStatement(insertPassengerQuery, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement stmtUser = conn.prepareStatement(insertUserQuery)) {
    
            // Insert into Passenger table
            stmtPassenger.setString(1, name);
            stmtPassenger.setString(2, email);
            stmtPassenger.setString(3, phone);
            stmtPassenger.setString(4, passportNumber);
            stmtPassenger.executeUpdate();
    
            // Retrieve generated Passenger ID
            ResultSet rs = stmtPassenger.getGeneratedKeys();
            if (rs.next()) {
                int passengerId = rs.getInt(1);
    
                // Insert into User table
                stmtUser.setString(1, email);
                stmtUser.setString(2, password);
                stmtUser.setInt(3, passengerId);
                stmtUser.executeUpdate();
    
                System.out.println("Signup successful. You can now login.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
        

    public void userMenu(int userId) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("1. View Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. Cancel Flight");
            System.out.println("4. Services");
            System.out.println("5. Payment Methods");
            System.out.println("6. Seat Selection");
            System.out.println("7. Exit");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    viewFlights();
                    break;
                case 2:
                    bookFlight(userId);
                    break;
                case 3:
                    cancelFlight(userId);
                    break;
                case 4:
                    services();
                    break;
                case 5:
                    //paymentMethods();
                    break;
                case 6:
                    seatSelection();
                    break;
                case 7:
                    System.out.println("Exiting User Menu.");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    
    double pricetopay;
    private void viewFlights() {
        String query = "SELECT * FROM Flight";
        
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            
            System.out.println("Available Flights:");

            System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+------------+");
            System.out.println("| Flight_ID | Flight_Name | Source    | Destination  | Departure_Time | Arrival_Time | Seat_Capacity | Price      |");
            System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+------------+");
    
            while (rs.next()) {
                int flightId = rs.getInt("flight_id");
                String flightName = rs.getString("flight_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");
                String departureTime = rs.getString("departure_time");
                String arrivalTime = rs.getString("arrival_time");
                double price=rs.getDouble("price");
                pricetopay=price;
              //  System.out.println("Flight ID: " + flightId + ", Flight: " + flightName + ", From: " + source + ", To: " + destination + ", Departure: " + departureTime + ", Arrival: " + arrivalTime);

                System.out.printf("| %-9s | %-11s | %-10s | %-12s | %-12s | %-12s | %-14s | %-12s |\n",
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
            System.out.println("+-----------+-------------+-----------+--------------+----------------+--------------+---------------+------------+");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


  /*   double amount;

    private void bookFlight(int userId) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Flight ID to book:");
        int flightId = scanner.nextInt();
        System.out.println("Enter Seat Number to book:");
        String seatNumber = scanner.next();
    
        // Retrieve flight price
        String flightPriceQuery = "SELECT price FROM Flight WHERE flight_id = ?";
        try (PreparedStatement flightPriceStmt = conn.prepareStatement(flightPriceQuery)) {
            flightPriceStmt.setInt(1, flightId);
            ResultSet rs = flightPriceStmt.executeQuery();
    
            if (rs.next()) {
                pricetopay = rs.getDouble("price");
            } else {
                System.out.println("Flight not found.");
                return;
            }
    
            // Check seat availability
            String checkSeatQuery = "SELECT * FROM Seats WHERE flight_id = ? AND seat_number = ? AND is_booked = 0";
            try (PreparedStatement checkSeatStmt = conn.prepareStatement(checkSeatQuery)) {
                checkSeatStmt.setInt(1, flightId);
                checkSeatStmt.setString(2, seatNumber);
                ResultSet seatRs = checkSeatStmt.executeQuery();
    
                if (seatRs.next()) {
                    // Seat is available, proceed to book
                    String bookSeatQuery = "INSERT INTO Booking (passenger_id, flight_id, seat_number, booking_date) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement bookSeatStmt = conn.prepareStatement(bookSeatQuery)) {
                        bookSeatStmt.setInt(1, userId);
                        bookSeatStmt.setInt(2, flightId);
                        bookSeatStmt.setString(3, seatNumber);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                        String bookingDate = LocalDateTime.now().format(formatter);
                        bookSeatStmt.setString(4, bookingDate);
                        bookSeatStmt.executeUpdate();
    
                        // Update seat status to booked
                        String updateSeatQuery = "UPDATE Seats SET is_booked = 1 WHERE flight_id = ? AND seat_number = ?";
                        try (PreparedStatement updateSeatStmt = conn.prepareStatement(updateSeatQuery)) {
                            updateSeatStmt.setInt(1, flightId);
                            updateSeatStmt.setString(2, seatNumber);
                            updateSeatStmt.executeUpdate();
                        }
    
                        System.out.println("Flight and seat booked successfully.");
    
                        // Prompt for payment
                        System.out.println("Enter payment amount:");
                        amount = scanner.nextDouble();
                        scanner.nextLine(); // Consume newline
                        System.out.println("Enter payment method:");
                        String paymentMethod = scanner.nextLine();
    
                        // Call the payment method
                        payment(userId, amount, paymentMethod);
                    }
                } else {
                    System.out.println("Seat is either already booked or does not exist.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }  */
    


    private void cancelFlight(int userId) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Booking ID to cancel:");
        int bookingId = scanner.nextInt();

        String query = "DELETE FROM Booking WHERE booking_id = ? AND passenger_id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, bookingId);
            stmt.setInt(2, userId);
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

    private void services() {
        Scanner scanner = new Scanner(System.in);
    
        while (true) {
            System.out.println("1. In-flight Meals");
            System.out.println("2. In-flight Entertainment");
            System.out.println("3. Special Assistance");
            System.out.println("4. Back to Menu");
            System.out.println("Please select a service to learn more:");
    
            int choice = scanner.nextInt();
    
            switch (choice) {
                case 1:
                    System.out.println("In-flight Meals:");
                    System.out.println("We offer a variety of meals including vegetarian, non-vegetarian, and vegan options. Please inform the staff if you have any specific dietary requirements.");
                    break;
                case 2:
                    System.out.println("In-flight Entertainment:");
                    System.out.println("Enjoy a selection of movies, TV shows, and music. Our in-flight entertainment system provides options for all ages and interests.");
                    break;
                case 3:
                    System.out.println("Special Assistance:");
                    System.out.println("We offer assistance for passengers with special needs, including mobility aids and support for those with medical conditions. Please contact us ahead of time to make arrangements.");
                    break;
                case 4:
                    System.out.println("Returning to the menu.");
                    return; // Exit the services menu and return to the main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    

 /*    public void payment(int userId, double amount, String paymentMethod) {
        String insertTransactionQuery = "INSERT INTO Transaction (passenger_id, amount, payment_method, status) VALUES (?, ?, ?, ?)";
        String updateBookingStatusQuery = "UPDATE Booking SET payment_status = 'PAID' WHERE passenger_id = ?";
    
        try {
            // Disable auto-commit to start a transaction
            conn.setAutoCommit(false);
    
            // Insert the payment transaction
            try (PreparedStatement stmtTransaction = conn.prepareStatement(insertTransactionQuery, Statement.RETURN_GENERATED_KEYS)) {
                stmtTransaction.setInt(1, userId);
                stmtTransaction.setDouble(2, amount);
                stmtTransaction.setString(3, paymentMethod);
                stmtTransaction.setString(4, "PENDING");
                stmtTransaction.executeUpdate();
    
                // Simulate payment processing (you can replace this with actual payment gateway logic)
                boolean paymentSuccess = processPayment();  // Simulated payment logic
                
                if (paymentSuccess) {
                    // If payment is successful, update transaction status and booking status
                    try (PreparedStatement stmtBooking = conn.prepareStatement(updateBookingStatusQuery)) {
                        stmtBooking.setInt(1, userId);
                        stmtBooking.executeUpdate();
                    }
    
                    // Update transaction status to 'SUCCESS'
                    String updateTransactionQuery = "UPDATE Transaction SET status = 'SUCCESS' WHERE transaction_id = ?";
                    try (PreparedStatement stmtUpdateTransaction = conn.prepareStatement(updateTransactionQuery)) {
                        ResultSet rs = stmtTransaction.getGeneratedKeys();
                        if (rs.next()) {
                            int transactionId = rs.getInt(1);
                            stmtUpdateTransaction.setInt(1, transactionId);
                            stmtUpdateTransaction.executeUpdate();
                        }
                    }
    
                    // Commit the transaction
                    conn.commit();
                    System.out.println("Payment successful.");
                } else {
                    // If payment fails, roll back the transaction
                    conn.rollback();
                    System.out.println("Payment failed. Transaction rolled back.");
                }
            }
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.out.println("Error occurred. Transaction rolled back.");
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                // Re-enable auto-commit after transaction
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    private boolean processPayment() {
        // Simulate payment processing logic
        // For this example, we'll randomly decide if payment succeeds or fails
        
       
            System.out.println("Processing Payment...");
            System.out.println("Amount: " + amount);
            System.out.println("Price to Pay: " + pricetopay);
            
            return pricetopay==amount;
        
        
       
    }  */
    private void bookFlight(int userId) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Flight ID to book:");
        int flightId = scanner.nextInt();
        System.out.println("Enter Seat Number to book:");
        String seatNumber = scanner.next();
        
        // Retrieve flight price
        String flightPriceQuery = "SELECT price FROM Flight WHERE flight_id = ?";
        String checkSeatQuery = "SELECT * FROM Seats WHERE flight_id = ? AND seat_number = ? AND is_booked = 0";
        String bookSeatQuery = "INSERT INTO Booking (passenger_id, flight_id, seat_number, booking_date) VALUES (?, ?, ?, ?)";
        String updateSeatQuery = "UPDATE Seats SET is_booked = 1 WHERE flight_id = ? AND seat_number = ?";
        String insertTransactionQuery = "INSERT INTO Transaction (passenger_id, amount, payment_method, status) VALUES (?, ?, ?, ?)";
        String updateBookingStatusQuery = "UPDATE Booking SET payment_status = 'PAID' WHERE passenger_id = ?";
        String updateTransactionQuery = "UPDATE Transaction SET status = 'SUCCESS' WHERE transaction_id = ?";
    
        try {
            // Start transaction
            conn.setAutoCommit(false);
    
            // Retrieve flight price
            double priceToPay;
            try (PreparedStatement flightPriceStmt = conn.prepareStatement(flightPriceQuery)) {
                flightPriceStmt.setInt(1, flightId);
                ResultSet rs = flightPriceStmt.executeQuery();
        
                if (rs.next()) {
                    priceToPay = rs.getDouble("price");
                } else {
                    System.out.println("Flight not found.");
                    conn.rollback();
                    return;
                }
            }
    
            // Check seat availability
            try (PreparedStatement checkSeatStmt = conn.prepareStatement(checkSeatQuery)) {
                checkSeatStmt.setInt(1, flightId);
                checkSeatStmt.setString(2, seatNumber);
                ResultSet seatRs = checkSeatStmt.executeQuery();
        
                if (!seatRs.next()) {
                    System.out.println("Seat is either already booked or does not exist.");
                    conn.rollback();
                    return;
                }
            }
    
            // Book seat
            String bookingDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            try (PreparedStatement bookSeatStmt = conn.prepareStatement(bookSeatQuery)) {
                bookSeatStmt.setInt(1, userId);
                bookSeatStmt.setInt(2, flightId);
                bookSeatStmt.setString(3, seatNumber);
                bookSeatStmt.setString(4, bookingDate);
                bookSeatStmt.executeUpdate();
            }
    
            // Update seat status to booked
            try (PreparedStatement updateSeatStmt = conn.prepareStatement(updateSeatQuery)) {
                updateSeatStmt.setInt(1, flightId);
                updateSeatStmt.setString(2, seatNumber);
                updateSeatStmt.executeUpdate();
            }
    
            // Prompt for payment
            System.out.println("Enter payment amount:");
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            System.out.println("Enter payment method:");
            String paymentMethod = scanner.nextLine();
    
            // Insert the payment transaction
            int transactionId;
            try (PreparedStatement stmtTransaction = conn.prepareStatement(insertTransactionQuery, Statement.RETURN_GENERATED_KEYS)) {
                stmtTransaction.setInt(1, userId);
                stmtTransaction.setDouble(2, amount);
                stmtTransaction.setString(3, paymentMethod);
                stmtTransaction.setString(4, "PENDING");
                stmtTransaction.executeUpdate();
        
                // Get generated transaction ID
                ResultSet rs = stmtTransaction.getGeneratedKeys();
                if (rs.next()) {
                    transactionId = rs.getInt(1);
                } else {
                    conn.rollback();
                    return;
                }
            }
    
            // Process payment
            boolean paymentSuccess = processPayment(amount, priceToPay);  // Simulated payment logic
    
            if (paymentSuccess) {
                // If payment is successful, update transaction status and booking status
                try (PreparedStatement stmtBooking = conn.prepareStatement(updateBookingStatusQuery)) {
                    stmtBooking.setInt(1, userId);
                    stmtBooking.executeUpdate();
                }
        
                try (PreparedStatement stmtUpdateTransaction = conn.prepareStatement(updateTransactionQuery)) {
                    stmtUpdateTransaction.setInt(1, transactionId);
                    stmtUpdateTransaction.executeUpdate();
                }
    
                // Commit the transaction
                conn.commit();
                System.out.println("Payment successful. Flight and seat booked successfully.");
            } else {
                // If payment fails, roll back the transaction
                conn.rollback();
                System.out.println("Payment failed. Transaction rolled back.");
            }
    
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.out.println("Error occurred. Transaction rolled back.");
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                conn.setAutoCommit(true);  // Re-enable auto-commit after transaction
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    private boolean processPayment(double amount, double priceToPay) {
        // Simulate payment processing logic
        // This example simply checks if the amount matches the price
        System.out.println("Processing Payment...");
        System.out.println("Amount: " + amount);
        System.out.println("Price to Pay: " + priceToPay);
        
        return priceToPay == amount;
    }
    

    private void seatSelection() {
        Scanner scanner = new Scanner(System.in);
        Queue<String> availableSeats = new LinkedList<>();
        
        availableSeats.add("1A");
        availableSeats.add("1B");
        availableSeats.add("2A");
        availableSeats.add("2B");
        // Add more seats as needed
        
        System.out.println("Available seats: " + availableSeats);
        System.out.println("Enter your preferred seat:");
        String selectedSeat = scanner.next();

        if (availableSeats.contains(selectedSeat)) {
            availableSeats.remove(selectedSeat);
            System.out.println("Seat " + selectedSeat + " has been booked for you.");
        } else {
            System.out.println("Seat not available. Please select another seat.");
        }
    }  
    private void seatSelection(int flightId) {
        Scanner scanner = new Scanner(System.in);
        Queue<String> availableSeats = new LinkedList<>();
    
        // Fetch available seats from the database
        String fetchSeatsQuery = "SELECT seat_number FROM Seats WHERE flight_id = ? AND is_booked = 'NO'";
        try (PreparedStatement fetchSeatsStmt = conn.prepareStatement(fetchSeatsQuery)) {
            fetchSeatsStmt.setInt(1, flightId);
            ResultSet rs = fetchSeatsStmt.executeQuery();
    
            while (rs.next()) {
                availableSeats.add(rs.getString("seat_number"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    
        System.out.println("Available seats: " + availableSeats);
        System.out.println("Enter your preferred seat:");
        String selectedSeat = scanner.next();
    
        if (availableSeats.contains(selectedSeat)) {
            // Proceed with booking
            availableSeats.remove(selectedSeat);
            System.out.println("Seat " + selectedSeat + " has been booked for you.");
            // Update the seat in the database
            String updateSeatQuery = "UPDATE Seats SET is_booked = 'YES' WHERE flight_id = ? AND seat_number = ?";
            try (PreparedStatement updateSeatStmt = conn.prepareStatement(updateSeatQuery)) {
                updateSeatStmt.setInt(1, flightId);
                updateSeatStmt.setString(2, selectedSeat);
                updateSeatStmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Seat not available. Please select another seat.");
        }
    }
    
}

