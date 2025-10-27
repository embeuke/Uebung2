package h2;

public class H2_main {

	public static void main(String[] args) {
		
		int i = 2; 
        int j = 5;
        int k = 8;
        int min = 6;
        int max = 10;

        if (i < j && i < k){
        	
            min = i;
            
        } else if(j < i && j < k){
        	
            min = j;
            
        } else {
        	
            min = k;
            
        }
     
        
        if (i > j && i > k){
        	 
            max = i;
            
        } else if(j > i && j > k){
        	
            max = j;
            
        } else {
        	
            max = k;
            
        }
        
        System.out.println("i = " + i + " j = " + j + " k = " + k);
        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " +max);

	}

}
