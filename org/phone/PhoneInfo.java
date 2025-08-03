package org.phone;

public class PhoneInfo {
	
	private void phoneName() {
        System.out.println("Phone Name:Iphone");
	}
	
	private void phoneEmiNumber() {
        System.out.println("Phone Emi Number:12345");
	}
	
	private void camera() {
        System.out.println("Camera:120mp");
	}
	
	private void storage() {
        System.out.println("Storage:128gb");
	}
	
	private void osName() {
        System.out.println("Os Name:Apple");
	}
	
	public static void main(String[] args) {
		
		PhoneInfo s=new PhoneInfo();
		
		s.phoneName();
		s.phoneEmiNumber();
		s.camera();
		s.storage();
		s.osName();
		
		
	}

}
