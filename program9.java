import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1");
		int a = sc.nextInt();

		System.out.println("Enter num2");
		int b = sc.nextInt();

		System.out.println("Enter num3");
		int c = sc.nextInt();

		if(a*a+b*b==c*c) {
			System.out.println("Its a pythagorean triplet");

		} else {
			System.out.println("Not a pythagorean triplet");
		}
	}
}
