package Learning;

public class SampleMethod {
	
	public void display()
	{
		System.out.println("Hello from display() method");
	}
	public int add(int a, int b)
	{
		int c = a+b;
		System.out.println("Addition is "+c);
		return c;
	}
	public static void main(String[] args) {
		System.out.println("Hello from main() method");
		SampleMethod obj = new SampleMethod();
		obj.display();
		obj.add(7, 10);
	}
}
