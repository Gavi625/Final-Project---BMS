public class Room extends Venue{
    private String roomName;
    private String roomType;
    private boolean hasWhiteBoard;
    private boolean hasProjector;

    

    public Room(String resourceName, String resourceStatus,
                String location, int capacity, boolean availability,
                String roomName, String roomType, boolean hasWhiteBoard, boolean hasProjector) {
        super(resourceName, resourceStatus, location, capacity, availability);
        this.roomName = roomName;
        this.roomType = roomType;
        this.hasWhiteBoard = hasWhiteBoard;
        this.hasProjector = hasProjector;
    }

    public String getRoomName(){
        return roomName;
    }
    public void setRoomName(String roomName){
        this.roomName = roomName;
    }
    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public boolean isHasWhiteBoard() {
        return hasWhiteBoard;
    }

    public void setHasWhiteBoard(boolean hasWhiteBoard) {
        this.hasWhiteBoard = hasWhiteBoard;
    }

    public boolean isHasProjector() {
        return hasProjector;
    }

    public void setHasProjector(boolean hasProjector) {
        this.hasProjector = hasProjector;
    }
    
    @Override
    public int getDefaultDuration(){
        return 30;
    }
    
    @Override
    public boolean validateBooking(Booking booking){
        return super.validateBooking(booking) && basicChecks(booking) && checkCapacity() > 0;
    }

    @Override
    public int checkCapacity(){
        return getCapacity();
    }
    public boolean roomBooking(Booking booking){
        return validateBooking(booking);
    }

    public boolean checkOccupancy(int people) {
        return checkCapacity(people);
    }
    
    
}
