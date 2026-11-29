public class Booking{
    private String bookingId;
    private Resource resource;
    private User user;
    private TimeSlot timeSlot;
    private boolean isBooked;
    // true 

    public Booking(){}
        
    public Booking(Resource resource, User user, TimeSlot timeSlot, boolean isBooked) {
        this.resource = resource;
        this.user = user;
        this.timeSlot = timeSlot;
        this.isBooked =  isBooked;
    }


    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }
    
    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(TimeSlot timeSlot) {
        this.timeSlot = timeSlot;
    }

    public boolean getIsBooking() {
        return isBooked;
    }

    public void setIsBooking(boolean isBooked) {
        this.isBooked = isBooked;
    }

    public String confirmBooking(){
        return "";
    }

    public String cancelBooking(){
        return "";
    }

    public void editBooking(TimeSlot slot){
        return;
    }

    public String getBookingDetails(){
        return "";
    }

    public static void main (String[] args){

    }
}   
