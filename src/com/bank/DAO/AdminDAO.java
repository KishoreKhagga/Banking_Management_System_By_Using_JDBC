package com.bank.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.bank.DTO.CustomerDetails;
import com.bank.util.DatabaseConnection;

public class AdminDAO {

	private static final String admin_Login = "select * from admindetails where emailid=? and password=?";
	private static final String select_Customer_Status="select * from customer_details where Customer_Status='Closing'";
	
	private static final String delte_Customer_Account="delete from customer_details where Customer_Account_Number=?";

	public boolean selectAdminDetailsByUsingEmailidAndPassword(String emailid, String password) {
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(admin_Login);
			preparedStatement.setString(1, emailid);
			preparedStatement.setString(2, password);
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

	public static void setAccountNoAndPin(long accountNo, int pin) {
		try {
			Connection connection = DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement = connection.prepareStatement(admin_Login);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public List<CustomerDetails> closingAccount() {
		List<CustomerDetails> list=new ArrayList<CustomerDetails>();
		try {
			Connection connection=DatabaseConnection.forMySqlConnection();
			Statement statement=connection.createStatement();
			ResultSet resultSet=statement.executeQuery(select_Customer_Status);
			if(resultSet.isBeforeFirst()) {
				while(resultSet.next()) {
					String name=resultSet.getString("Customer_Name");
					long accountnumber=resultSet.getLong("Customer_Account_Number");
					double amount=resultSet.getDouble("Customer_Amount");
					
					CustomerDetails customerDetails=new CustomerDetails();
					
					customerDetails.setName(name);
					customerDetails.setAccountnumber(accountnumber);
					customerDetails.setAmount(amount);
					list.add(customerDetails);
				}
				return list;
			}else {
				return null;
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}
		

	}
	
	public boolean deleteAccount(long accountnumber) {
		try {
			Connection connection=DatabaseConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(delte_Customer_Account);
			preparedStatement.setLong(1, accountnumber);
			int result=preparedStatement.executeUpdate();
			if(result!=0) {
				return true;
			}
			else {
				return false;
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}

	}

}
