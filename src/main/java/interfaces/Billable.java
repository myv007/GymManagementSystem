package interfaces;
    
    /**
    @author Mievee Uyu 22401288
    */
public interface Billable {
    
    /**
    @return the amount the person owes for this item
    */
     double getAmount();

     /** 
    @return the name of the person who pays
    */
     String getBillTo();
}
