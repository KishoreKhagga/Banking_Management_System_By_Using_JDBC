package com.bank.exception;

public class CustomerDataInvaliException extends RuntimeException {

	public String dataexceptionmsg;

	public CustomerDataInvaliException() {
	}

	public CustomerDataInvaliException(String dataexceptionmsg) {
		this.dataexceptionmsg = dataexceptionmsg;
	}

	public String getDataexceptionmsg() {
		return dataexceptionmsg;
	}

	public void setDataexceptionmsg(String dataexceptionmsg) {
		this.dataexceptionmsg = dataexceptionmsg;
	}
}
