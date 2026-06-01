package Sbi;

public class BankImpl implements Bank1 {
Bank b=new Bank();

	@Override
	public void createAccount() {
b.setAcc_no(123456987);
b.setAccHolderName("Vishal");
b.setAdharno(1234569858);
b.setPanno("jgfv");
b.setAge(25);
b.setBalance(50000.0);
	}

	@Override
	public void displayDetails() {
System.out.println("Account Number :"+b.getAcc_no());
System.out.println("Account Holder Name :"+b.getAccHolderName());
System.out.println("Adhar Number :"+b.getAdharno());
System.out.println("Pan Number :"+b.getPanno());
System.out.println("Age Is :"+b.getAge());
System.out.println("Check Balance :"+b.getBalance());
	}

	@Override
	public void depositeMony() {
int a=20000;
b.setBalance(b.getBalance()+a);
System.out.println("Deposite Money :"+b.getBalance());
	}
	

	@Override
	public void balanceCheck() {
	System.out.println("Balance Check :"+b.getBalance());
		
	}

	@Override
	public void withDrawMony() {
		int c=10000;
		b.setBalance(b.getBalance()-c);
		System.out.println("Withdraw Amount :"+b.getBalance());
	}

}
