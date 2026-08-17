public class InsufficientQuantityOfProduct extends RuntimeException {
    public InsufficientQuantityOfProduct(int productId){
        super("Insufficient quantity of product with ID: " + productId);
    }
    public InsufficientQuantityOfProduct(String message) {
        super(message);
    }
}
