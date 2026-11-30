import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class User{
    private String userId;
    private String username;
    private String email;
    private int accountabilityPoints;
    private String password;
    private static final String DOMAIN = "@ashesi.edu.gh";

    private List<Booking> bookings;

    
    public User() {
        this.bookings = new ArrayList<>();
    }

    public User(String userId, String username, String email, String password, int accountabilityPoints) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
        this.accountabilityPoints = accountabilityPoints;
        this.bookings = new ArrayList<>();
    }

    
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAccountabilityPoints() {
        return accountabilityPoints;
    }

    public void setAccountabilityPoints(int accountabilityPoints) {
        if (accountabilityPoints >= 0) {
            this.accountabilityPoints = accountabilityPoints;
        }
    }

// Functionality
    // authentication
    public boolean validateEmail(String email){
        if (email == null){
            return false;
        }
        String email = email.trim().toLowerCase();
        return email.endsWith(DOMAIN) and email.length() > DOMAIN.length();
    }
    
    // Registration (sign up)
    public static User registerUser(String userId, String username, String email, String password){
        if(!validateEmail(email) || password == null || password.isEmpty()){
            return null;
        }
        return new User(userId, username, email.trim().toLowerCase(), password); 

    // Identification
    public boolean login (String email, String password){
        if (!validateEmail(email) || password == null){
            return false;
        }

        if(this.email.equals(email.trim().toLowerCase()) && this.password.equals(password)){
            boolean loggedIn = true;
            return true;
        }
        return false;
    }

    // For retrieving the user's booking history.
    public List<Booking> getBookingHistory(){
        return Collections.unmodifiableList(bookings);
    }
    
    //To add a booking to a user's history.
    public void recordBooking(Booking booking){
        if (booking == null) {
            throw new IllegalArgumentException("Booking has to be filled.");
        }

        if (viewBooking(booking.getBookingId()) == null) {
            bookings.add(booking);
        }
    }

    //To find and view booking using the ID.
    public Booking viewBooking(String bookingId){
        if (bookingId == null || bookingId.trim().isEmpty()) {
            return null;
        }

        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(bookingId)) {
                return booking;
            }
        }
        return null;
    }
    
    //For removing a booking a user's booking list.
    public boolean removeFromHistory(Booking booking) {
        if(booking == null) {
            return false;
        }
        return bookings.remove(booking);
    }

    public String requestBooking(Resource resource, TimeSlot slot){
        Booking booking = new Booking(this, resource, slot);
        if (resource.getCalendar().addBooking(booking)){
            recordBooking(booking);
            return booking;
        }
        return null;
    }

    //For cancelling existing bookings using the ID.
    public boolean cancelBooking(String bookingId){
        Booking booking = viewBooking(bookingId);
        if (booking = null){
            return false;
        }

        return booking.cancel();
    }

    public boolean editBooking(String bookingId, TimeSlot newSlot){
        Booking booking = viewBooking(bookingId);
        if(booking == null){
            return false;
        }
        return booking.getResource.getCalendar().editBooking(booking, newSlot);
    }
}
