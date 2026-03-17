package org.example.specification;

public class IsEven implements Specification<Integer>{
    @Override
    public boolean isSatisfiedBy(Integer item) {
        return item%2==0;
    }
}
