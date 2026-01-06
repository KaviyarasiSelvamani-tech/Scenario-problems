class BankAccount {
private int accountNumber;
private double balance;

BankAccount(int accNo){
accountNumber=accNo;
balance=0;
}

public void deposit(double amount){
if(amount>0)
balance=balance+amount;
}

public void withdraw(double amount){
if(amount<=balance)
balance=balance-amount;
else
System.out.println("Insufficient Balance");
}

public double getBalance(){
return balance;
}

public static void main(String[] args){
BankAccount b=new BankAccount(101);
b.deposit(500);
b.withdraw(200);
System.out.println("Balance: "+b.getBalance());
}
}