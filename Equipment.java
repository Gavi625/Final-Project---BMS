public class Equipment extends Resource{
    private String type;
    private int qtyInStock;
    private String[] equipmentConditions;
   

    public Equipment() {
        this("Unknown",0);
    }

    public Equipment(String type, int qtyInStock) {
        if(qtyInStock < 0){
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        this.type = type;
        this.qtyInStock = qtyInStock;
        this.equipmentConditions = new String[qtyInStock];
    }

    

    public String getType() {
        return type;
    }


    public void setType(String type) {
        this.type = type;
    }

    public  void  setEquipmentCondition(int index, String condition){
        if(index >= 0 && index < qtyInStock && setCondition(condition)){
            
            equipmentConditions[index] = getCondition();
        }
    }


    public int getQtyAvailable() {
      int  count = 0;
        for( int i=0; i<qtyInStock; i++){
            if( equipmentConditions[i] != null &&  (equipmentConditions[i].equalsIgnoreCase("GOOD") || equipmentConditions[i].equalsIgnoreCase("FAIR"))){
                count ++;
            }
        }
        return  count;
    }


    public String getCondition() {
        return condition;
    }


    public boolean setCondition(String condition) {
        if(condition != null && (condition.equalsIgnoreCase("GOOD") || condition.equalsIgnoreCase("FAIR") || condition.equalsIgnoreCase("DAMAGED") || condition.equalsIgnoreCase("POOR"))){
            this.condition = condition.toUpperCase();
            return true;
        }
        else{
            return false;
        }
        
    }

    
    @Override
    public int getDefaultDuration(){
        return 45;
    }
    
    @Override
    public boolean validateBooking(String bookingId, int requestedQty){
        return ( requestedQty > 0 && requestedQty <= qtyInStock
             && igetQtyAvailable() >= requestedQty);
           
    }

    public String checkCondition(int index){
        if(index < 0 || index >= qtyInStock){
            return "Invalid index";
        }

        if(equipmentConditions[index] == null){
            return "Unknown Condition";
        }
           
        return switch(equipmentConditions[index]){
            case "GOOD" -> "Equipment is in good working condition";
            case "FAIR" -> "Equipment may require maintenance";
            case "POOR" -> "Equipment requires maintenance";
            case "DAMAGED" -> "Equipment should not be booked";
            default -> "Invalid condition";
                 };
        
     }

}
    
