package com.bank.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import com.bank.DAO.CustomerDAO;
import com.bank.DAO.TransactionDetailsDAO;
import com.bank.DTO.CustomerDetails;
import com.bank.DTO.TransactionDetails;
import com.bank.exception.CustomerDataInvaliException;

public class CustomerService {
	private static final int pin = 0;

	Scanner scan = new Scanner(System.in);

	CustomerDAO customerDAO = new CustomerDAO();
	CustomerDetails customerDetails = new CustomerDetails();
	TransactionDetailsDAO transactionDetailsdao = new TransactionDetailsDAO();

	public static boolean customerNameValidation(String name) {
		for (int i = 0; i <= name.length() - 1; i++) {
			char ch = name.charAt(i);
			if (Character.isAlphabetic(ch) && !Character.isDigit(ch)) {
				return true;
			}
		}
		return false;
	}

	public static boolean customerGenderValidation(String gender) {
		for (int i = 0; i <= gender.length() - 1; i++) {
			char ch = gender.charAt(i);
			if (Character.isAlphabetic(ch)) {
				return true;
			}
		}
		return false;
	}

	public void customerRegistration() {

		boolean namestatus = true;
		System.out.println("Enter Customer Name....");
		while (namestatus) {
			try {
				String name = scan.next();
				if (customerNameValidation(name) == true) {
					customerDetails.setName(name);
					namestatus = false;
				} else {
					throw new CustomerDataInvaliException("Invalid Customer Name...");
				}
			} catch (CustomerDataInvaliException e) {
				System.out.println(e.dataexceptionmsg);
				System.out.println("Re-Enter Valid Customer Name...");
			}
		}
		boolean emailidstatus = true;
		System.out.println("Enter Customer Emailid...");
		while (emailidstatus) {
			try {
				String emailid = scan.next();
				if (emailid.endsWith("@gmail.com") && Character.isAlphabetic(emailid.charAt(0))) {
					customerDetails.setEmailid(emailid);
					emailidstatus = false;
				} else {
					throw new CustomerDataInvaliException("Invalid EmailId...");
				}
			} catch (CustomerDataInvaliException e) {
				System.out.println(e.dataexceptionmsg);
				System.out.println("Re-Enter Valid EmailId...");
			}
		}
		boolean mbstatus = true;
		System.out.println("Enter Customer MobileNumber...");
		while (mbstatus) {

			try {
				long mobilenumber = scan.nextLong();
				if (mobilenumber >= 6000000000l && mobilenumber <= 9999999999l) {
					customerDetails.setMobilenumber(mobilenumber);
					mbstatus = false;
				} else {
					throw new CustomerDataInvaliException("Invalid Mobile Number...");
				}
			} catch (CustomerDataInvaliException e) {
				System.out.println(e.getDataexceptionmsg());
				System.out.println("Re-Enter Valid MobileNumber...");
			}
		}
		boolean aastatus = true;
		System.out.println("Enter Customer Aadhar Number...");
		while (aastatus) {
			try {
				long aadharnumber = scan.nextLong();
				if (aadharnumber >= 100000000000l && aadharnumber <= 999999999999l) {
					customerDetails.setAadharnumber(aadharnumber);
					aastatus = false;
				} else {
					throw new CustomerDataInvaliException("Invalid Aadhar Number...");
				}
			} catch (CustomerDataInvaliException e) {
				System.out.println(e.dataexceptionmsg);
				System.out.println("Re-Enter Valid Aadhar Number...");
			}
		}

		System.out.println("Enter Customer Address...");
		String address = scan.next();
		customerDetails.setAddress(address);
		boolean genderstatus = true;
		System.out.println("Enter Customer Gender....");
		while (genderstatus) {
			try {
				String gender = scan.next();
				if (customerGenderValidation(gender)) {
					customerDetails.setGender(gender);
					genderstatus = false;
				} else {
					throw new CustomerDataInvaliException("Invalid Customer Gender....");
				}
			} catch (CustomerDataInvaliException e) {
				System.out.println(e.dataexceptionmsg);
				System.out.println("Re-Enter Valid Gender...");
			}
		}
		boolean amountstatus = true;
		System.out.println("Enter Customer Amount...");
		while (amountstatus) {
			try {
				double amount = scan.nextDouble();
				if (amount >= 0) {
					customerDetails.setAmount(amount);
					amountstatus = false;
				} else {
					throw new CustomerDataInvaliException("Invalid Amount...");
				}
			} catch (CustomerDataInvaliException e) {
				System.out.println(e.dataexceptionmsg);
				System.out.println("Re-Enter Valid Amount...");
			}

		}
		System.out.println("Enter Customer Status..");
		String status = "Pending";
		System.out.println(status);
		/*
		 * get it from the CustomerDAO by making CusotmerDAO HAS-A-Relationship with
		 * CustomerService
		 */
		if (customerDAO.insertCustomerDetails(customerDetails)) {
			System.out.println("Registration Successful...");
		} else {
			System.out.println("Server Error...");
		}
	}

	public void customerLogin() {

		System.out.println("Enter Customer Emailid OR AccountNumber...");
		String emailidoraccountnumber = scan.next();
		System.out.println("Enter Customer PIN...");
		int pin = scan.nextInt();
		CustomerDetails customerDetails = customerDAO
				.selectCustomerDetailsByUsingEmailidOrAccountNumberAndPin(emailidoraccountnumber, pin);
		System.out.println("Login Successfully...");
		if (customerDetails != null) {
			String[] captchadata = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P",
					"Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j",
					"k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "1", "2", "3", "4",
					"5", "6", "7", "8", "9", };
			String captcha = "";
			for (int i = 0; i < 4; i++) {
				Random random = new Random();
				int captchapik = random.nextInt(captchadata.length);
				captcha = captcha + captchadata[captchapik];

			}
			System.out.println("CAPTCHA  :-" + captcha);
			boolean captchastatus = true;
			System.out.println("Enter CAPTCHA");
			while (captchastatus) {
				try {
					String usercaptcha = scan.next();
					if (usercaptcha.equals(captcha)) {
						if (customerDetails.getGender().equalsIgnoreCase("Male")) {
							System.out.println("Hello \n MR." + customerDetails.getName());
							captchastatus = false;
							if (customerDetails.getStatus().equals("Accepted")) {
								customerOperations(customerDetails);
							} else {
								System.out.println("Request Pending");
							}

						}
						if (customerDetails.getGender().equalsIgnoreCase("Female")) {
							System.out.println("Hello \n Miss." + customerDetails.getName());
							captchastatus = false;
							if (customerDetails.getStatus().equals("Accepted")) {
								customerOperations(customerDetails);
							} else {
								System.out.println("Request Pending");
							}

						}
					} else {
						throw new CustomerDataInvaliException("Invalid Captcha");
					}
				} catch (CustomerDataInvaliException e) {
					System.out.println(e.dataexceptionmsg);
					System.out.println("Re-Enter Valid Captcha");
				}
			}

		} else {
			System.out.println("Invalid Captcha");

		}

	}

	public void customerOperations(CustomerDetails customerDetails) {
		System.out.println("Enter \n 1.For Credit \n 2.For Debit \n 3.For Check Statement \n 4.For Check Balance \n "
				+ "5.For Update PIN \n 6.For Close Account");

		switch (scan.nextInt()) {
		case 1:
			System.out.println("Credit");
			credit(customerDetails);

			break;
		case 2:
			System.out.println("Debit");
			debit(customerDetails);

			break;
		case 3:
			System.out.println("Check Statement");
			checkStatment(customerDetails);

			break;
		case 4:
			System.out.println("Check Balance");
			checkBalance();

			break;
		case 5:
			System.out.println("Update PIN");
			updatePIN(customerDetails);

			break;
		case 6:
			System.out.println("Close Account");
			RequestForCloseAccount(customerDetails);

			break;

		default:
			System.out.println("Invalid Input");
			break;
		}
	}

	private void checkBalance() {
		System.out.println("Enter Customer PIN Number...");
		int pin = scan.nextInt();
		CustomerDetails customerDetails = customerDAO.selectCustomerDetailsByUsingPIN(pin);
		if (customerDetails != null) {
			System.out.println("Customer Name:" + customerDetails.getName());
			System.out.println("Current Amount:" + customerDetails.getAmount() + " /-");
			/*long accountnumber = customerDetails.getAccountnumber();
			String ac = "" + accountnumber;
			System.out.println("Customer Account Number:" + ac.substring(0, 3) + "*****" + ac.substring(3, 7));
			System.out.println("Your Balance Amount:" + customerDetails.getAmount() + " /-");
			if(customerdetails.getGender().equalsIgnoreCase("Male")) {
				System.out.println("Hello Mr:" + customerDetails.getName());
			}else {
				System.out.println("Hello Ms:" + customerDetails.getName());
			}*/
		}

	}

	private void debit(CustomerDetails customerDetails) {
		System.out.println("Enter Account Number...");
		long accountnumber = scan.nextLong();
		System.out.println("Enter PIN Number...");
		int pin = scan.nextInt();

		if (customerDetails.getAccountnumber() == accountnumber) {
			if (customerDAO.selectCustomerDetailsByUsingAccountNumberAndPINnumber(accountnumber, pin)) {
				System.out.println("Enter Amount...");
				double amount = scan.nextDouble();
				if (amount >0 && amount <= customerDetails.getAmount()) {
					double debit = customerDetails.getAmount() - amount;
					if (customerDAO.updateCustomerAmountByUsingAccountNumber(debit, accountnumber)) {
						TransactionDetails transactionDetails = new TransactionDetails();
						transactionDetails.setTransactiontype("DEBIT");
						transactionDetails.setTransactionamount(amount);
						transactionDetails.setBalanceamount(debit);
						transactionDetails.setTransactiondate(LocalDate.now());
						transactionDetails.setTransactiontime(LocalTime.now());
						transactionDetails.setCustomeraccountnumber(accountnumber);
						transactionDetails.setTransactionstatus("Transfered");
						transactionDetailsdao.insertTransactionDetails(transactionDetails);
						System.out.println(amount+" Debited Successfully...");
					}
				}else {
					throw new CustomerDataInvaliException("Invalid Amount");
				}

			}

		}

	}

	private void credit(CustomerDetails customerDetails) {
		System.out.println("Enter Account Number...");
		long accountnumber = scan.nextLong();
		System.out.println("Enter PIN Number...");
		int pin = scan.nextInt();

		if (customerDetails.getAccountnumber() == accountnumber) {
			if (customerDAO.selectCustomerDetailsByUsingAccountNumberAndPINnumber(accountnumber, pin)) {
				System.out.println("Enter Amount...");
				double amount = scan.nextDouble();
				if (amount >= 0) {
					double credit = customerDetails.getAmount() + amount;
					if (customerDAO.updateCustomerAmountByUsingAccountNumber(credit, accountnumber)) {
						TransactionDetails transactionDetails = new TransactionDetails();
						transactionDetails.setTransactiontype("CREDIT");
						transactionDetails.setTransactionamount(amount);
						transactionDetails.setBalanceamount(credit);
						transactionDetails.setTransactiondate(LocalDate.now());
						transactionDetails.setTransactiontime(LocalTime.now());
						transactionDetails.setCustomeraccountnumber(accountnumber);
						transactionDetails.setTransactionstatus("Transfered");
						transactionDetailsdao.insertTransactionDetails(transactionDetails);
						System.out.println(amount+" Deposited Successfully...");
					}
				} else {
					throw new CustomerDataInvaliException("Invalid Amount");
				}

			}

		}

	}

	private void updatePIN(CustomerDetails customerDetails) {
		System.out.println("Enter Account Number...");
		long accountnumber = scan.nextLong();
		System.out.println("Enter PIN Number ...");
		int oldpin = scan.nextInt();
		if (customerDetails.getAccountnumber() == accountnumber) {
			if (customerDAO.selectCustomerDetailsByUsingAccountNumberAndPINnumber(accountnumber, oldpin)) {
				System.out.println("Enter New PIN [PIN Should be only 4 Digits]....");
				int newpin = scan.nextInt();
				if (String.valueOf(newpin).length() == 4) {
					if (customerDAO.updatePINByUsingAccountNumber(newpin, accountnumber)) {
						System.out.println("Your New PIN Updated Successfully...");
					} else {
						System.out.println("Failed to update PIN Please try again...");
					}
				} else {
					throw new CustomerDataInvaliException("Invalid PIN...");
				}

			}
		} else {
			System.out.println("Account Number Mismatch...");
		}

	}

	private void checkStatment(CustomerDetails customerDetails) {
		System.out.println("Enter Account Number...");
		long accountnumber = scan.nextLong();
		System.out.println("Enter PIN...");
		int pin = scan.nextInt();
		System.out.println("Enter Start Date (YYYY-MM-DD)");
		String startDatestr=scan.next();
		System.out.println("Enter End Date (YYYY-MM-DD)");
		String endDatestr=scan.next();
		try {
			LocalDate startDate=LocalDate.parse(startDatestr);
			LocalDate endDate=LocalDate.parse(endDatestr);
			if (customerDetails.getAccountnumber() == accountnumber) {
				if (customerDAO.selectCustomerDetailsByUsingAccountNumberAndPINnumber(accountnumber, pin)) {
					List<TransactionDetails> statementList = customerDAO.getStatementByAccountNumber(accountnumber);
					System.out.println("----------------Account Statement---------------------");
					for (TransactionDetails statement : statementList) {
						LocalDate tnxDate=statement.getTransactiondate();
						if(tnxDate.isEqual(startDate) && tnxDate.isEqual(endDate)) {
							System.out.println(((TransactionDetails) statement).getTransactiontype());
							System.out.println(((TransactionDetails) statement).getTransactionamount());
							System.out.println(((TransactionDetails) statement).getTransactiontime());
							System.out.println(((TransactionDetails) statement).getTransactiondate());
							System.out.println(((TransactionDetails) statement).getBalanceamount());
							System.out.println(((TransactionDetails) statement).getTransactionstatus());
							System.out.println(((TransactionDetails) statement).getCustomeraccountnumber());
							System.out.println("---------------------------------------------------------------");
						}				
					}
				}		
			}
		} catch (Exception e) {
			System.out.println("Invalid Date format. Please Enter in YYYY-MM-DD");
		}
	}

	private void RequestForCloseAccount(CustomerDetails customerDetails) {

		System.out.println("Enter\n YES/NO to confirm Account Closing ");
		String yesOrNo = scan.next();
		if (yesOrNo.equalsIgnoreCase("YES") && customerDetails.getAmount()<=0) {
				if (customerDAO.updateCustomerStatusByUsingAccountNumber(customerDetails.getAccountnumber())) {
					System.out.println("Closing Request Sent Successfully...");
				} else {
					System.out.println("Invalid");
				}	
		} else {
			System.out.println("Please Withdraw your Amount Before Closing The Account");
		}
	}

}
