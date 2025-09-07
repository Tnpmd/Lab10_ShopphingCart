import DataModels.*;
import DecoratorPattern.*;
import FactoryMethodPattern.*;
import ObserverPattern.*;
import StrategyPattern.*;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        System.out.println("--- E-commerce System Simulate ---");

        // 1. Setup
        Product Phone = new Product("P001","iPhone15", 20800.0);
        Product mouse = new Product("P002","MOUSE", 800.0);
        Product headphone = new Product("P003", "Headphone", 2000.0);
        Product laptop = new Product("P004", "Laptop", 25000.0);
        Order myOrder = new Order("ORD-001", List.of(mouse,headphone), "customer1@gmail.com");
        
        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory shipmentFactory = new ShipmentFactory();
        OrderProcessor orderprocessor = new OrderProcessor();

        InventoryService inventory =new InventoryService();
        EmailService emailer = new EmailService();
        orderprocessor.register(inventory);
        orderprocessor.register(emailer);
    
        System.out.println("\n--- Testing Strategy Pattern (Discount) ---");
        double originalPrice = myOrder.getTotalPrice();
        System.out.println("Original Price : " + originalPrice);

        DiscountStrategy tenPercenOff = new PercentageDiscount(10);
        double priceAfterPercentage = calculator.calculateFinalPrice(myOrder, tenPercenOff);
        System.out.println("Price with 10% discount: " + priceAfterPercentage);

        DiscountStrategy fiveHundradOff = new FixedDiscount(500);
        double priceAfterFixed = calculator.calculateFinalPrice(myOrder, fiveHundradOff);
        System.out.println("Price with 500 THB discount : " + priceAfterFixed);

        System.out.println("\n--- Testing Factory and Decorator Patterns(Shipment) ---");
        // สร้างการจัดส่งแบบมาตรฐาน
        Shipment standardShipment = shipmentFactory.createShipment("STANDARD");
        System.out.println("Base Shipment : " + standardShipment.getInfo());

        // "ห่อ"ด้วยบริการห่อของขวัญ
        Shipment giftWrap = new GiftWrapDecorator(standardShipment);
        System.out.println("Decoratrd : " + giftWrap.getInfo() +", Cost : " + giftWrap.getCost());

        //"ห่อ" ทับด้วยบริการประกันสินค้า
        Shipment fullyLoaded = new InsuranceDecorator(giftWrap, myOrder);
        System.out.println("Fully Decorated : " + fullyLoaded.getInfo()+", Cost : " + fullyLoaded.getCost());

        System.out.println("\n--- Printing Final  Summary ---");
        double finalPrice = priceAfterPercentage; //สมมติว่าใช้ส่วนลด 10 %
        double totalCost = finalPrice+fullyLoaded.getCost();
        System.out.println("Final price after discount : " + finalPrice);
        System.out.println("Final shipment cost : " + fullyLoaded.getCost());
        System.out.println("Total to pay : " + totalCost);

        //5. Testing Observer Pattern (Processing Order)
        orderprocessor.processOrder(myOrder);
    }
}