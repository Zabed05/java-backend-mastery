package com.zabed;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.zabed")
public class AppConfig {

//    // By init method and destroy method
//    @Bean(initMethod = "start", destroyMethod = "stop")
//    public CartService getCartBean(){
//        return new CartService();
//    }

}
