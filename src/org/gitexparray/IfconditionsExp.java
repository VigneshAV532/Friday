package org.gitexparray;


public class IfconditionsExp {
	//if else statement
		private void pensionEligibility(int age) {
			if(age > 60) {
				System.out.println("Candidate is eligible");
			}
			else{
				System.out.println("candidate is not eligible");
			}
			this.licenceEligibility(23, true);
			this.weightLoss("fruits", "oats");
			
		}
		//operators--more than one condition
		//And && operator multiplication 
		private void licenceEligibility(int age ,boolean indian ) {
			if(age>=18 && indian==true) {
				System.out.println("Eligible for Driving licence");
			}
			else {
				System.out.println("Not Eligible for Driving licence");
			}
		}
		//operators--more than one condition
		//Or || operator addition
		private void weightLoss(String snacks ,String food ) {
			if(snacks=="fruits" || food=="oats") {
				System.out.println("Good for weight loss");
			}
			else {
				System.out.println("Bad for weight loss");
			}
		}
}
