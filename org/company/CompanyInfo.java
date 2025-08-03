package org.company;

public class CompanyInfo {
	
	private void companyName() {
       System.out.println("Company Name : ABC Company");
	}
	
	private void companyId() {
       System.out.println("Company Id :34567");
	}
	
	private void companyAddress() {
       System.out.println("Company Address : Tnagar");
	}
	
	public static void main(String[] args) {
		
		CompanyInfo c=new CompanyInfo();
		
		c.companyName();
		c.companyId();
		c.companyAddress();
	}

}
