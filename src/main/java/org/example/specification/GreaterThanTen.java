package org.example.specification;

public class GreaterThanTen implements Specification<Integer>{
    @Override
    public boolean isSatisfiedBy(Integer item) {
        return item>10;
    }
}
