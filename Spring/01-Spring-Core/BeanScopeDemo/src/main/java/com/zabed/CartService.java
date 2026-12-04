package com.zabed;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class CartService implements InitializingBean, DisposableBean {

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
//
//    public void start(){
//        System.out.println("Bean is ready");
//        map.put(1, "Zabed");
//        map.put(2, "Rittik");
//    }

//    @PostConstruct // for this annotation we need a library or dependency (jakarta annotation)
//    public void start2(){
//        System.out.println("Bean is ready");
//        map.put(1, "Zabed");
//        map.put(2, "Rittik");
//    }

    public String getValue(int key){
        return map.get(key);
    }

    @Override
    public void destroy() throws Exception {
        map.clear();
        System.out.println("Bean is getting destroyed");
    }

//    public void stop(){
//        map.clear();
//        System.out.println("Bean is getting destroyed");
//    }
//
//    @PreDestroy
//    public void stop2(){
//        map.clear();
//        System.out.println("Bean is getting destroyed");
//    }
}

// Why we need initializingBean, init method or @PostConstructor as we can do this is in constructor.
// => Constructor calls when the object is created but in the time of object creation we dont know many things about our object,
// and also sometimes this initialization methods are going very heavy, so we dont want that constructor get heavy so....