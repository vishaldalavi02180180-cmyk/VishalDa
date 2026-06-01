package Sbi;

import java.util.Scanner;

public class RbiTest {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	 
	Rbi r=new Rbi();
	int choice;
	while(true) {
		
	
		System.out.println("Creat account");
		System.out.println("Display Account detail");
		System.out.println("Deposite Money");
		System.out.println("Withdraw Amount");
		System.out.println("Balance cheack");
		System.out.println("Exit");
		System.out.println("Enter your choise");
	int choise = sc.nextInt();
	
	switch (choise) {
	case 1:
		r.createAccount();
		break;
		
	case 2:
		r.displayDetails();
		break;
		
	case 3:
		r.depositeMony();
		break;
		
	case 4:
		r.withDrawMony();
		break;
		
	case 5:
		r.balanceCheck();
		break;
		
	case 6:
		System.exit(choise);
	}
	while(choise!=6);
	sc.close();
	}
	
}
}
