package oops;
class BankAccount{
	private double balance;
	public double getbalance() {
		return balance;
	}
	public void deposit(double ammount) {
		if(ammount>0) {
			balance+=ammount;
			System.out.println("deposited");
		}else {
			System.out.println("invalid");
		}
	}
	public void withdraw(double ammount) {
		if(ammount>0 && ammount<=balance) {
			balance-=ammount;
			System.out.println("withdraw-success");
		}else {
			System.out.println("insufficient balance");
		}
	}
}
public class encapsulation_opps {
	public static void main(String[] args) {
		BankAccount b1 = new BankAccount();
        b1.deposit(5000);
        b1.withdraw(2000);
        System.out.println("Current Balance: " + b1.getbalance());	
	}

}