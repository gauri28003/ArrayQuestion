package ExpBasics;
// find second largest element
import java.util.*;
public class SecondlargestElement {
	    public static void main(String[] args) {
	        int arr[]={45,99,32,77,66,88};
	        int n=arr.length;
	        int max=-1;
	        int smax=-1;
	        for(int i=0;i<n;i++){
	            if(arr[i]>max){
	                smax=max;
	                max=arr[i];
	            }else if(arr[i]>smax){
	                smax=arr[i];
	            }
	        }
	        System.out.println("Second Largest:"+smax);
	    }

}
