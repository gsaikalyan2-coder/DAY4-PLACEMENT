import java.util.*;
public class Main {
	public static void main(String[] args){
	    int [] arr = {10,60,30,50,50,30,70};
	    int n = arr.length;
	    for(int i = 1; i<n-1;i++){
	        if(arr[i]>arr[i-1] && arr[i]>arr[i+1]){
	            System.out.println("PEAK:" +arr[i]);
	        }
	    }
	}
}