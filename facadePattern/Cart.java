public class Cart implements HotelService {

  
    public void performService() 
    {
        System.out.println("Cart service is being requested.");
    }
    
    public void requestCart(int numberOfCarts)
    {
        System.out.println("Requesting " + numberOfCarts + " luggage cart(s).");
    }
}
