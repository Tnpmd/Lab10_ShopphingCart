package DataModels;
import java.util.List;
public record Order(String orderId, List<Product> products, String customerEmail) {
    public double getTotalPrice(){
        double Total = products.stream()
        .mapToDouble(p -> p.price())
        .sum();
        return Total;
    }
}