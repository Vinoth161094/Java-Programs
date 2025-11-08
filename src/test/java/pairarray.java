
public class pairarray {

	public static void main(String[] args) {
		int a[] = { 1, 2, 4, 5, 2, 3 };
		int sum = 5;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] + a[j] == sum) {
					System.out.println(a[i] + "+" + a[j] + "=" + sum);
				}

			}

		}

	}

}
