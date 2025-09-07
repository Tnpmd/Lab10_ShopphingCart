package StrategyPattern;
import DataModels.*;
public class FixedDiscount implements DiscountStrategy{
    private double fix;
    public FixedDiscount(double fix){
        this.fix = fix;
    }
    @Override
    public double applyDiscount(Order order) {
        double OriginalPrice = order.getTotalPrice();
        return OriginalPrice - fix;
    }
    
}
