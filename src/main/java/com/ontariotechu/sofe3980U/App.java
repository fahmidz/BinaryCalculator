package com.ontariotechu.sofe3980U;

import org.joda.time.LocalTime;

/**
 * Binary Calculator Application
 *
 */
public class App
{
	/**
	 * Main program: The entry point of the program.
	 * Prints the local time, creates two binary variables,
	 * and performs add, OR, AND, and multiply operations.
	 *
	 * @param args not used
	 */
	public static void main(String[] args)
	{
		// Print current local time
		LocalTime currentTime = new LocalTime();
		System.out.println("The current local time is: " + currentTime);

		// Create two binary variables
		Binary binary1 = new Binary("00010001000");
		System.out.println("First binary number is  " + binary1.getValue());

		Binary binary2 = new Binary("111000");
		System.out.println("Second binary number is " + binary2.getValue());
		Binary sum = Binary.add(binary1, binary2);
		System.out.println("Their summation is      " + sum.getValue());
		Binary orResult = Binary.or(binary1, binary2);
		System.out.println("Bitwise OR result is    " + orResult.getValue());
		Binary andResult = Binary.and(binary1, binary2);
		System.out.println("Bitwise AND result is   " + andResult.getValue());
		Binary mulResult = Binary.multiply(binary1, binary2);
		System.out.println("Multiplication result  " + mulResult.getValue());
	}
}