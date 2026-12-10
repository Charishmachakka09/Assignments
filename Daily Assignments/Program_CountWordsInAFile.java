package dailyassignments;

import java.io.File;
import java.io.*;

public class Program_CountWordsInAFile {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
	   File file=new File("D:\\Aug Batch\\paragraph.txt");
       FileReader fr=new FileReader(file);
       BufferedReader br=new BufferedReader(fr);
       String str;
       int totalWordsCount=0;
       while((str=br.readLine())!=null)
       { 
    	   System.out.println(str);
    	   String[] words=str.split(" ");
    	   int lineCount=words.length;
    	   totalWordsCount+=lineCount;
       }
       System.out.println("\nTotal Number of Words:"+totalWordsCount);
	}

}
