package ObserverPattern;
import DataModels.Order;
import java.util.ArrayList;
public class OrderProcessor {
    private ArrayList<OrderObserver> observers = new ArrayList<>();
    public void register(OrderObserver observer){
        observers.add(observer);
    }
    public void unregister(OrderObserver observer){
        observers.remove(observer);
    }
    public void notifyObservers(Order order){
         for (OrderObserver o : observers) {
            o.update(order);
        }
    }
    public void processOrder(Order order){
       System.out.println("\nProcessing order " +order.orderId()+"...");
       //...ตรรกะการประมวลผลคำสั่งซื้ออื่น ๆ ...
       System.out.println("Order processed successfully.");
       //แจ้งเตือนผู้ติดตามทั้งหมด
       notifyObservers(order);
    }
}
