package Sbi;

public class BankTest {
public static void main(String[] args) {
	BankImpl i=new BankImpl();
	i.createAccount();
	i.displayDetails();
	i.depositeMony();
	i.withDrawMony();
	i.balanceCheck();
	
}
}
