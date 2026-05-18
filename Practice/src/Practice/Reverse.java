package Practice;
import java.util.*;

public class Reverse {
	public static void main(String args[]) throws Exception{
		Scanner sc= new Scanner(System.in);
		int in= sc.nextInt();
		int arr[] = new int[in];
		for (int i=0; i<in; i++) {
			arr[i]= sc.nextInt();
			}
		if(in < 1) {
			System.out.println("size should be greater zero");
		}else {
			for (int i=0; i<in/2; i++) {
				if (arr[i]<1 || arr[in-1-i]<1) {
					System.out.println("element is less than zero");
					continue;
				}
				int temp=arr[i];
				arr[i]=arr[in-1-i];
				arr[in-1-i]=temp;
			}
			System.out.println("printing after reverse");
			for(int x: arr) {
				System.out.println(x);
			}
		}
	}
}
