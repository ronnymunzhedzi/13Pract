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
        System.out.println("\n\n\t\tSEARCH ALGORITHM PERFORMANCE COMPARISON");
        System.out.println("================================================================");
        System.out.println("LINEAR SEARCH (Unsorted Array):");
        System.out.println("  Average time: " + fiveD.format(linearAvgTime) + " ms");
        System.out.println("  Standard deviation: " + fourD.format(linearStdDev) + " ms");
        System.out.println();
        System.out.println("BINARY SEARCH (Sorted Array):");
        System.out.println("  Average time: " + fiveD.format(binaryAvgTime) + " ms");
        System.out.println("  Standard deviation: " + fourD.format(binaryStdDev) + " ms");
        System.out.println("================================================================");
        System.out.println("\nExperiment completed with " + repetitions + " random keys");
        System.out.println("Data size: " + n + " records");
        System.out.println("\nThe four required numbers for submission:");
        System.out.println("1. Linear Search Average: " + fiveD.format(linearAvgTime) + " ms");
        System.out.println("2. Linear Search Std Dev: " + fourD.format(linearStdDev) + " ms");
        System.out.println("3. Binary Search Average: " + fiveD.format(binaryAvgTime) + " ms");
        System.out.println("4. Binary Search Std Dev: " + fourD.format(binaryStdDev) + " ms");
    } 
  static boolean readDataFromFile(String filename) {
    try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            ArrayList<Node> tempList = new ArrayList<>();
            String line;
      System.out.println("Reading data from " + filename + "...");

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
              String KeyStr = line.substring (0,5).trim();
              String data = line .substring(5).trim();
              try{
                int key = Integer.parseInt(keyStr);
                tempList.add (new Node(key,data));
              }catch (NumberFormatException e) {
                System.out.println("Skipping line with invalid key: " + line);
              }
            }
      reader.close();
      N = tempList.size();
            records = tempList.toArray(new Node[N]);

            System.out.println("Successfully loaded " + N + " records.");
            return true;

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            System.out.println("Please ensure ulysses.numbered is in the current directory.");
            return false;
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return false;
        }
    }
  static Node linearSearch(int key, Node[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].key == key) {
                return array[i]; 
            }
        }
        return null; 
    }
  static Node binarySearch(int key, Node[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid].key == key) {
                return array[mid];  
            }
           if (array[mid].key < key) {
                left = mid + 1; 
            } else {
                right = mid - 1; 
            }
        }

        return null; 
    }
}
          
  

  
              
              
          

              
    
  
    
      

      
      
      
      
      
      
      
      
      
      
      
      
    

    
    
    
    
    
    
    
    
    
    
      
    
      
    
