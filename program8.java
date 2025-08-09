import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter percentage");
		float num = sc.nextFloat();


		if(num>=85.00) {
			System.out.println("Passed:first class with distinction");

		} else if(num>=75 && num<=85) {
			System.out.println("Passed:first class ");

		} else if(num<=60 && num>75) {
			System.out.println("passed:second class");

		} else if(num>=35 && num<=60) {
			System.out.println("Passed");

		} else {
			System.out.println("Fail");
		}
	}
}
