public class HouseKeeping implements HotelService {

    public void performService() 
    {
        System.out.println("Housekeeping is cleaning a room.");
    }

    public void cleanRoom(int roomNumber) 
    {
        System.out.println("Cleaning room number: " + roomNumber);
    }
}
