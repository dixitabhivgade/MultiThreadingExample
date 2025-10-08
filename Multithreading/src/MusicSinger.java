
public class MusicSinger {
public static void main(String[] args) {
	DarshanRaval dr = new DarshanRaval();
	ArijitSingh ar = new ArijitSingh ();
	SonuNigam sn = new SonuNigam();
	ArmaanMalik am = new ArmaanMalik();
	ShreyaGhoshal sg = new ShreyaGhoshal();
	dr.setPriority(Thread.MAX_PRIORITY);
	am.setPriority(Thread.MIN_PRIORITY);
	dr.start();
	ar.start();
	sn.start();
	am.start();
	sg.start();
}
}
class DarshanRaval extends Thread{
	public void run() {
		for(int i=1;i<=50;i++) {
		System.out.println("I loved u");
	}
	}	
}
class ArijitSingh extends Thread{
	public void run() {
		for(int i=1;i<=50;i++) {
			System.out.println("Apna Bana le");
		}
	}	
}
class SonuNigam extends Thread{
	public void run() {
		for(int i=1;i<=50;i++) {
			System.out.println("Piyu bole");
		}
	}	
}
class ArmaanMalik extends Thread{
	public void run() {
		for(int i=1;i<=50;i++) {
			System.out.println("Naina");
		}
	}	
}
class ShreyaGhoshal extends Thread{
	public void run() {
		for(int i=1;i<=50;i++) {
			System.out.println("Judaaiyan");
		}
	}	
}
