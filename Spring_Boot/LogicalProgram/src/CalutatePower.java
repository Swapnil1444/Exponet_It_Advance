
public class CalutatePower {

	public static void main(String[] args) {
		
		checkPower(2,4);

	}
	
	 static void checkPower(int num,int pow) {
		int res=1;
		 for(int i=1;i<=pow;i++) {
			res=res*num;
		 }
		 System.out.println(res);
		 
	}

}
