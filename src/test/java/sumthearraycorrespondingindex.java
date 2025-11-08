import java.util.Arrays;

public class sumthearraycorrespondingindex {

	public static void main(String[] args) {
		int a[] = { 1, 2, 4, 5 };
		int b[] = { 1, 2, 4, 5 };

		int c[] = new int[a.length];
		if (a.length != b.length) {
			System.out.println("equals array required");
		} 	
		
		for (int i = 0; i < a.length; i++) {
					c[i] = a[i] + b[i];
					System.out.print(c[i] + " ");

				}
		
		System.out.println(Arrays.toString(c));

			}

		

	}


