package LambdaExprestions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {
	
	public static void main(String[] args) {
		
		
		List<Integer> list =new ArrayList<Integer>();
		Collections.addAll(list,10,20,20,22,1,23,21,55,4,3,44,77,55,42);
		System.out.println(list);
		
		Collections.sort(list,(o1,o2)->{
			if(o1>o2) {
				return  -1;
			}else if(o1<o2) {
				return 1;
			}else {
				return 0;
			}
		});
		
		
		System.out.println(list);
		
	}

}
