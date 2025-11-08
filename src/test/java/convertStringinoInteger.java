
public class convertStringinoInteger {

	public static void main(String[] args) {
		String s1 = "123";
		String s2 = "123";
		System.out.println(s1.concat(s2));

		int value = Integer.parseInt(s1) + Integer.parseInt(s2);
		System.out.println(value);

//////////////////////////////////////////////////////////////////////////////////////////	

		int a = 10;
		int b = 20;
		String data = String.valueOf(a) + String.valueOf(b);
		System.out.println(data);

	}

}
