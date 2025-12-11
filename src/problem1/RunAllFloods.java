package problem1;

import java.io.FileInputStream;
import java.io.InputStream;


public class RunAllFloods {

    public static void main(String[] args) throws Exception {

   
        String basePath = "src/problem1/";

     
        InputStream originalIn = System.in;

        for (int i = 1; i <= 12; i++) {
            String fileName = basePath + "flood_" + i + ".txt";

            System.out.println("================================");
            System.out.println("Running input file: flood_" + i + ".txt");
            System.out.println("================================");

            try (FileInputStream fis = new FileInputStream(fileName)) {
            
                System.setIn(fis);

              
                Flood.main(new String[0]);
            }

         
            System.setIn(originalIn);

            System.out.println(); 
        }
    }
}
