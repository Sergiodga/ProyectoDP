
/**
 * Write a description of class UrbanEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class UrbanEB extends ElectricBike
{
    private UrbanEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity){
        super(company,location,targetLocation,id,batteryCapacity);
    }
}