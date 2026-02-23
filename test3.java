package q1;

class Name extends Thread{
	public void run() {
		System.out.println("name=sushma");
		
	}
	}
	class Department extends Thread{
		public void run() {
		System.out.println("department=cse");
	}
	}
	class rollnumber extends Thread{
		public void run() {
	
		System.out.println("rollnumber=0673");
		}
	}

public class test3 {

	public static void main(String[] args) {
		Name s1=new Name();
		Department s2=new Department();
		rollnumber s3=new rollnumber();
		s1.start();
		s2.start();
		s3.start();
		try {
			s1.join();
			s2.join();
			s3.join();
			
		
	}
	catch(InterruptedException e) {
		System.out.println("we are exiting");
	}

	}
}

