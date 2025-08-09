import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();

		if(num%13==0) {
			System.out.println(num+" is in table of 13");

		} else {
			System.out.println(num+" is not in table of 13");

		}
	}
}
