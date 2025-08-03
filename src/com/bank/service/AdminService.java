package com.bank.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import com.bank.DAO.AdminDAO;
import com.bank.DAO.CustomerDAO;
import com.bank.DTO.CustomerDetails;

public class AdminService {

	AdminDAO adminDAO = new AdminDAO();
	CustomerService customerService = new CustomerService();
	CustomerDAO customerDAO = new CustomerDAO();

	Scanner scan = new Scanner(System.in);

	public void adminLogin() {
		System.out.println("Enter Admin Emailid");
		String emailid = scan.next();
		System.out.println("Enter Admin Password");
		String password = scan.next();
		if (adminDAO.selectAdminDetailsByUsingEmailidAndPassword(emailid, password)) {
			System.out.println("Enter \n 1.To Get All Customer Details \n 2.To Get All Account Request Details \n"
					+ " 3.To Get All Account Closing Request Details");
			switch (scan.nextInt()) {
			case 1:
				System.out.println("All Customer Details...");
				List<CustomerDetails> cd=CustomerDAO.getAllCustomerByUsingStatus("Accepted");
				if(cd!=null) {
					for(CustomerDetails customer:cd) {
						System.out.println("Customer Name:"+customer.getName());
						long mobilenumber = customer.getMobilenumber();
						String mb = "" + mobilenumber;
						long accountnumber = customer.getAccountnumber();
						String ac = "" + accountnumber;
						System.out.println("Customer Mobile Number:" + mb.substring(0, 3) + "*****" + mb.substring(7, 10));
						System.out.println("Customer Account Number:" + ac.substring(0, 3) + "*****" + ac.substring(3, 7));
						System.out.println("Customer Amount:"+customer.getAmount());
						System.out.println("---------------------------------------------");
				}
				
					
				}
				else {
					System.out.println("NO Customers Found...");
				}
				break;
				

			case 2:
				System.out.println("All Account Request");
				List<CustomerDetails> allCustomerByUsingStatus = CustomerDAO.getAllCustomerByUsingStatus("Pending");
				if (allCustomerByUsingStatus == null) {
					System.out.println("NO Pending Customers Found");
					break;
				}
				allCustomerByUsingStatus.stream().forEach(customer -> {
					System.out.println("Customer Name:" + customer.getName());
					System.out.println("Customer Emailid:" + customer.getEmailid());
					long mobilenumber = customer.getMobilenumber();
					String mb = "" + mobilenumber;
					long aadharnumber = customer.getAadharnumber();
					String aa = "" + aadharnumber;
					System.out.println("testing");
					System.out.println("Customer Mobile Number:" + mb.substring(0, 3) + "*****" + mb.substring(7, 10));
					System.out.println("Customer Aadhar Number:" + aa.substring(0, 3) + "*****" + aa.substring(9, 12));
					System.out.println("---------------------------------------------------------------------------------------");
				});
				System.out.println("Enter 1.To Generate Account Number And PIN For One Person "
						+ "\n 2.To Select All to Generate Account Number And PIN");
				switch (scan.nextInt()) {
				case 1:
					// We Can Implement generation for one customer
					break;
				case 2:
					List<CustomerDetails> accepteddetails = new ArrayList<CustomerDetails>();
					for (int i = 0; i < allCustomerByUsingStatus.size(); i++) {
						CustomerDetails customerDetails = allCustomerByUsingStatus.get(i);
						Random random = new Random();
						int ac = random.nextInt(1000000);
						if (ac < 1000000) {
							ac += 1000000;
						}
						customerDetails.setAccountnumber(ac);
						int pin = random.nextInt(1000);
						if (pin < 1000) {
							pin += 1000;
						}
						customerDetails.setPin(pin);
						accepteddetails.add(customerDetails);
					}
					/*
					 * Below Method Created in Customer DAO for updating account number and PIN
					 * number
					 */
					customerDAO.updateAccountAndPinByUsingId(allCustomerByUsingStatus);
					System.out.println(accepteddetails);
					break;

				default:
					System.out.println("Invalid Request...");
					break;
				}
				break;
			case 3:
				System.out.println("All Account Closing Request Details");
				String status = "Closed";
				closingRequests();

				break;

			default:
				System.out.println("Invalid Request...");
				break;
			}
		} else {
			System.out.println("Invalid Emailid And Password");
		}

	}
	
	private void closingRequests() {
	   List<CustomerDetails> list=adminDAO.closingAccount();
	   if(list!=null) {
		   for(CustomerDetails customerDetails:list) {
				  if(customerDetails.getAmount()<=0) {
					  System.err.println(customerDetails.getName());
					  System.err.println(customerDetails.getAccountnumber());
					  System.err.println(customerDetails.getAmount());
				  }
				  else {
					  System.out.println(customerDetails.getName());
					  System.out.println(customerDetails.getAccountnumber());
					  System.out.println(customerDetails.getAmount());
				  }
				  System.out.println("Enter Account Number");
				  long accountnumber=scan.nextLong();
				  System.out.println("Enter YES/NO to Close Account ");
				  String YesOrNo=scan.next();
				  if(YesOrNo.equalsIgnoreCase("Yes")) {
					  if(adminDAO.deleteAccount(accountnumber)) {
						  System.out.println("Account Deleted Successfully...");
					  }
				  }
				 
				  
			  }
	   }
	   else {
		   System.out.println("No Closing Requests Found...");
	   }
	 

	}

}
