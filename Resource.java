import java.time.LocalTime;
import java.time.DayOfWeek;

public class Resource{
    private String resourceId;
    private String resourceName;
    private String resourceStatus;
    private String location;
    private Integer capacity;
    private boolean availability;
    private final Schedule calendar;

    private LocalTime weekdayStart = LocalTime.of(16,30);
    private LocalTime weekdayEnd = LocalTime.MIDNIGHT;
    private LocalTime weekendStart = LocalTime.MIDNIGHT;
    private LocalTime weekendEnd = LocalTime.MIDNIGHT; 


    public Resource(String resourceId, String resourceName, String resourceStatus, String location, int capacity,
            boolean availability) {
                if(capacity <=0){
                    throw new IllegalArgumentException("Capacity must be greater than zero");
                }
                if(resourceId == null || resourceId.isBlank()){
                    throw new IllegalArgumentException("Resource ID cannot be blank or null");
                }
                if(resourceName == null || resourceName.isBlank()){
                    throw new IllegalArgumentException("Resource name cannot be blank or null");
                }
                if(resourceStatus == null || resourceStatus.isBlank()){
                    throw new IllegalArgumentException("Resource status cannot be blank or null");
                }
                if(location == null || location.isBlank()){
                    throw new IllegalArgumentException("Resource location cannot be blank or null");
                }


        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.resourceStatus = resourceStatus;
        this.location = location;
        this.capacity = capacity;
        this.availability = availability;
        this.calendar = new Schedule(this);
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        if(resourceId != null && !resourceId.isBlank()){
            this.resourceId = resourceId;
        }
        else{
            throw new IllegalArgumentException("ID cannot be null or blank");
        }
        
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        if(resourceName != null && !resourceName.isBlank()){
            this.resourceName = resourceName;
        }
        else{
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
    }

    public String getResourceStatus() {
        return resourceStatus;
    }

    public void setResourceStatus(String resourceStatus) {
        if(resourceStatus != null && !resourceStatus.isBlank()){
             this.resourceStatus = resourceStatus;
            
        }
        else{
            throw new IllegalArgumentException("Status cannot be null or blank");
        }
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
          if(location != null && !location.isBlank()){
             this.location = location;
        }
        else{
            throw new IllegalArgumentException("Location cannot be null or blank");
        }
        
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if(capacity > 0){
             this.capacity = capacity;
        }else{
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
  
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public Schedule getCalendar() {
        return calendar;
    }

    public LocalTime getStart(DayOfWeek day) {
        return isWeekend(day) ? weekendStart : weekdayStart;
    }

    public LocalTime getEnd(DayOfWeek day) {
        return isWeekend(day) ? weekendEnd : weekdayEnd;
    }

  public void setWeekdayHours(LocalTime start, LocalTime end) {
    if (start == null || end == null) {
        throw new IllegalArgumentException("Opening and closing times must be valid");
    }

    boolean fullDay = start.equals(LocalTime.MIDNIGHT)
            && end.equals(LocalTime.MIDNIGHT);

    boolean closesAtMidnight = end.equals(LocalTime.MIDNIGHT)
            && !start.equals(LocalTime.MIDNIGHT);

    if (!fullDay && !closesAtMidnight && !end.isAfter(start)) {
        throw new IllegalArgumentException("Opening and closing times must be valid");
    }

    this.weekdayStart = start;
    this.weekdayEnd = end;
}

    public void setWeekendHours(LocalTime start, LocalTime end) {
    if (start == null || end == null) {
        throw new IllegalArgumentException("Opening and closing times must be valid");
    }

    boolean fullDay = start.equals(LocalTime.MIDNIGHT)
            && end.equals(LocalTime.MIDNIGHT);

    boolean closesAtMidnight = end.equals(LocalTime.MIDNIGHT)
            && !start.equals(LocalTime.MIDNIGHT);

    if (!fullDay && !closesAtMidnight && !end.isAfter(start)) {
        throw new IllegalArgumentException("Opening and closing times must be valid");
    }

    this.weekendStart = start;
    this.weekendEnd = end;
}

    //Functionality
    private boolean isWeekend(DayOfWeek day){
        return (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY);
    }
    
    public int getDefaultDuration(){
        return 30;
    }

    public boolean validateBooking(Booking booking){
        if(booking == null || !booking.getIsBooking()){
            return false;
        }
        return checkAvailability(booking.getTimeSlot());

    }

    public boolean checkAvailability(TimeSlot slot){
        if(slot == null || !availability){
           return false;
        }
        for(Booking booking : calendar.getBookings().values()){
            if(slot.overlapsWith(booking.getTimeSlot())){
                return false;
            }
        }
        return true;
    }

    public String getResourceDetails(){
        String details = String.format("Resource ID: %s%n" + "Resource Name: %s%n" + "Resource Status: %s%n" +"Location: %s%n" + "Capacity: %d%n" + "Availability: %b", resourceId,resourceName,resourceStatus,location,capacity,availability );
        return details;
    }


}
