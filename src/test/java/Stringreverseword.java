
public class Stringreverseword {

	public static void main(String[] args) {
		String s = "India is my country ";
		String rev = "";
		String[] words = s.split(" ");

		for (int i = words.length - 1; i >= 0; i--) {
			// if(i==0) {
			rev = rev + words[i] + " ";
			// }else {
			// rev=rev+words[i]+ " ";

		}
		System.out.println(rev);

	}

}
