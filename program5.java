import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		float num = sc.nextFloat();

		if(num%6==0) {
			System.out.println(num+" divisible by 6");

		} else {
			System.out.println(num+" not divisible by 6");

		}
	}
}
