package StrategyPattern;
import DataModels.*;

public class PercentageDiscount implements DiscountStrategy{
    private double percentage;
    public PercentageDiscount(double percent){
        this.percentage = percent;
    }
    @Override
    public double applyDiscount(Order order) {
        double OriginalPrice = order.getTotalPrice();
        double discount = OriginalPrice*(percentage/100);
        return OriginalPrice - discount;
    }
    
}
