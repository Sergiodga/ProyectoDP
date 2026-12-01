
/**
 * Write a description of class PremiumEB here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PremiumEB extends ElectricBike
{
    private PremiumEB(EBCompany company, Location location, Location targetLocation, String id, int batteryCapacity){
        super(company,location,targetLocation,id,batteryCapacity);
    }
}