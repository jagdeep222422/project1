package project1;

/*public class Hello {
	public static void main(String[] args) {
		System.out.println("Hello!");
		System.out.print("Hello!");
	}

}*/
import java.util.*;
import java.util.Scanner;


public class Hello {
	float Balance;
	int PIN;
	
	public void ckeckpin() {
		System.out.println("Enter your pin:  ");
		Scanner sc  = new Scanner(System.in);
		int enteredpin  = sc.nextInt();
		if (enteredpin == PIN) {
			menu();
		}
		else {
			System.out.println("Enter a valid pin ");
		}
	}
	public void menu() {
		System.out.println("Enter your  choice: ");
		System.out.println("1. Check A/C Balance");
		System.out.println("2. Withdraw Money");
		System.out.println("3. Deposit Money");
		System.out.println("4. Exit");
		
		Scanner sc = new Scanner(System.in);
		int opt = sc.nextInt();
		
		if (opt == 1) {
			checkBalance();
		}
		else if (opt == 2) {
			withdrawMoney();
		}
		else if (opt == 3) {
			depositMoney();
		}
		else if (opt == 4) {
			return;
		}
		else {
			System.out.println("Enter a valid choice");
		}
	}
	
	public void checkBalance() {
		System.out.println("Balance:  "+ Balance );
		menu();
	}
	
	public void withdrawMoney() {
		System.out.println("Enter amount to withdraw:  ");
		Scanner sc = new Scanner(System.in);
		float amount = sc.nextFloat();
		if (amount > Balance) {
			System.out.println("Insufficient Balance");
		}
		else {
			Balance = Balance - amount;
			System.out.println("Money withdraw  successful");
		}
		menu();
	}
	
	public void depositMoney() {
		System.out.println("Enter the  amount:   ");
		Scanner sc = new Scanner(System.in);
		float amount = sc.nextFloat();
		Balance = Balance + amount ;
		System.out.println("Money deposit successful");
	}



public class ATMProject{
	public static void main (String[] args) {
		Hello obj = new Hello();
		obj.ckeckpin();
	}
}
}
