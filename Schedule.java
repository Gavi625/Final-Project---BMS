import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.TreeMap;


public class Schedule{
    protected TreeMap <LocalDateTime, Booking> bookings = new TreeMap<>();
    private final Resource resource;
    private static final int TIMECONSTANT = 15;

    //Getters and Setters
    public TreeMap<LocalDateTime, Booking> getBookings() {
        return new TreeMap<>(bookings);
    }

    //Constructors
    public Schedule(Resource resource) {
        this.bookings = new TreeMap<>();
        this.resource = resource;
    }

    // Functionality
    public Booking findById(String bookingId){
        if(bookingId == null || bookingId.trim().isEmpty()){
            return null;
        }
        for(Booking booking : bookings.values()){
            if(booking.getBookingId().equals(bookingId)){
                return booking;
            }
        }
        return null;
    }

    public boolean addBooking(Booking booking){
        if(booking == null || booking.getTimeSlot() == null){
            return false;
        }

        TimeSlot bookedSlot = booking.getTimeSlot();
        LocalDateTime current = LocalDateTime.now();
        if(!bookedSlot.validtimeWindow()||bookedSlot.getStartTime().isBefore(current.plusMinutes(TIMECONSTANT))){
            return false; 
        }

        TimeSlot daywindow = openHours(bookedSlot.getStartTime().toLocalDate());
        Map.Entry<LocalDateTime, Booking> before = bookings.floorEntry(bookedSlot.getStartTime());
        Map.Entry<LocalDateTime, Booking> after = bookings.ceilingEntry(bookedSlot.getStartTime());
        
        if(bookedSlot.getStartTime().isBefore(daywindow.getStartTime())||
                bookedSlot.getEndTime().isAfter(daywindow.getEndTime())){
            return false;
        }else if((before != null && bookedSlot.overlapsWith(before.getValue().getTimeSlot()))||
                (after != null && bookedSlot.overlapsWith(after.getValue().getTimeSlot()) )){
            return false;
        }else if (!resource.validateBooking(booking)){
            return false;
        }else if(!bookings.containsKey(booking.getTimeSlot().getStartTime())){
            bookings.put(bookedSlot.getStartTime(), booking);
            return true; 
        }
        else{
            return false;
        }
    }
    
    public boolean removeBooking(Booking booking){
        if(booking == null || booking.getTimeSlot() == null){
            return false;
        }

        LocalDateTime bookedSlotStart = booking.getTimeSlot().getStartTime();
        Booking books = bookings.get(bookedSlotStart);
        if(books == null){
            return false;
        }else if(books.getBookingId().equals(booking.getBookingId())){
            bookings.remove(bookedSlotStart);
            return true;
        }
            return false;
    }

    public boolean editBooking(Booking booking, TimeSlot newSlot){
        if(booking == null || newSlot == null || booking.getTimeSlot() == null){
            return false;
        }
        TimeSlot oldSlot = booking.getTimeSlot();
        Booking booked = bookings.get(oldSlot.getStartTime());

        if(booked == null || !booked.getBookingId().equals(booking.getBookingId())){
            return false;
        }

        removeBooking(booking);
        booking.setTimeSlot(newSlot);

        
        if(addBooking(booking)){
            return true;
        }

        booking.setTimeSlot(oldSlot);
        bookings.put(oldSlot.getStartTime(), booking);
        return false;
    }

    public void removePastBookings(){
        LocalDateTime now = LocalDateTime.now();
        ArrayList <Booking> past = new ArrayList<>();
        for (Booking booked: bookings.values()){
            if(booked.getTimeSlot().getEndTime().isBefore(now)){
                past.add(booked);
            }
        }

        for (Booking b: past){
            removeBooking(b);
        }
        return;
    }


    public ArrayList<Booking> getBookingsByDate(LocalDate date){
        TimeSlot dayWindow = openHours(date);
        return new ArrayList<>(bookings.subMap(dayWindow.getStartTime(), dayWindow.getEndTime()).values());  
    }


    public TimeSlot openHours (LocalDate date){
        if(date == null){
            throw new NullPointerException("Date must have a value");
        }

        DayOfWeek day = date.getDayOfWeek();
        LocalDateTime openTime = date.atTime(resource.getStart(day));
        LocalDateTime closeTime = date.atTime(resource.getEnd(day));
        if (!closeTime.isAfter(openTime)){
            closeTime = date.plusDays(1).atTime(resource.getEnd(day));
        }

        return new TimeSlot(openTime, closeTime);
    }

    public ArrayList<TimeSlot> availableTimes (LocalDate date){
        removePastBookings();
        TimeSlot dayWindow = openHours(date);
        ArrayList<TimeSlot> freetimes = new ArrayList<>();
        if(!resource.getAvailability()){
            return freetimes;
        }
        LocalDateTime blockstart = dayWindow.getStartTime();
        LocalDateTime blockend = dayWindow.getEndTime();
        LocalDateTime now = LocalDateTime.now();
        int duration = resource.getDefaultDuration();

        Map<LocalDateTime, Booking> dayBookings = bookings.subMap(blockstart, blockend);

        while(!blockstart.plusMinutes(duration).isAfter(blockend)){
            TimeSlot interval = new TimeSlot(blockstart, blockstart.plusMinutes(duration));
            boolean occupied = false;

            for (Booking b: dayBookings.values()){
                if (interval.overlapsWith(b.getTimeSlot())){
                    occupied = true;
                    break;
                }
            }

            if(!occupied && !blockstart.isBefore(now.plusMinutes(TIMECONSTANT))){    
                freetimes.add(interval);
            }

            blockstart = blockstart.plusMinutes(duration);    
        }
        return freetimes;

    }

}
