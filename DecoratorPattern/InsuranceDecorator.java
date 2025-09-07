package DecoratorPattern;

import DataModels.Order;
import FactoryMethodPattern.Shipment;

public class InsuranceDecorator extends ShipmentDecorator{
    private Order orders;
    public InsuranceDecorator(Shipment shipment, Order order) {
        super(shipment);
       this.orders = order;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +  " + Insurance ";
    }

    @Override
    public double getCost() {
        return super.getCost() + (orders.getTotalPrice()*0.1);
    }
    
}
