public class HotelApp {
    public static void main(String[] args) 
    {
        FrontDesk frontDesk = new FrontDesk();

        System.out.println("Welcome to HotelApp");
        frontDesk.requestValet("XYZ-6345");
        frontDesk.requestCleaning(234);
        frontDesk.requestCart(2);
    }
}
