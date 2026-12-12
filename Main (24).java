import java.util.*;
public class Main {
	public static void main(String[] args){
	    int [] arr = {10,20,30,40,50};
	    int target = 50;
	    int left = 0;
	    int right = arr.length-1;
	    while(left<=right){
	        int mid = left + (right-left)/2;
	        if(arr[mid] == target){
	            System.out.println("FOUND AT INDEX: " +mid);
	            break;
	        }
	        else if(arr[mid]>target){
	            right = mid - 1;
	        }
	        else{
	            left = mid + 1;
	        }
	        
	    }
	    if(left>right){
	        System.out.println("INDEX NOT FOUND");
	    }
	}
}
	    