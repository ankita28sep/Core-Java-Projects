package com.pune.drivingLicence;

public class AgeTooHighException extends RuntimeException {
	AgeTooHighException(){
		super();
	}
	AgeTooHighException(String s){
		super(s);
	}
	
}
