package com.zabed;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component("userBean")
public class UserService implements BeanNameAware {
    public UserService(){
        System.out.println("userService constructor");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name is " + name);
    }
}

// Callback methods : spring calls this function, (So aware interfaces are called automatically)
// when we use these !? => usually we don't use these. In case of getting logs, information we use these