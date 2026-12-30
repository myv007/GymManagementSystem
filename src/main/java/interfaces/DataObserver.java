package interfaces;

//this interface is for anything wants to know the data in DataStore changes .
//can me applied in all the module controllers and by DataManager.

/** @author Mievee Uyu (22401288) */
public interface DataObserver {

        void dataChanged();
    }
    

