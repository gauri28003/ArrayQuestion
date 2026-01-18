package ExpBasics;
// count even numbers in array
public class CountEvenNumbers {
	    public static void main(String[] args) {
	        int arr[]={12,7,9,20,15,8};
	        int count=0;
	        int n=arr.length;
	        for(int i=0;i<n;i++){
	            if(arr[i]%2==0){
	                count++;
	            }
	        }
	        System.out.println("Even Count:"+count);
	    }
	}
	

