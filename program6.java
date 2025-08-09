import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();

		if(num>=21) {
			System.out.println("Valid age for voting");

		} else {
			System.out.println("Invalid age");

		}
	}
}
