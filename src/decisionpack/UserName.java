package decisionpack;

import java.util.Scanner;

public class UserName {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int user;
		int password;
		int OTP;

		int userName = 2222;
		int paswrd = 4444;
		int otp = 5555;

		System.out.println("Enter your UserName: ");
		user = sc.nextInt();
		System.out.println("Enter your Password: ");
		password = sc.nextInt();
		System.out.println("Enter your OTP: ");
		OTP = sc.nextInt();

		if (user == userName && password == paswrd) {
			if (OTP == otp) {
				System.out.println("Login Sccessful");
			} else {
				System.out.println("OTP not match");
			}
		} else {
			System.out.println("username or password invalid");
		}
		sc.close();
	}

}
