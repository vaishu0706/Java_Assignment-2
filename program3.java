import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character");
		String ch = sc.next();
		char cha = ch.charAt(0);

		if(cha=='a'||cha=='e'||cha=='i'||cha=='o'||cha=='u'||cha=='A'||cha=='E'||cha=='I'||cha=='O'||cha=='U') {
			System.out.println(cha+" is vowel");

		} else {
			System.out.println(cha+" is consonant");

		}
		sc.close();
	}
}
