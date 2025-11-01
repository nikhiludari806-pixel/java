package programs;
abstract class Bank{
	public void say_hi() {
		System.out.println("hi");
	}
	
public  abstract void deposit(double d_amt); 
	
}
class SBI_Bank extends Bank{
	public void deposit(double d_amt) {
		double balance=50000000.00;
		System.out.println("my main balance="+balance);
		balance=balance+d_amt;
		System.out.println("after deposit main balance="+balance);
		
		
	}
	public void say_bye() {
		System.out.println("thankYou visit again");
		
	}
	
}

public class AbstractExample {

	public static void main(String[] args) {
		SBI_Bank s1=new SBI_Bank();
		s1.say_hi();
		s1.deposit(500.0d); 
		s1.say_bye();
		
		

	}

}
