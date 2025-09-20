package com.example.Springgetallbeans.beans;

import org.springframework.stereotype.Component;

@Component("bean1")
public class Bean1 {

    @Override
    public String toString() {
        return "This is Bean 1";
    }
}
