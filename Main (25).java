import java.util.*;
public class Main {
	public static void main(String[] args){
	    int [] arr = {10,20,30,40,50};
	    int last = arr[arr.length-1];
	    int secondlast = arr[arr.length-2];
	    for(int i = arr.length-1; i>1; i--){
	        arr[i]=arr[i-2];
	        
	    }
	    arr[0]=secondlast;
	    arr[1]=last;
	    System.out.println(Arrays.toString(arr));
	}
}
	    