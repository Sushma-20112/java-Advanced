package Ex2;

class Resources{
	void use(String name) {
		System.out.println(name+"[");
		try {
			Thread.sleep(1000);
		}
		catch(InterruptedException e) {
			System.out.println("interrupted");
			
		}
		System.out.println("]");
	}
}
class Mythread extends Thread{
	int counter=1;
	public void run() {
		while(counter<=10) {
			System.out.println(Thread.currentThread().getName()+counter);
			counter++;
			try {
				Thread.sleep(8000);
			}
			catch(InterruptedException e) {
				System.out.println("interrupted");
			}
		}
	}
}
public class Test1{
	public static void main(String[]args) {
		Mythread t=new Mythread();
		t.start();
		try {
			t.join();
		}
		catch(InterruptedException e) {
			System.out.println("we are exiting");
		}
	}
}