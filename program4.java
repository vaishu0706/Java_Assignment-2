import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		float num = sc.nextFloat();

		if(num>=85.00 && num<=95.98) {
			System.out.println("Engineering");

		} else if(num>=75.00 && num<=85.98) {
			System.out.println("Medicle");

		} else {
			System.out.println("BA");

		}
	}
}
