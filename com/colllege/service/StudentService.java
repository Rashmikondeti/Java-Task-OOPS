package com.colllege.service;

public class StudentService {
	
	public double calculateDiscountedFee(double fee, String department) {

        
		if (department.equalsIgnoreCase("IT")) {
            return fee - (fee * 10 / 100);
        }

        return fee;
    }
}
