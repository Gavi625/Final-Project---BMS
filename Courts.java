
public class Courts extends Venue {
    private String courtType;
    private String sport;
    private int maxPlayers;

    public Courts(String resourceId, String resourceName,
                  String resourceStatus, String location,
                  int capacity, boolean availability,
                  String courtType, String sport, int maxPlayers) {

        super(resourceId, resourceName, resourceStatus,
              location, capacity, availability);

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
    public int getDefaultDuration() {
        return 45;
    }

    @Override
    public boolean validateBooking(String bookingId) {
        return basicChecks(bookingId);
    }

    @Override
    public int checkCapacity() {
        return Math.min(getCapacity(), maxPlayers);
    }

    public boolean validateBooking(String bookingId, int people) {
        return super.validateBooking(bookingId, people);
    }
}
