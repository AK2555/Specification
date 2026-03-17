package org.example.specification;

public interface Specification<T> {
    boolean isSatisfiedBy(T item);
}
