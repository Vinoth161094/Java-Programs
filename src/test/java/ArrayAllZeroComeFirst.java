import java.util.Arrays;

public class ArrayAllZeroComeFirst {

	public static void main(String[] args) {

		        int[] a = {0, 0, 51, 31, 0, 4, 0};
		        int b = a.length;
		        int[] c = new int[b];
		        int d = 0;

		        // Fill in zeros first
		        for (int i = 0; i < b; i++) {
		            if (a[i] == 0) {
		                c[d++] = 0;
		            } 
		        }

		        // Then fill in the non-zero elements in their original order
		        for (int i = 0; i < b; i++) {
		            if (a[i] != 0) {
		                c[d++] = a[i];
		            }
		        }

		        System.out.println(Arrays.toString(c));
		    }
}
