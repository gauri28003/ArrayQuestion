package ExpBasics;
//calculate total marks of students
public class TotalMarksOfStudent {
	
	
	    public static void main(String[] args) {
	        int arr[]={70,65,80,75,60};
	        int sum=0;
	        int n=arr.length;
	        for(int i=0;i<n;i++){
	            sum+=arr[i];
	        }
	        System.out.println("Total Marks of students:"+sum);
	    }
	}
