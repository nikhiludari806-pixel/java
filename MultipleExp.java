package programs;
interface father{
	public void f();
	
}
interface mother{
	public void m();
}
class child implements mother,father{
	public void f() {
		System.out.println("this is father method");
	}
	public void m() {
		System.out.println("this is mother method");
	}
}
public class MultipleExp {

	public static void main(String[] args) {
		child ch=new child();
		ch.f();
		ch.m();

	}

}
