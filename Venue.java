public abstract class Venue extends Resource{

    public Venue(String resourceName, String resourceStatus,
                 String location, int capacity, boolean availability) {
        super(resourceName, resourceStatus, location, capacity, availability);
    }

    public abstract int checkCapacity();

    public boolean checkCapacity(int people){
        return people >= 1 && people <= checkCapacity();
    }

    protected boolean basicChecks(Booking booking){
        return booking != null && booking.isBooked();
    }

    public boolean validateBooking(Booking booking, int people){
        return super.validateBooking(booking) && checkCapacity(people);
    }

}
