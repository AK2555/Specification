package org.example.specification_latest;

public class PriceGreaterThanSpecification implements Specification<Product>{

    private final double minPrice;

    public PriceGreaterThanSpecification(double minPrice){
        this.minPrice=minPrice;
    }

    @Override
    public boolean isSatisfiedBy(Product item) {
        return item.getPrice()>minPrice;
    }
}
