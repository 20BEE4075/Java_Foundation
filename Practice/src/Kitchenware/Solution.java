package Kitchenware;
import java.security.cert.CollectionCertStoreParameters;
import java.util.*;

class Kitchenware{
	private int id; 
	private String name;
	private String category;
	private double price;
	
	public Kitchenware(int ID, String Name, String Category, double price) {
		this.id = ID;
		this.name= Name;
		this.category = Category;
		this.price = price;
	}
	public int getID() {
		return this.id;
	}
	public String getName() {
		return this.name;
	}
	public String getCategory() {
		return this.category;
	}
	public double getPrice() {
		return this.price;
	}
	
	public void setID(int id) {
		this.id=id;
	}
	public void setName(String Name) {
		this.name=Name;
	}
	public void setCategory(String Category) {
		this.category=Category;
	}
	public void setPrice(double price) {
		this.price=price;
	}
}
public class Solution {
	public static double findMaxPriceBycategory(ArrayList<Kitchenware> arr, String Cat) {
		double maxPrice =0.0;
//		ArrayList<Double> maxP = new ArrayList<Double>();
		for (Kitchenware val:arr) {
			if (val.getCategory().equals(Cat)) {
				if(maxPrice<val.getPrice())
					maxPrice=val.getPrice();
			}
		}
		return maxPrice;
	}
	
	public static ArrayList<Kitchenware> searchKitchenwareWithPrice(ArrayList<Kitchenware> arr, double r1, double r2){
		ArrayList<Kitchenware> result = new ArrayList<Kitchenware>();
		for(Kitchenware val:arr) {
			if(val.getPrice()>=r1 && val.getPrice()<=r2) {
				result.add(val);
			}
		}
		return result;
	}
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(n<=0) {
			System.out.println("Size is positive");
		}
		ArrayList<Kitchenware> arr = new ArrayList<>();
		for (int i=0; i<n; i++) {
			int id = sc.nextInt();
			sc.nextLine();
			String name= sc.nextLine();
			String Category= sc.nextLine();
			double price= sc.nextDouble();
			Kitchenware obj = new Kitchenware(id, name, Category, price);
			arr.add(obj);
		}
		sc.nextLine();
		String cat = sc.nextLine();
		
		double r1= sc.nextDouble();
		double r2= sc.nextDouble();
		double MaxPrice = findMaxPriceBycategory(arr, cat);
		if(MaxPrice==0.0)
		{
			System.out.println("No cat is found");
		}
		else {
			System.out.println("MaxPrice: " + MaxPrice);
		}
		
		ArrayList<Kitchenware> arr1 = searchKitchenwareWithPrice(arr, r1, r2);
		if(!arr1.isEmpty()) {
		for(Kitchenware val1: arr1) {
			System.out.println("ID-"+val1.getID());
			System.out.println("Name-"+val1.getName());
			System.out.println("Category-"+val1.getCategory());
			System.out.printf("Price-" + "%.1f\n", val1.getPrice());
			}
		}
		else {
			System.out.println("No Kitchenware found within the given range");
		}
	}
}




//   -------Without Get set method------


//import java.util.*;
//
//class Kitchenware{
//	 int id; 
//	 String name;
//	 String category;
//	 double price;
//	
//	public Kitchenware(int ID, String Name, String Category, double price) {
//		this.id = ID;
//		this.name= Name;
//		this.category = Category;
//		this.price = price;
//	}
//	
//}
//public class Main {
//	public static double findMaxPriceBycategory(ArrayList<Kitchenware> arr, String Cat) {
//		double maxPrice =0.0;
//		for (Kitchenware val:arr) {
//			if (val.category.equals(Cat)) {
//				if(maxPrice<val.price)
//					maxPrice=val.price;
//			}
//		}
//		return maxPrice;
//	}
//	
//	public static ArrayList<Kitchenware> searchKitchenwareWithPrice(ArrayList<Kitchenware> arr, double r1, double r2){
//		ArrayList<Kitchenware> result = new ArrayList<Kitchenware>();
//		for(Kitchenware val:arr) {
//			if(val.price>=r1 && val.price<=r2) {
//				result.add(val);
//			}
//		}
//		return result;
//	}
//	
//	public static void main(String args[]) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		if(n<=0) {
//			System.out.println("Size is positive");
//		}
//		ArrayList<Kitchenware> arr = new ArrayList<>();
//		for (int i=0; i<n; i++) {
//			int id = sc.nextInt();
//			sc.nextLine();
//			String name= sc.nextLine();
//			String Category= sc.nextLine();
//			double price= sc.nextDouble();
//			Kitchenware obj = new Kitchenware(id, name, Category, price);
//			arr.add(obj);
//		}
//		sc.nextLine();
//		String cat = sc.nextLine();
//		
//		double r1= sc.nextDouble();
//		double r2= sc.nextDouble();
//		double MaxPrice = findMaxPriceBycategory(arr, cat);
//		if(MaxPrice==0.0)
//		{
//			System.out.println("No cat is found");
//		}
//		else {
//			System.out.println("MaxPrice: " + MaxPrice);
//		}
//		
//		ArrayList<Kitchenware> arr1 = searchKitchenwareWithPrice(arr, r1, r2);
//		if(!arr1.isEmpty()) {
//		for(Kitchenware val1: arr1) {
//			System.out.println("ID-"+val1.id);
//			System.out.println("Name-"+val1.name);
//			System.out.println("Category-"+val1.category);
//			System.out.printf("Price-" + "%.1f\n", val1.price);
//			}
//		}
//		else {
//			System.out.println("No Kitchenware found within the given range");
//		}
//	}
//}

