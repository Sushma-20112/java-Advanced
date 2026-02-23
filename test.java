package Ex1;

class MyThread extends Thread{
	public void run() {
		int sum=0;
		for(int i=1;i<=100;i++) {
			sum+=i;
		}
		System.out.println("sum of numbers from 1 to 100:"+sum);
		
	}
}
public class test{
	public static void main(String[]args) {
		MyThread t=new MyThread();
			t.start();
		
	}
}

