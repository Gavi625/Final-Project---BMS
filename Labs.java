import java.util.ArrayList;
import java.util.List;


public class Labs extends Venue{
    private String labName;
    private boolean authorised;
    private String labtype;
    private final List<String> authorisedUsers = new ArrayList<>();
    



public Labs(String resourceName, String resourceStatus,
            String location, int capacity, boolean availability,
            boolean authorised, String labName, String labtype) {
    super(resourceName, resourceStatus, location, capacity, availability);
    this.authorised = authorised;
    this.labName = labName;
    this.labtype = labtype;
}
    
    public boolean isAuthorised() {
        return authorised;
    }

    public void setAuthorised(boolean authorised) {
        this.authorised = authorised;
    }

    public String getLabName(){
        return labName;
    }

    public void setLabName(String labName){
        this.labName = labName;
    }

    public String getLabtype() {
        return labtype;
    }

    public void setLabtype(String labtype) {
        this.labtype = labtype;
    }

    public void addAuthorisedUser(String email){
        if(email == null){
            return;
        }
        String mail = email.trim().toLowerCase();
        if(!authorisedUsers.contains(mail)){
            authorisedUsers.add(mail);
        }
    }

    public void removeAuthorisedUser(String email){
        if (email != null){
        authorisedUsers.remove(email.trim().toLowerCase());
        }
    }

    @Override
    public boolean validateBooking(Booking booking){
        return super.validateBooking(booking) && basicChecks(booking) && checkAuthorization(booking.getUser().getEmail());
    }

    public boolean validateBooking(Booking booking, int people, String email){
        return super.validateBooking(booking) && checkCapacity(people) && checkAuthorization(email);
    }

    @Override
    public int checkCapacity(){
        return getCapacity();
    }

    public boolean checkAuthorization(String email){
        return !authorised || (email != null && authorisedUsers.contains(email.trim().toLowerCase()));
    }

    @Override
    public int getDefaultDuration(){
        return 60;
    }
}
