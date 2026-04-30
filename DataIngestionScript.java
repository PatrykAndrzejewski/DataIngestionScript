import java.io.*;
import java.util.*;
public class DataIngestionScript
{
    public static void main(String[] args) throws Exception
	{
        File folder = new File("DATA");
        File[] files = folder.listFiles();

        //Stores arrays exponentially
        ArrayList<FrogRecord> records = new ArrayList<>();

        for(int i = 0;i<files.length;i++)
        {
            File file = files[i];
            if(file.isFile())
            {
                FrogRecord record = new FrogRecord();
                
                //File Scanner
                Scanner fileReader = new Scanner(file);
                
                while (fileReader.hasNextLine())
                {
                    String line = fileReader.nextLine();

                    String [] parts = line.split("=");

                    if(parts.length == 2)
                    {
                        if (parts[0].equals("day")) record.day = parts[1];
                        if (parts[0].equals("location")) record.location = parts[1];
                        if (parts[0].equals("forgsSeen")) record.frogsSeen = parts[1];
                        if (parts[0].equals("temperature")) record.temperature = parts[1];
                        if (parts[0].equals("humidity")) record.humidity = parts[1];

                    }
                }
                fileReader.close();
                records.add(record);

            }

        }

       
    }

    
}
