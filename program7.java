import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Selling Price");
		int num1 = sc.nextInt();

		System.out.println("Enter Cost Price");
		int num2 = sc.nextInt();

		if(num1>num2) {
			float profit = num1 - num2;
			System.out.println("profit of "+profit);

		} else if(num1<num2) {
			float loss = num2-num1;
			System.out.println("loss of "+loss);

		} else {
			System.out.println("No profit no loss");
		}
	}
}
