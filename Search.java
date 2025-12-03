
import java.util.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Search {

    public static void main(String[] args){
        if(args.length != 2){
            System.out.println("Incorrect input command: java Search <pattern> <file>");
            return;
        }
        
        String pattern = args[0];
        String file = args[1];

        if (!file.contains(".txt")){
            System.out.println("Incorrect file name");
            return;
        }

        searchFile(pattern, file);
    }

    public static void searchFile(String pattern, String file){
        try{
            List<String> lines = Files.readAllLines(Paths.get(file));
            lines.forEach(line -> {
                if(line.toLowerCase().contains(pattern.toLowerCase())){
                    System.out.println(line);
                }
            });
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
