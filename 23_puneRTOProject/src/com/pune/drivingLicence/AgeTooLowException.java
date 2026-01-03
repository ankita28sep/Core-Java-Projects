package com.pune.drivingLicence;

public class AgeTooLowException extends RuntimeException{
	AgeTooLowException(){
		super();
	}
	AgeTooLowException(String s){
		super(s);
	}

}
