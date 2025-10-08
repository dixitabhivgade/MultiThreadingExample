
public class Main {
	public static void main(String[] args) {
		A obj1 = new A();
		B obj2 = new B();
		obj1.setPriority(Thread.MIN_PRIORITY);
		obj2.start();
		obj1.start();
	}
}

class A extends Thread{
	public void run() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("First Thread");
		}
	}
}

class B extends Thread{
	public void run() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("Second Thread");
		}
	}
}