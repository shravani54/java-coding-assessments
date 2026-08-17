public class ProductNotAvailable extends RuntimeException {
    public ProductNotAvailable(String pName){
        super(pName + "is Not Available in Store");
    }

    public ProductNotAvailable(Integer id){
        super("Product with id" + id + " is not available");
    }
}
