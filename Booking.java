public class Booking{
    private String bookingId;
    private Resource resource;
    private User user;
    private TimeSlot timeSlot;
    private boolean isBooked;
    private static int counter = 1;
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

    public void generateId(Resource resource,TimeSlot timeSlot){
        if (resource == null || timeslot == null){
            throw new IllegalArgumentException("A resource and the time slot are needed to make a booking Id.");
        }

        String typeName = resource.getClass().getSimpleName();
        String typeLetter = typeName.substring(0,2).toUpperCase();

        private static String pad(int number, int width){
            String text = ""+ number;
            while (text.length() < width){
                text = "0" + text;
            }
            return text;
        }

        String day = pad(timeSlot.getStartTime().getYear(), 4) + pad(timeSlot.getStartTime().getMonthValue(), 2) + pad(timeSlot.getStartTime().getDayOfMonth(), 2);
        String time = pad(timeSlot.getStartTime().getHour(), 2) + pad(timeSlot.getStartTime().getMinute(), 2);

        String id = "BK-" + typeLetter + "-" + day + "-" + time + "-" + pad(counter,4);
        counter++;
        return id;
    }
        
}   
