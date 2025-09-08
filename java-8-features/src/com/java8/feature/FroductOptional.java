package com.java8.feature;
import java.util.Optional;
 
public class FroductOptional {
 
    public static void main(String[] args) {
        opex();
    }
 
    public static void opex() {
        Optional<Product> op = Optional.of(new Product(1, "oppyy", 354));
        System.out.println(op.get().toString());
 
        Optional<Product> eop = Optional.empty();
        System.out.println(eop.orElse(new Product(1, "original Phone", 50450)).toString());
    }
}
 