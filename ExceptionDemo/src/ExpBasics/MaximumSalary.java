package ExpBasics;
// find maximum salary from employee salaries
public class MaximumSalary {
	    public static void main(String[] args) {
	        int arr[]={25000,32000,28000,40000};
	        int max=-1;
	        int n=arr.length;
	        for(int i=0;i<n;i++){
	            if(arr[i]>max){
	                max=arr[i];
	            }
	        }
	        System.out.println("Highest Salary:"+max);
	    }
	}
