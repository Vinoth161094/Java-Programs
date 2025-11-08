
public class swapingstring {

	public static void main(String[] args) {
		String a = "hello";
		String b = "world";

		a = a + b;
		System.out.println(a);
		b = a.substring(0, a.length() - b.length());
		System.out.println(b);
		a = a.substring(a.length() - b.length());
		System.out.println(a);

		System.out.println("The value of a: " + a);
		System.out.println("The value of b: " + b);

	}

}
