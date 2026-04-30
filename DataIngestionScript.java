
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
                //creates the object for the record to work
                FrogRecord record = new FrogRecord();
                
                //File Scanner
                Scanner fileReader = new Scanner(file);
                

                while (fileReader.hasNextLine())
                {
                    String line = fileReader.nextLine();
                    
                    //Array for parts
                    String [] parts = line.split("=");
                    
                    if(parts.length == 2)
                    {
                        if (parts[0].equals("day")) record.day = parts[1];
                        if (parts[0].equals("location")) record.location = parts[1];
                        if (parts[0].equals("frogsSeen")) record.frogsSeen = parts[1];
                        if (parts[0].equals("temperature")) record.temperature = parts[1];
                        if (parts[0].equals("humidity")) record.humidity = parts[1];
                    }
                }

                //finnishes fileReader
                fileReader.close();
                records.add(record);

            }

        }
        //Writing the CSV
        FileWriter Fwriter = new FileWriter("OutputCSV/frogs.csv");

        //writes the base for the csv in the file
        Fwriter.write("day,location,frogsSeen,temperature,humidity\n");
        
        for(FrogRecord record : records)
        {
            Fwriter.write(
                safe(record.day) + "," +
                safe(record.location) + "," +
                safe(record.frogsSeen) + "," +
                safe(record.temperature) + "," +
                safe(record.humidity) + "\n"
            );
        }
        Fwriter.close();

        //Shows The file excecuted
        System.out.println("Done!");
    }

    //prevents exception
    public static String safe(String value)
    {
        if (value == null) return "";
        return value;
    }
}
