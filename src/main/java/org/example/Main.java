package org.example;

import org.example.specification.AndSpecification;
import org.example.specification.GreaterThanTen;
import org.example.specification.IsEven;
import org.example.specification_latest.Specification;
import org.example.specification_latest.NameStartsWithSpecification;
import org.example.specification_latest.PriceGreaterThanSpecification;
import org.example.specification_latest.Product;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

//        Specification<Integer> rule1=new GreaterThanTen();
//        Specification<Integer> rule2=new IsEven();
//        Specification<Integer> combined=new AndSpecification<>(rule1,rule2);
//        System.out.println(combined.isSatisfiedBy(8));
//        System.out.println(combined.isSatisfiedBy(12));


        List<Product> products=new ArrayList<>();

        products.add(new Product("Apple",100));
        products.add(new Product("Bnana",20));
        products.add(new Product("Avocado",60));

        Specification<Product> expensive=new PriceGreaterThanSpecification(50);
        Specification<Product> startsWithA=new NameStartsWithSpecification("A");

        //Combine Specification
       Specification<Product> rule=expensive.and(startsWithA);

       // Filter and print
        for(Product product: products){
            if(rule.isSatisfiedBy(product)){
                System.out.println(product.getName());
            }
        }

    }
}