package com.example.tight;

public class CoffeeMaker {
   
//	private EspressoMachine espressoMachine;
  private DripCoffeeMachine dripCoffeMachine;

 
  
    public CoffeeMaker() {
    
    	//	this.espressoMachine = new EspressoMachine();
    	this.dripCoffeMachine = new DripCoffeeMachine();
    }
    public void makerCoffee() {
   // System.out.println( espressoMachine.brew() );	
    	System.out.println( dripCoffeMachine.brew() );
    }
	public void setCoffeeMaker(com.example.loose.DripCoffeeMachine dripCoffeeMachine) {
		
		
	}
 }
