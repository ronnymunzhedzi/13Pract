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
    
    
      
    
      
    
