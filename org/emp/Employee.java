package org.emp;


public class Employee {
	
	private void empId() {
       System.out.println(" Emp Id : 1234 ");
	}
	
	private void empName() {
       System.out.println(" Emp Name is John");
	}
	
	private void empDob() {
       System.out.println("Emp Dob: 12/12/1992");
	}
	
	private void empPhone() {
      System.out.println("Emp Phone : 1234567890");
	}
	
	private void empEmail() {
      System.out.println("Emp Email : Postbox@gmail.com");
	}
	
	private void empAddress() {
      System.out.println("Emp address :  K k Nagar");
	}
	
	public static void main(String[] args) {
		
	Employee c=new Employee();
	
	c.empId();
	c.empName();
	c.empDob();
	c.empPhone();
	c.empEmail();
	c.empAddress();
	
	}

}
