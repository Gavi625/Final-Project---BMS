import java.time.LocalTime;
import java.time.DayOfWeek;

public class Resource{
    private String resourceId;
    private String resourceName;
    private String resourceStatus;
    private String location;
    private int capacity;
    private boolean availability;
    private final Schedule calendar;

    private LocalTime weekdayStart = LocalTime.of(16,30);
    private LocalTime weekdayEnd = LocalTime.MIDNIGHT;
    private LocalTime weekendStart = LocalTime.MIDNIGHT;
    private LocalTime weekendEnd = LocalTime.MIDNIGHT; 


    public Resource(String resourceId, String resourceName, String resourceStatus, String location, int capacity,
            boolean availability) {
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
        this.resourceId = resourceId;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public String getResourceStatus() {
        return resourceStatus;
    }

    public void setResourceStatus(String resourceStatus) {
        this.resourceStatus = resourceStatus;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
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
        this.weekdayStart = start;
        this.weekdayEnd = end;
    }

    public void setWeekendHours(LocalTime start, LocalTime end) {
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
        return false;
    }

    public boolean checkAvailability(TimeSlot slot){
        return true;
    }

    public String getResourceDetails(){
        return "";
    }
}
