package Banking_Application_UITest;
import java.sql.*;
import java.util.Scanner;

public class BankingApp {
	    // Database connection details
	    static final String URL = "jdbc:mysql://localhost:3306/banking_application_DB";
	    static final String USER = "root"; // your MySQL username
	    static final String PASSWORD = "root"; // your MySQL password

	    static Connection conn = null;
	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {
	        try {
	            // Load JDBC driver and connect
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            conn = DriverManager.getConnection(URL, USER, PASSWORD);
	            System.out.println("✅ Connected to Database!");

	            while (true) {
	                System.out.println("\n===== BANKING SYSTEM MENU =====");
	                System.out.println("1. Create Account");
	                System.out.println("2. Deposit Money");
	                System.out.println("3. Withdraw Money");
	                System.out.println("4. Check Balance");
	                System.out.println("5. View All Accounts");
	                System.out.println("6. Exit");
	                System.out.print("Enter your choice: ");
	                int choice = sc.nextInt();

	                switch (choice) {
	                    case 1:
	                        createAccount();
	                        break;
	                    case 2:
	                        depositMoney();
	                        break;
	                    case 3:
	                        withdrawMoney();
	                        break;
	                    case 4:
	                        checkBalance();
	                        break;
	                    case 5:
	                        viewAllAccounts();
	                        break;
	                    case 6:
	                        System.out.println("👋 Thank you for using our banking system!");
	                        conn.close();
	                        System.exit(0);
	                    default:
	                        System.out.println("❌ Invalid choice! Please try again.");
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // 1️⃣ Create new account
	    static void createAccount() {
	        try {
	            System.out.print("Enter account holder name: ");
	            sc.nextLine(); // clear buffer
	            String name = sc.nextLine();

	            String query = "INSERT INTO accounts(name, balance) VALUES(?, 0)";
	            PreparedStatement pst = conn.prepareStatement(query);
	            pst.setString(1, name);
	            pst.executeUpdate();

	            System.out.println("🎉 Account created successfully for " + name + "!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // 2️⃣ Deposit money
	    static void depositMoney() {
	        try {
	            System.out.print("Enter account number: ");
	            int accNo = sc.nextInt();
	            System.out.print("Enter amount to deposit: ");
	            double amount = sc.nextDouble();

	            String query = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
	            PreparedStatement pst = conn.prepareStatement(query);
	            pst.setDouble(1, amount);
	            pst.setInt(2, accNo);

	            int rows = pst.executeUpdate();
	            if (rows > 0)
	                System.out.println("💰 Deposited " + amount + " successfully!");
	            else
	                System.out.println("❌ Account not found!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // 3️⃣ Withdraw money
	    static void withdrawMoney() {
	        try {
	            System.out.print("Enter account number: ");
	            int accNo = sc.nextInt();
	            System.out.print("Enter amount to withdraw: ");
	            double amount = sc.nextDouble();

	            String checkQuery = "SELECT balance FROM accounts WHERE account_no = ?";
	            PreparedStatement checkPst = conn.prepareStatement(checkQuery);
	            checkPst.setInt(1, accNo);
	            ResultSet rs = checkPst.executeQuery();

	            if (rs.next()) {
	                double balance = rs.getDouble("balance");
	                if (balance >= amount) {
	                    String updateQuery = "UPDATE accounts SET balance = balance - ? WHERE account_no = ?";
	                    PreparedStatement pst = conn.prepareStatement(updateQuery);
	                    pst.setDouble(1, amount);
	                    pst.setInt(2, accNo);
	                    pst.executeUpdate();

	                    System.out.println("✅ Withdrawn " + amount + " successfully!");
	                } else {
	                    System.out.println("⚠️ Insufficient balance!");
	                }
	            } else {
	                System.out.println("❌ Account not found!");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // 4️⃣ Check balance
	    static void checkBalance() {
	        try {
	            System.out.print("Enter account number: ");
	            int accNo = sc.nextInt();

	            String query = "SELECT * FROM accounts WHERE account_no = ?";
	            PreparedStatement pst = conn.prepareStatement(query);
	            pst.setInt(1, accNo);
	            ResultSet rs = pst.executeQuery();

	            if (rs.next()) {
	                System.out.println("👤 Account Holder: " + rs.getString("name"));
	                System.out.println("💵 Balance: " + rs.getDouble("balance"));
	            } else {
	                System.out.println("❌ Account not found!");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // 5️⃣ View all accounts
	    static void viewAllAccounts() {
	        try {
	            String query = "SELECT * FROM accounts";
	            Statement st = conn.createStatement();
	            ResultSet rs = st.executeQuery(query);

	            System.out.println("\n--- Account List ---");
	            while (rs.next()) {
	                System.out.println("Account No: " + rs.getInt("account_no")
	                        + " | Name: " + rs.getString("name")
	                        + " | Balance: " + rs.getDouble("balance"));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}



