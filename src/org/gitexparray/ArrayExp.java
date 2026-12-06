package org.gitexparray;

public class ArrayExp {
	public static void main(String[]args) {
//      dataType variableName[] = new dataType[Length];
//		int a[] = new int[3];
//		a[0]=10;
//		a[1]=20;
//		a[2]=30; or
		
		int a[]= {10,20,30,40};
		
		System.out.println("For Loop");
//      for loop ---- index based 
		for(int i=0; i<4; i++) {
			System.out.println(a[i]);
		}
		System.out.println("\nEnhanced For Loop");
//      enhanced for loop --- value based
		for(int b:a) {
			System.out.println(b);
		}
		// 2D array
//      dataType variableName[] = new dataType[Length];
		int c[][] = new int[3][3];
		c[0][0]=10;
		c[0][1]=20;
		c[0][2]=30;
		c[1][0]=40;
		c[1][1]=50;
		c[1][2]=60;
		c[2][0]=70;
		c[2][1]=80;
		c[2][2]=90;
		
		System.out.println("\n2D Array For Loop");
		// nested for Loop
		for(int i=0; i<3; i++) {
			for(int j=0; j<3; j++) {
				System.out.println(c[i][j]);
			}
		}
		System.out.println("\n2D Array Enhanced For Loop");
		// enhanced nested for Loop
		for(int[] d:c) {
			for(int e:d) {
				System.out.println(e);
			}
		}
	}



}
