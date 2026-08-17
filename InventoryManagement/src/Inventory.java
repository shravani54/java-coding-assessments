import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    private  static Map<Integer, Product> productMap = new HashMap<>();

    public static void addProduct(Product product){
        if(productMap.containsKey(product.getProductId())){
            Product existing = productMap.get(product.getProductId());
            existing.setQuantity(product.getQuantity());
        }else{
            productMap.put(product.getProductId(), product);
        }
    }

    public static void removeProduct(Integer  productId, int quantity){
        try{
            if(!productMap.containsKey(productId)){
                throw new ProductNotAvailable(productId);
            }

            Product exists = productMap.get(productId);

            if(exists.getQuantity() < quantity){
                throw new ProductNotAvailable(productId);
            }

            int newQuantity = exists.getQuantity() - quantity;
            exists.setQuantity(newQuantity);

            if (newQuantity == 0){
                productMap.remove(productId);
            }
        }catch (InsufficientQuantityOfProduct | ProductNotAvailable e){
            System.out.println(e.getMessage());
        }
    }

    public static void updatePrice(Integer productId, double productPrice){
        if(productMap.containsKey(productId)){
            Product product = productMap.get(productId);
            product.setPrice(productPrice);
        }else {
            throw new ProductNotAvailable(productId);
        }
    }

    public static double getInventoryValue(){
        double total = 0;
        for(Map.Entry<Integer, Product> entry : productMap.entrySet()){
            Product product = entry.getValue();
            total += product.getPrice() * product.getQuantity();
        }
        return total;
    }

    public static Product findProduct(Integer productId) {
        if (productMap.containsKey(productId)) {
            return productMap.get(productId);
        }

        throw new ProductNotAvailable(productId);
    }

}
