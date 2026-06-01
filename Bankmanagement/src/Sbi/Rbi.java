package Sbi;

import java.util.Scanner;

public class Rbi implements Bank1 {
Bank bn=new Bank();
Scanner sc=new Scanner(System.in);



@Override
public void createAccount() {
System.out.println("Account Number :");
bn.setAcc_no(sc.nextLong());

System.out.println("Account Holder Name :");
bn.setAccHolderName(sc.next());

System.out.println("Age is :");
bn.setAge(sc.nextInt());

System.out.println("Pan Number :");
bn.setPanno(sc.next());

System.out.println("Adhar Number :");
bn.setBalance(sc.nextDouble());

}

@Override
public void displayDetails() {
System.out.println("Account Number :"+bn.getAcc_no());
System.out.println("Account Holder Name :"+bn.getAccHolderName());
System.out.println("Age is :"+bn.getAge());
System.out.println("Pan Number is :"+bn.getPanno());
System.out.println("Adhar Number :"+bn.getAdharno());

}

@Override
public void depositeMony() {
	long b=sc.nextLong();
	bn.setBalance(bn.getBalance()+b);
	System.out.println("Deposite Money :"+bn.getBalance());
}

@Override
public void withDrawMony() {
int a=sc.nextInt();
bn.setBalance(bn.getBalance()-a);
System.out.println("");
}

@Override
public void balanceCheck() {
	System.out.println("Balance Check :"+bn.getBalance());
	
}}
