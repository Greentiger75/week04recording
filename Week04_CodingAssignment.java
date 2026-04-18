package week04;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Week04_CodingAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		1. Create an array of int called ages that contains the following values: 3, 9, 23, 64, 2, 8, 28, 93.
//
		int[] ages = {3, 9, 23, 64, 2, 8, 28, 93};
		
//		a. Programmatically subtract the value of the first element in the array from the value in the last element of the array (i.e. do not use ages[7] in your code). Print the result to the console.  
//
		System.out.println("Step 1.a answer is " + (ages[ages.length - 1] - ages[0]));	
//		b. Create a new array of int called ages2 with 9 elements (ages2 will be longer than the ages array, and have more elements).  
//
		int []	ages2 = {5, 7, 12, 15, 24, 33, 37, 41, 45}; 	
//		i. Make sure that there are 9 elements of type int in this new array.  
//
//		ii. Repeat the subtraction from Step 1.a. (Programmatically subtract the value of the first element in the new array ages2 from the last element of ages2). 
//		
		System.out.println("Step 1.b.ii answer is " + (ages2[ages2.length - 1] - ages2[0]));
//		iii. Show that using the index values for the elements is dynamic (works for arrays of different lengths).
//		
//		c. Use a loop to iterate through the array and calculate the average age. Print the result to the console.
		double sum = 0 ;
		for ( int i = 0; i < ages2.length; i++) {
			sum += ages2[i];
		}
		System.out.println(sum / ages2.length);
//
//		2. Create an array of String called names that contains the following values: “Sam”, “Tommy”, “Tim”, “Sally”, “Buck”, “Bob”.
		String[] names = {"Sam", "Tommy", "Tim", "Sally", "Buck", "Bob"};
//		a. Use a loop to iterate through the array and calculate the average number of letters per name. Print the result to the console.
		double result = 0;
		for (int i = 0; i < names.length; i++) {
			result += names[i].length();
		}
		System.out.println(result / 6);
//
//		b. Use a loop to iterate through the array again and concatenate all the names together, separated by spaces, and print the result to the console.
		String conName = "";
		for (String name : names) {
			conName += (name + " ");
		}
		System.out.println(conName);
	
//
//		3. How do you access the last element of any array?
		System.out.println(names[names.length - 1]);
//
//		4. How do you access the first element of any array?
		System.out.println(names[0]);
//
//		5. Create a new array of int called nameLengths. Write a loop to iterate over the previously created names array and add the length of each name to the nameLengths array.
		int[] nameLengths = new int[names.length];
		for (int i = 0; i < names.length; i++) {
			nameLengths[i] = names[i].length();
		}
		System.out.println(Arrays.toString(nameLengths));
//
//		6. Write a loop to iterate over the nameLengths array and calculate the sum of all the elements in the array. Print the result to the console.
		int total = 0;
		for (int i = 0; i < nameLengths.length; i ++) {
			total += nameLengths[i];
		}
		System.out.println(total);
//		
//		7. Write a method that takes a String, word, and an int, n, as arguments and returns the word concatenated to itself n number of times. (i.e. if I pass in “Hello” and 3, I expect the method to return “HelloHelloHello”).
		String theWord = "goat";
		int n = 3;
		
		System.out.println(repeatWord(theWord, n));
//	
//		8. Write a method that takes two Strings, firstName and lastName, and returns a full name (the full name should be the first and the last name as a String separated by a space).
		String firstName = "Billy";
		String lastName = "Weston";
		System.out.println(fullName(firstName, lastName));
//
//		9. Write a method that takes an array of int and returns true if the sum of all the ints in the array is greater than 100.
		System.out.println(greaterThan(ages));
//
//		10. Write a method that takes an array of double and returns the average of all the elements in the array.
		double[] arr = {2.5, 3.0, 3.6};
		System.out.println(aveDouble(arr));
//
//		11. Write a method that takes two arrays of double and returns true if the average of the elements in the first array is greater than the average of the elements in the second array.
		double[] arr2 = {5.2, 1.3, 2.8};	
		System.out.println(ave2Double(arr2, arr));
//
//		12. Write a method called willBuyDrink that takes a boolean isHotOutside, and a double moneyInPocket, and returns true if it is hot outside and if moneyInPocket is greater than 10.50.
		boolean isHotOutside = true;
		double moneyInPocket = 10.51;
		System.out.println(willBuyDrink(isHotOutside, moneyInPocket));
//		13. Create a method of your own that solves a problem. In comments, write what the method does and why you created it.
		double principal = 1000.00;
		int quarters = 20;
		System.out.println(quarterly(principal, quarters));
	}   //*********** end of main
	
//	7. Write a method that takes a String, word, and an int, n, as arguments and returns the word concatenated to itself n number of times. (i.e. if I pass in “Hello” and 3, I expect the method to return “HelloHelloHello”).
		public static String repeatWord(String theWord, int n) {
		String repeatedWord = "";
			for (int i = 0; i < n; i++) {
				repeatedWord += theWord;				
			}
			return repeatedWord;
		}

		
//
//	8. Write a method that takes two Strings, firstName and lastName, and returns a full name (the full name should be the first and the last name as a String separated by a space).
	public static String fullName(String firstName, String lastName) {	
		String fullNames = firstName + " " + lastName;
		return fullNames;
	}
	
//
//	9. Write a method that takes an array of int and returns true if the sum of all the ints in the array is greater than 100.
	public static boolean greaterThan(int[] ages) {
		int sum = 0;
		for (int i = 0; i < ages.length; i++) {
			sum += ages[i];
		}			
		return sum > 100;
	}
//
//	10. Write a method that takes an array of double and returns the average of all the elements in the array.
	public static double aveDouble(double[] arr) {
	double result = 0;
	for (int i = 0; i < arr.length; i++) {
		result += arr[i];
	}
	return result / arr.length;
	}
//
//	11. Write a method that takes two arrays of double and returns true if the average of the elements in the first array is greater than the average of the elements in the second array.
	public static boolean ave2Double(double[] arr, double[] arr2) {
//		double result2 = 0;
//		for (int i = 0; i < arr2.length; i++) {
//			result2 += arr2[i];
//			}
		return aveDouble(arr) > aveDouble(arr2);
	}
//
//	12. Write a method called willBuyDrink that takes a boolean isHotOutside, and a double moneyInPocket, and returns true if it is hot outside and if moneyInPocket is greater than 10.50.
	public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {
//		if ((isHotOutside) && (moneyInPocket > 10.50)) {			
//			return true;				
//		} else {
//			return false;
//		}
		return ((isHotOutside) && (moneyInPocket > 10.50));
	}
//
//	13. Create a method of your own that solves a problem. In comments, write what the method does and why you created it.
//	I created this method to take a double and add 5% to it for every quarter. Like adding interest to an account.
	public static double quarterly(double principal, int quarters) {
		for (int i = 1; i <= quarters; i++) {
			principal += (principal * .05);
		
		}
		return principal;
	}
}
