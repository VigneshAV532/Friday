package org.gitexparray;


public class Jumping {
	private void trafficSignal(String color) {
		//test variable with multiple values
		switch(color) {
		case "Green":{
			System.out.println("GREEN! Ready To Go ");
			break;
		}
		case "Yellow":{
			System.out.println("YELLOW! Prepare To Stop ");
			break;
		}
		case "Red":{
			System.out.println("RED! Stop ");
			break;
		}
		default:{
			System.out.println("Enter Green or Red or Yellow colors only");
		}
		}	
	}
	public static void main(String[]args) {
		Jumping j=new Jumping();
		j.trafficSignal("Green");
	}

}
