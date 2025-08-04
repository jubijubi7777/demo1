package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.loose.DripCoffeeMachine;
import com.example.loose.EspressoMachine;
import com.example.tight.CoffeeMaker;


public class DemoApplication {

   public static void main(String[] args) {
      SpringApplication.run(DemoApplication.class, args);
      
      // tight
      //  com.example.tight.CoffeeMaker coffeeMaker 
      //  = new com.example.tight.CoffeeMaker();
      //  coffeeMaker.makerCoffee(); 
     
     // loose
       CoffeeMaker coffeeMaker = new CoffeeMaker();
    // coffeeMaker.setCoffeeMachine( new EspressoMachine() );
       coffeeMaker.setCoffeeMaker( new DripCoffeeMachine() );
       coffeeMaker.makerCoffee();
   }

}