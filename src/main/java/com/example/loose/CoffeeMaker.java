package com.example.loose;

public class CoffeeMaker {
    private CoffeeMachine coffeeMachine;
    
   public void setCoffeeMaker( CoffeeMachine coffeemachine) {
	   this.coffeeMachine =  coffeemachine;
   }
   public void makeCoffee() {
	   System.out.println( coffeeMachine.brew() );   
   }
   
}
