
public class Example {

	public static void main(String[] args) {
		
//		for (int i = 0; i <= 10; i++) {
//			if (i == 5) {
//			break;  }
//			System.out.println(i);
//		}
//	}
//}

	
		
//		for (int i = 0; i <= 10; i++) {
//			if (i == 5) {
//			continue;  }
//			System.out.println(i);
//		}
//	}
//}

			        int a1[] = {1, 2, 3, 4, 5};
			        int b1 = a1.length;
			        System.out.println("Array length: " + b1);

			        for (int n1 = 0; n1 < a1.length; n1++) {
			            System.out.println("Index: " + n1);
			            System.out.println("Value: " + a1[n1]);
			        }
			    }
			}

	
//Incorrect Array Printing: The code prints the reference of the array a rather than its contents. The [I@5e91993f output represents the array's memory address rather than the actual elements of the array.
//
//Loop Boundary Error: The loop runs from n = 0 to n <= a.length. This causes an ArrayIndexOutOfBoundsException because array indices in Java go from 0 to a.length - 1.

