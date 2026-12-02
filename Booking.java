public class Booking{
    public enum BookingStatus {CONFIRMED, CANCELLED, PENDING};

    private String bookingId;
    private Resource resource;
    private User user;
    private TimeSlot timeSlot;
    private BookingStatus status;
    private static int counter = 1;

        
    public Booking(User user, Resource resource, TimeSlot timeSlot) {
        if(user == null || resource == null || timeSlot == null){
            throw new IllegalArgumentException("The user, resource and timeslot are required");
        }
        this.resource = resource;
        this.user = user;
        this.timeSlot = timeSlot;
        this.status = BookingStatus.CONFIRMED;
        this.bookingId = "BK-" + resource.getResourceId() + "-" + timeSlot.getStartTime().toString().replace(":","").replace("T", "-") + "-" + counter++;
    }


    public String getBookingId() {
        return bookingId;
    }

    public Resource getResource() {
        return resource;
    }

    public User getUser() {
        return user;
    }
    
    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(TimeSlot timeSlot) {
        this.timeSlot = timeSlot;
    }

    public boolean isBooked() {
        return status == BookingStatus.CONFIRMED;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public String confirm(){
        status = BookingStatus.CONFIRMED;
        return "Booking " + bookingId + " confirmed.";
    }

    public boolean cancel(){
        if(status != BookingStatus.CONFIRMED){
            return  false;
        }

        if(!resource.getCalendar().removeBooking(this)){
            return false;
        }
        
        status = BookingStatus.CANCELLED;
        //user.removeFromHistory(this);
        return true;
    }

    public boolean edit(TimeSlot slot){
        return resource.getCalendar().editBooking(this, slot);
    }

    public String getBookingDetails(){
        String details = String.format(
            "Booking ID: %s%n" +
            "Resource: %s%n" +
            "Date: %s%n" +
            "Time: %s to %s%n" +
            "Status: %s.",
            bookingId, resource.getResourceName(), timeSlot.getStartTime().toLocalDate().toString(),
            timeSlot.getStartTime().toLocalTime().toString(), timeSlot.getEndTime().toLocalTime().toString(),
            status);
            return details;
        }
        
}
