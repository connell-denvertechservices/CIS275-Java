import javax.swing.JOptionPane;

public class JohnConnell_ICE07 {

	public static void main(String[] args) {
		// Get the customer's name
		String customerName = JOptionPane.showInputDialog("What is the customers name?");

		// Ask whether there is an initial deposit (0 = no, 1 = yes)
		int answer = Integer.parseInt(JOptionPane.showInputDialog("Are they making an initial deposit?\n"
				+ "0 - no\n"
				+ "1 - yes").trim());

		Account account;
		if (answer == 1) {
			// Use the constructor that takes a name and an initial deposit
			double initialDeposit = Double.parseDouble(
					JOptionPane.showInputDialog("How much is there initial deposit?"));
			account = new Account(customerName, initialDeposit);
		} else {
			// Use the constructor that takes only a name
			account = new Account(customerName);
		}

		// Deposit additional funds
		double additional = Double.parseDouble(
				JOptionPane.showInputDialog("How much do they want to deposit in additional funds?"));
		account.deposit(additional);

		// Show the name and balance after the deposit
		JOptionPane.showMessageDialog(null, "After the deposit " + account.getName()
				+ " has a balance of " + String.format("$%.2f", account.getBalance()));

		// Withdraw funds
		double withdrawal = Double.parseDouble(
				JOptionPane.showInputDialog("How much do they want to withdraw?"));

		// Save the balance before withdrawing so we can report it if they overdraw
		double balanceBefore = account.getBalance();
		account.withdraw(withdrawal);

		if (withdrawal > balanceBefore) {
			//Overdrawn
			JOptionPane.showMessageDialog(null, account.getName() + " tried to overdraw his/her balance! They withdrew their full balance of "
					+ String.format("$%.2f", balanceBefore) + ". " + account.getName() + " now has a balance of $0.00.");
		} else {
			// Show the name and balance after the withdrawal
			JOptionPane.showMessageDialog(null, "After the withdrawal " + account.getName()
					+ " has a balance of " + String.format("$%.2f", account.getBalance()));
		}
	}

}

class Account {
	private String customerName;
	private double balance;

	// Constructor that receives only the customer's name
	public Account(String customerName) {
		this.customerName = customerName;
		this.balance = 0.0;
	}

	// Constructor that receives the customer's name and initial deposit
	public Account(String customerName, double initialDeposit) {
		this.customerName = customerName;
		this.balance = initialDeposit;
	}

	// Adds the given amount to the account balance
	public void deposit(double amount) {
		balance += amount;
	}

	// Subtracts the given amount from the account balance.
	// If the amount is larger than the balance, withdraws all remaining funds.
	public void withdraw(double amount) {
		if (amount > balance) {
			balance = 0.0;
		} else {
			balance -= amount;
		}
	}

	// Returns the current account balance
	public double getBalance() {
		return balance;
	}

	// Returns the customer's name
	public String getName() {
		return customerName;
	}
}
