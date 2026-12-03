package com.zabed;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class CartService implements InitializingBean {

    HashMap<Integer, String> map;

    public CartService(){
        map = new HashMap<>();
        System.out.println("CartService constructor is called");
    }

    public void addToCart(){
        System.out.println("Added to cart");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        // Suppose we want to perform any task like, whenever this CartService object is created after that,
        // we want to clean or flash our hashMap or suppose add any value in the map
        // this call is coming at first, it's called by spring itself (callback method)
        System.out.println("Initilization callback");
        map.put(1, "Zabed");
        map.put(2, "Rittik");
    }

    public String getValue(int key){
        return map.get(key);
    }
}