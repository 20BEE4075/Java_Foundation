package Mobile;
import java.util.*;

class Mobile{
	int imeiID;
	String brand;
	double ram;
	double price;
	
	public Mobile(int imeiID, String Brand, double ram, double price) {
		this.imeiID= imeiID;
		this.brand = Brand; 
		this.ram= ram;
		this.price= price;
	}
}

public class Solution {
	public static double averageofPriceWithBrand(ArrayList<Mobile> arr, String brand) {
		double avg = 0.0;
		int count =0;
		for (Mobile val:arr){
			if(val.brand.equalsIgnoreCase(brand)) {
				avg = avg + val.price;
				count++;
			}
		}
		if(count==0.0) {
			return 0.0;
		}
		return avg/count;
	}
	
	public static ArrayList<Mobile> searchMobiles(ArrayList<Mobile> arr, String brand, double ram){
		ArrayList<Mobile> mobiles =new ArrayList<Mobile>();
		for (Mobile val: arr) {
			Mobile mob=val;
			if(!val.brand.equalsIgnoreCase(brand) && val.ram>ram) {
				mobiles.add(mob);
			}
		}
		return mobiles;
	}
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		ArrayList<Mobile> mobile = new ArrayList<Mobile>();
		for (int i=0; i<size; i++) {
			int imeiID=sc.nextInt();
			sc.nextLine();
			String brand = sc.nextLine();
			double ram = sc.nextDouble();
			double price = sc.nextDouble();
			Mobile arr= new Mobile(imeiID, brand, ram, price);
			mobile.add(arr);
		}
		
		sc.nextLine();
		String brand = sc.nextLine();
		double Sram = sc.nextInt();
		double AvrgPrice = averageofPriceWithBrand(mobile, brand);
		if(AvrgPrice<=0.0 ) {
			System.out.println("No Value");
		}else {
			System.out.println("Average Price : " + AvrgPrice);
		}
		
		ArrayList<Mobile> arr1 = searchMobiles(mobile, brand, Sram);
		if(arr1.isEmpty()) {
			System.out.println("no matching");
		}
		else {
		for (Mobile val1: arr1) {
			System.out.println(val1.imeiID);
			System.out.println(val1.brand);
			System.out.println(val1.ram);
			System.out.println(val1.price);
		}
		}
		sc.close();
		
	}

}
