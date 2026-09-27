package ArrayQuestion;

import java.util.Scanner;

public class FindMaximum {
	public static void main(String[] args) {
	      Scanner sc = new Scanner(System.in);
	      System.out.print("Enter Array Size: ");
	      int n = sc.nextInt();
	      // For Insert Element in Array
	      int arr[] = new int[n];
	      System.out.println("Enter Elements");
	      for(int i =0 ; i<n; i++) {
	    	  arr[i] = sc.nextInt();
	      }
	      int largest=arr[0];
	      for(int i=0;i<n;i++) {
	    //	  largest = Math.max(largest, arr[i]);
	    	  if(arr[i]>largest) {
	    		  largest=arr[i];
	    	  }
	      }
	      System.out.println(largest);
	 
	}
}
