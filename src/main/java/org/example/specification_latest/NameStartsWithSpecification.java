package org.example.specification_latest;

public class NameStartsWithSpecification implements Specification<Product>{

    private final String prefix;

    public NameStartsWithSpecification(String prefix){
        this.prefix=prefix;
    }

    @Override
    public boolean isSatisfiedBy(Product item) {
        return item.getName().startsWith(prefix);
    }
}
// yes via default method, because to allow adding new methods to interfaces without breaking existing code