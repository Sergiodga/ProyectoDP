
/**
 * Write a description of class CommonEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CommonEB extends ElectricBike
{
    private CommonEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity){
        super(company,location,targetLocation,id,batteryCapacity);
    }
}