package Practice;
import java.util.*;

class ArrayReverse{
	private int arr[];
	private int size;
	
	public ArrayReverse(Scanner sc)
	{
		this.size=sc.nextInt();
		if (size<1) {
			System.out.println("size should be greater than zero");
		}
		arr = new int[size];
		for (int i=0; i<size; i++) {
			arr[i]=sc.nextInt();
			}
		}
	public void reverse() {
		if (size<1) return;
		for (int i=0; i<size/2; i++) {
			if(arr[i]<1 || arr[size-1-i]<1) {
				System.out.println("element is less than zero");
				continue;
			}
			int temp= arr[i];
			arr[i]= arr[size-1-i];
			arr[size-1-i]=temp;
		}
	}
	public void display() {
		if(size<1) return;
		System.out.println("Printing reverse: ");
		for(int x : arr) {
			System.out.println(x);
		}
	}
	public int getSize() {
		return size;
	}
}
public class ReverseAlt {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		ArrayReverse obj =new ArrayReverse(sc);
		obj.reverse();
		obj.display();
		
		System.out.println("ArraySize " + obj.getSize());
		sc.close();
	}

}
