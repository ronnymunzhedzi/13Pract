import java .lang.Math.*;
import java.io.*;
import java.text.*;
import java.util.*;
public class timeMethods{
  static class Node {
    int key;
    String data;
    Node(int key,String data) {
      this.key=key;
      this.data =data;
    }
  }
  public static int N =0:
  public static Node[] records;
  public static void main (String args []) {
    if(!readDataFromFile("ulysses.numbered")) {
      System.out.println("Error reading the file.Exiting...");
      return;
    }
    Node[] sortedRecords = records.clone();
    Arrays.sort(sortedRecords,(a,b) ->Integer.compare(a.key,b.key));
    DecimalFormat twoD = new DecimalFormat( "0.00");
    DecimalFormat fourD = new DecimalFormat("0.0000");
    DecimalFormat fiveD = new DecimalFormat("0.00000");
    long start,finish;
    double linearRunTime = 0 ,linearRuntime2 =0;
    double binaryRunTime = 0, binaryRunTime2 =0;
    double linearTime,BinaryTime;
    int n= N;
    int repetition ,repetitions =30;
    Random rand =new Random();
    double[]linearTimes =new double [repetitions];
    double []binaryTimes =new double [repetitions];
    System.out.println("Starting timing comparison experiment...");
    System.out.println("Total records loaded: " + n);
    System.out.println("Repetitions: " + repetitions);
    System.out.println("----------------------------------------");
    for (repetition = 0; repetition < repetitions; repetition++) {
      int searchKey = rand.nextInt(32654) +1;
      start = System.nanoTime();
      linearSearch(SearchKey, records );
      finish = System .nanoTime();
      linearTime = (double)(finish -start)/1_000_000.0;
      linearTimes[repetition] =linearTime;
      start =System.nanoTime();
      binarySearch(searchKey,sortedRecords);
      finish =System.nanoTime();
      binaryTime = (double)(finish -start)/ 1_000_000.0;
      binaryTimes[repetition] = binaryTime;
      linearRunTime += linearTime;
      linearRunTime2 += (linearTime * linearTime);
      binaryRunTime += binaryTime;
      binaryRunTime2 += (binaryTime * binaryTime);
      if ((repetition + 1) % 5 == 0) {
                System.out.println("Completed " + (repetition + 1) + " repetitions...");
            }
        }
    double linearAvgTime = LinearRunTime / repetitions;
    double linearStdDev = Math.sqrt (( linearRunTime2 -repetitions*linearAvgTime*linearAvgTime) / (repetitions -1));
    double binaryAvgTime =binaryRunTime / repetitions;
    double binaryStdDev = Math.sqrt(( binaryRunTime2 -repetitions *binaryAvgTime *binaryAvgTime)/(repetitions -1));
    
    
      

      
      
      
      
      
      
      
      
      
      
      
      
    

    
    
    
    
    
    
    
    
    
    
      
    
      
    
