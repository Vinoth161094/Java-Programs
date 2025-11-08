

public final class StringLastWordLength {
	
	public static void main(String[] args) {

		String s = "vinoth viny the";
		

		int length =0;

		for(int i=s.length()-1;i>=0;i--) {
		    
		if(s.charAt(i) == ' ') {
		        
		break;
		   
		 }else {
		        
		length++;
		        
		    
		}
		}       

		System.out.println(length);
		   
		 
		}


}
