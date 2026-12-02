public class Equipment extends Resource {
    private String type;
    private String condition;

    public Equipment(String resourceName,
                     String resourceStatus, String location,
                     int capacity, boolean availability,
                     String type, String condition) {

        super(resourceName, resourceStatus,
              location, capacity, availability);

        if (!isValidCondition(condition)) {
            throw new IllegalArgumentException("Invalid equipment condition");
        }

        this.type = type;
        this.condition = condition.toUpperCase();

    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        if (isValidCondition(condition)) {
            this.condition = condition.toUpperCase();
        }
    }

    private boolean isValidCondition(String condition) {
        return condition != null &&
                (condition.equalsIgnoreCase("GOOD")
                || condition.equalsIgnoreCase("FAIR")
                || condition.equalsIgnoreCase("POOR")
                || condition.equalsIgnoreCase("DAMAGED"));
    }

    public boolean isBookable() {
        return getAvailability() &&
                (condition.equals("GOOD") || condition.equals("FAIR"));
    }

    public String checkCondition(){
        return switch(condition){
            case "GOOD" -> "Equipment is in good working condition";
            case "FAIR" -> "Equipment may require maintenance";
            case "POOR" -> "Equipment requires maintenance";
            default -> "Do not book this equipment";
        };
    }


    @Override
    public boolean validateBooking(Booking booking) {
        return booking != null && isBookable() && super.validateBooking(booking);
    }

    @Override
    public int getDefaultDuration() {
        return 45;
    }
}
