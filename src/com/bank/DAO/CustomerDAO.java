package com.bank.DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.bank.DTO.CustomerDetails;
import com.bank.DTO.TransactionDetails;
import com.bank.util.DatabaseConnection;

public class CustomerDAO {

	private final static String insert = "insert into customer_details(Customer_Name, Customer_EmailId, Customer_Mobile_Number,"
			+ " Customer_Aadhar_Number, Customer_Address, Customer_Gender, Customer_Amount,Customer_Status) values(?,?,?,?,?,?,?,?)";

	private final static String customer_Login = "select * from customer_details where (Customer_EmailId=? OR Customer_Account_Number=?) "
			+ "AND Customer_PIN=?";
	private final static String select_all_customer_details_By_Using_pin = "select * from customer_details where Customer_PIN=?";

	private final static String select_all_customer_details_By_Using_pin_And_Account_number = "select * from customer_details "
			+ "where Customer_Account_Number=? AND Customer_PIN=?";

	private final static String update_customer_amount_By_Using_Account_number = "update customer_details set Customer_Amount=? "
			+ "where Customer_Account_Number=?  ";

	private final static String update_customer_PIN_By_Using_Account_number = "update customer_details set Customer_PIN=? "
			+ "where Customer_Account_Number=?  ";

	private final static String get_Statement_By_Using_AccountNumber = "select * from transaction_details where Customer_Account_Number=?";
	
	private final static String update_customerstatus_By_Using_AccountNumber="update customer_details set Customer_Status=? where Customer_Account_Number=?";
	/* This Method is For Customer Registration */
	public static boolean insertCustomerDetails(CustomerDetails customerDetails) {

		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(insert);
			preparedStatement.setString(1, customerDetails.getName());
			preparedStatement.setString(2, customerDetails.getEmailid());
			preparedStatement.setLong(3, customerDetails.getMobilenumber());
			preparedStatement.setLong(4, customerDetails.getAadharnumber());
			preparedStatement.setString(5, customerDetails.getAddress());
			preparedStatement.setString(6, customerDetails.getGender());
			preparedStatement.setDouble(7, customerDetails.getAmount());
			preparedStatement.setString(8, "Pending");

			int result = preparedStatement.executeUpdate();
			if (result != 0) {
				return true;
			} else {
				return false;
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			return false;

		} catch (SQLException e) {

			e.printStackTrace();
			return false;

		}
	}
   //This Method For  Getting All Customer Details in Admin 
	public static  List<CustomerDetails> getAllCustomerByUsingStatus(String status) {

		List<CustomerDetails> cd_list = new ArrayList<CustomerDetails>();
		String select_all_customer_details_by_using_status = "select * from customer_details where Customer_Status=?";
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection
					.prepareStatement(select_all_customer_details_by_using_status);
			preparedStatement.setString(1, status);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.isBeforeFirst()) {
				while (resultSet.next()) {
					String name = resultSet.getString("Customer_Name");
					long mobileNumber = resultSet.getLong("Customer_Mobile_Number");
					long accountnumber = resultSet.getLong("Customer_Account_Number");
					double amount=resultSet.getDouble("Customer_Amount");
					String emailid=resultSet.getString("Customer_EmailId");
					long aadharnumber=resultSet.getLong("Customer_Aadhar_Number");
					CustomerDetails customerDetails = new CustomerDetails();
					customerDetails.setName(name);
					customerDetails.setMobilenumber(mobileNumber);
					customerDetails.setAccountnumber(accountnumber);
					customerDetails.setAmount(amount);
					customerDetails.setEmailid(emailid);
					customerDetails.setAadharnumber(aadharnumber);
					

					cd_list.add(customerDetails);
				}
				return cd_list;
			}

		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();

		}
		return null;
	}

	public void updateAccountAndPinByUsingId(List<CustomerDetails> list) {
		String update = "update customer_details set Customer_Account_Number=? , Customer_PIN=?, Customer_Status=?"
				+ " where Customer_EmailId=?";
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(update);
			for (CustomerDetails customerDetails : list) {
				preparedStatement.setLong(1, customerDetails.getAccountnumber());
				preparedStatement.setLong(2, customerDetails.getPin());
				preparedStatement.setString(3, "Accepted");
				preparedStatement.setString(4, customerDetails.getEmailid());
				preparedStatement.addBatch();
			}
			System.out.println(preparedStatement);
			int[] batch = preparedStatement.executeBatch();
			// System.out.println(batch);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	/* This Method Is For Customer Login */
	public CustomerDetails selectCustomerDetailsByUsingEmailidOrAccountNumberAndPin(String emailid, int pin) {
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(customer_Login);
			preparedStatement.setString(1, emailid);
			preparedStatement.setString(2, emailid);
			preparedStatement.setInt(3, pin);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {

				String gender = resultSet.getString("Customer_Gender");
				String name = resultSet.getString("Customer_Name");
				long accountnumber = resultSet.getLong("Customer_Account_Number");
				double amount = resultSet.getDouble("Customer_Amount");
				String status=resultSet.getString("Customer_Status");
				CustomerDetails customerDetails = new CustomerDetails();
				customerDetails.setName(name);
				customerDetails.setGender(gender);
				customerDetails.setAccountnumber(accountnumber);
				customerDetails.setAmount(amount);
				customerDetails.setStatus(status);
				return customerDetails;
			} else {
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}

	}

	// This Method For Check Balance
	public CustomerDetails selectCustomerDetailsByUsingPIN(int pin) {
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(select_all_customer_details_By_Using_pin);
			preparedStatement.setInt(1, pin);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {
				String name = resultSet.getString("Customer_Name");
				double amount = resultSet.getDouble("Customer_Amount");
				CustomerDetails customerDetails = new CustomerDetails();
				customerDetails.setName(name);
				customerDetails.setAmount(amount);
				return customerDetails;
			} else {
				return null;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
	}

	// This Method for Credit & Debit & statement
	public boolean selectCustomerDetailsByUsingAccountNumberAndPINnumber(long accountnumber, int pin) {
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection
					.prepareStatement(select_all_customer_details_By_Using_pin_And_Account_number);
			preparedStatement.setLong(1, accountnumber);
			preparedStatement.setInt(2, pin);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.isBeforeFirst()) {
				
				return true;
			} else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
			return false;
		}
	}

//This Method For Updating amount
	public boolean updateCustomerAmountByUsingAccountNumber(double amount, long accountnumber) {
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection
					.prepareStatement(update_customer_amount_By_Using_Account_number);
			preparedStatement.setDouble(1, amount);
			preparedStatement.setLong(2, accountnumber);

			int result = preparedStatement.executeUpdate();
			if (result != 0) {
				return true;
			} else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}

	}

	// This Method for Updating PIN
	public boolean updatePINByUsingAccountNumber(int pin, long accountnumber) {
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection
					.prepareStatement(update_customer_PIN_By_Using_Account_number);
			preparedStatement.setInt(1, pin);
			preparedStatement.setLong(2, accountnumber);
			int result = preparedStatement.executeUpdate();
			if (result != 0) {
				return true;
			} else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}

	}
  //This Method For Statement
	public List<TransactionDetails> getStatementByAccountNumber(long accountnumber) {
		List<TransactionDetails> statement=new ArrayList<>();
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(get_Statement_By_Using_AccountNumber);
			preparedStatement.setLong(1, accountnumber);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.isBeforeFirst()) {
				
				/*transaction_id, transaction_type, transaction_amount, transaction_time, transaction_date,
				 *  balance_amount, transaction_status, customer_account_number*/
				while(resultSet.next()) {
					String transactiontype = resultSet.getString("transaction_type");
					double transactionamount = resultSet.getDouble("transaction_amount");
					LocalTime transactiontime=resultSet.getObject("transaction_time",LocalTime.class);
					LocalDate transactiondate=resultSet.getObject("transaction_date",LocalDate.class);
					double balanceamount=resultSet.getDouble("balance_amount");
					String transactionstatus=resultSet.getString("transaction_status");
					long customeraccountnumber=resultSet.getLong("customer_account_number");
			
					TransactionDetails transactionDetails = new TransactionDetails();
					
					transactionDetails.setTransactiontype(transactiontype);
					transactionDetails.setTransactionamount(transactionamount);
					transactionDetails.setTransactiontime(transactiontime);
					transactionDetails.setTransactiondate(transactiondate);
					transactionDetails.setBalanceamount(balanceamount);
					transactionDetails.setTransactionstatus(transactionstatus);
					transactionDetails.setCustomeraccountnumber(customeraccountnumber);
					statement.add(transactionDetails);
				}
				return statement;
				
			}
			 else {
					return null;
				}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}

	}
	//This Method For Updating Status For Closing Account
	public boolean updateCustomerStatusByUsingAccountNumber(long accountnumber) {
		try {
			Connection connection=DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(update_customerstatus_By_Using_AccountNumber);
			preparedStatement.setString(1, "Closing");
			preparedStatement.setLong(2,accountnumber);
			int result=preparedStatement.executeUpdate();
			if(result!=0) {
				return true;
			}else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

}
