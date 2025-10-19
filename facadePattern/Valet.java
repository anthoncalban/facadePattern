public class Valet implements HotelService {

    public void performService() 
    {
        System.out.println("Valet is performing a vehicle service.");
    }

    public void pickUpVehicle(String plateNumber) 
    {
        System.out.println("Valet is picking up vehicle with plate number: " + plateNumber);
    }
}
