public class Courts extends Venue{
    private String courtType;
    private String sport;
    private int maxPlayers;

    public Courts(String resourceName, String resourceStatus,
                  String location, int capacity, boolean availability, String courtType, String sport, int maxPlayers) {
        super(resourceName, resourceStatus, location, capacity, availability);
        if (maxPlayers <= 0){
            throw new IllegalArgumentException("Max players must be more than 0");
        }
        this.courtType = courtType;
        this.sport = sport;
        this.maxPlayers = maxPlayers;
    }

    public String getCourtType() {
        return courtType;
    }

    public void setCourtType(String courtType) {
        this.courtType = courtType;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

   @Override
    public boolean validateBooking(Booking booking){
        return super.validateBooking(booking) && basicChecks(booking);
    }

    @Override
    public int checkCapacity(){
        return Math.min(getCapacity(),maxPlayers);
    }

    @Override
    public int getDefaultDuration(){
        return 45;
    }
}
