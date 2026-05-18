package Mobile;
import java.util.*;

public class Solution1 {
	public static void averageofPriceWithBrand(ArrayList<Mobile> arr, String brand) {
		double avg = 0.0;
		int count =0;
		for (Mobile val:arr){
			if(val.brand.equalsIgnoreCase(brand)) {
				avg = avg + val.price;
				count++;
			}
		}
		if(count==0.0) {
			System.out.println("Mismatching Value");
		}else {
			System.out.println("AvaragePrice: " + avg );
		}
		
	}
	
	public static void searchMobiles(ArrayList<Mobile> arr, String Brand, double ram){
		int count = 0;
		for (Mobile val: arr) {
			if(!val.brand.equalsIgnoreCase(Brand) && val.ram>ram) {
				count++;
				System.out.println("IMEIID: " + val.imeiID );
				System.out.println("Brand: " + val.brand );
				System.out.println("Ram: " + val.ram );
				System.out.println("Price: " + val.price );
			}
		}
		if(count==0) {
			System.out.println("No Mobile found for the mentioned parameters");
		}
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
		averageofPriceWithBrand(mobile, brand);
		
		searchMobiles(mobile, brand, Sram);
		sc.close();
		
	}

}
