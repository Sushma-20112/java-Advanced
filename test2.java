package Ex3;
class Mythread extends Thread{
	String name;
	Mythread(String name){
		this.name=name;
		System.out.println("A new Thread:"+name+"is created\n");
		
	}
	public void run() {
		try {
			for(int i=5;i>0;i--) {
				System.out.println(name+":"+i);
				Thread.sleep(1000);
			}
		}catch(InterruptedException e) {
			System.out.println(name+"thread Interrupted");
			
		}
		System.out.println(name+"thread existing");
	}
}
public class test2{
	public static void main(String[]args) {
		Mythread t1=new Mythread("one");
		Mythread t2=new Mythread("two");
		Mythread t3=new Mythread("three");
		t1.start();
		t2.start();
		t3.start();
		try {
			Thread.sleep(8000);
		
		
	}catch(InterruptedException e) {
		System.out.println("the Thread interrupted at the main thread");
		System.out.println("the thread is exixting from the amin thread");
	}
		
		}
}
