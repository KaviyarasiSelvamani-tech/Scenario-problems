class BankAccount1 {
    int accountNumber;
    double balance;

    // Default constructor
    BankAccount1() {
        accountNumber = 0;
        balance = 0;
    }

    // Parameterized constructor
    BankAccount1(int accNo, double initialBalance) {
        accountNumber = accNo;
        balance = initialBalance;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        if (amount <= balance)
            balance = balance - amount;
    }

    void displayAccount() {
        System.out.println(accountNumber + " " + balance);
    }

    public static void main(String[] args) {
        BankAccount1 b1 = new BankAccount1();
        BankAccount1 b2 = new BankAccount1(201, 500);

        b1.displayAccount();
        b2.deposit(200);
        b2.displayAccount();
    }
}