package Train;
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

class Train{
    int trainID;
    String Source;
    String Destination;
    double fare;
    
    public Train(int trainID, String source, String destination, double fare) {
        this.trainID= trainID;
        this.Source= source;
        this.Destination= destination;
        this.fare = fare;
    }
    
    public int getTrainID() {
        return this.trainID;
    }
    public String getSource() {
        return this.Source;
    }
    public String getDestination() {
        return this.Destination;
    }
    public double getFare() {
        return this.fare;
    }
    
    public void setTrainID(int TrainID) {
        this.trainID=TrainID;
    }
    public void setSource(String source) {
        this.Source=source;
    }
    public void setDestination(String destination) {
        this.Destination= destination;
    }
    public void setFare(double fare) {
        this.fare=fare;
    }
}
public class Solution {
    public static double totalFareBySourceAndFare(ArrayList<Train> arr, String Source, double Fare) {
        int count =0;
        double total =0;
        
        for(Train val:arr) {
            if(val.getSource().equalsIgnoreCase(Source) && val.getFare()>Fare) {
                    total=val.getFare() + total;
                    count++;
            }
        }
        return total;
    }
    
    public static void searchTrainByFareAndDestination(ArrayList<Train> arr, String PDes, double Pfare) {
        double i = 0;
        int count =0;
        for(Train val:arr) {
            if(val.getDestination().equalsIgnoreCase(PDes) && val.getFare()<Pfare) {
                count++;
                System.out.println("TrainID:"+ val.getTrainID());
                System.out.println("Source:" + val.getSource());
                System.out.println("Dest:" + val.getDestination());
                System.out.println("Fare:"+ val.getFare());
            }
        }
        if(count<=0) {
            System.out.println("No Train found with mentioned Fare and Destination");
        }
    }
    
    public static void main(String args[] ) throws Exception {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT */
     Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            ArrayList<Train> train = new ArrayList<Train>();
            for (int i=0; i<n; i++) {
                int trainID = sc.nextInt();
                sc.nextLine();
                String source = sc.nextLine();
                String destination = sc.nextLine();
                double fare = sc.nextDouble();
                Train obj = new Train(trainID, source, destination, fare);
                train.add(obj);
            }
            sc.nextLine();
            String Sou = sc.nextLine();
            String Des = sc.nextLine();
            double Ifare = sc.nextDouble();
            if(Sou.equalsIgnoreCase("null") || Des.equalsIgnoreCase("null")){
                System.out.println("Source/destination can't be null");
            } else if(Ifare<0) {
                System.out.println("Fare can't be negative");
            } else{
            double TotalVal = totalFareBySourceAndFare(train, Sou, Ifare);
            if(TotalVal>1500) {
                System.out.println("Total Fare:" + TotalVal);
            }
            else if(TotalVal<=1500 && TotalVal>1) {
                TotalVal = TotalVal - (TotalVal*0.1);
                System.out.println("Total Fare(post deduct):" + TotalVal);
            }else if(TotalVal==0){
                System.out.println("No Train found for the mentioned parameters");
            }
        
            searchTrainByFareAndDestination(train, Des, Ifare);
            }
            }
}