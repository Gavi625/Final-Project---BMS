import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class User{
    private String userId;
    private String username;
    private String email;
    private int accountabilityPoints;
    private String password;
    private static final String DOMAIN = "@ashesi.edu.gh";

    private List<Booking> bookings;
    private static final HashMap<String, User> users = new HashMap <>();
    private static User currentUser;

    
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
    public static boolean validateEmail(String email){
        if (email == null){
            return false;
        }
        String mail = email.trim().toLowerCase();
        return mail.endsWith(DOMAIN) && mail.length() > DOMAIN.length();
    }
    
    // Registration (sign up)
    public static User registerUser(String userId, String username, String email, String password){
        if(!validateEmail(email) || password == null || password.isEmpty()
        || username == null || username.isBlank() || userId == null || userId.isBlank()){
            return null;
        }
        String mail = email.trim().toLowerCase();
        if(users.containsKey(mail)){
            return null;
        }
        User user = new User(userId, username, mail, password, 0);
        users.put(mail, user);
        return user;
    } 

    // Identification
    public static User login (String email, String password){
        if (!validateEmail(email) || password == null){
            return null;
        }

        User user = users.get(email.trim().toLowerCase());
        if (user != null && user.password.equals(password)){
            currentUser = user;
            return user;
        }
        return  null;
    }

    public static void logout(){
        currentUser = null;
    }

    public static User getCurrentUser(){
        return currentUser;
    }

    public boolean deleteAccount(String password){
        if (this!= currentUser || !this.password.equals(password)){
            return false;
        }
        for (Booking b: new ArrayList<>(bookings)){
            b.cancel();
        }
        bookings.clear();
        users.remove(email);
        currentUser = null;
        return true;
    }

    static void clearUsers(){
        users.clear();
        currentUser = null;
    }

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

    public Booking requestBooking(Resource resource, TimeSlot slot){
        if (resource == null || slot == null){
             return null;
        }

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
        if (booking == null){
            return false;
        }

        return booking.cancel();
    }

    public boolean editBooking(String bookingId, TimeSlot newSlot){
        Booking booking = viewBooking(bookingId);
        if(booking == null){
            return false;
        }
        return booking.edit(newSlot);
    }
}
