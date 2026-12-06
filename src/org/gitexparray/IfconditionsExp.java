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
			this.expensiveCar(65000000, 44000000, 22000000);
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
		//else if statement
		private void expensiveCar(int audi,int bmw,int byd) {
			if(audi>bmw && audi>byd) {
				System.out.println("Audi is expensive");
			}
			else if(bmw>audi && bmw>byd){
				System.out.println("BMW is expensive");
			}
			else {
				System.out.println("BYD is expensive");
			}
			}
			
		public static void main(String[] args) {
			IfconditionsExp h = new IfconditionsExp();
			h.pensionEligibility(64);
		}
}
