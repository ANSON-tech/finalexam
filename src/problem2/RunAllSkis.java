package problem2;

import java.io.FileInputStream;
import java.io.InputStream;

public class RunAllSkis {

    public static void main(String[] args) throws Exception {

        String basePath = "src/problem2/";
        InputStream originalIn = System.in;

        for (int i = 1; i <= 3; i++) {
            String fileName = basePath + "ski_input" + i + ".txt";

            System.out.println("=====================================");
            System.out.println("Running ski_input" + i + ".txt");
            System.out.println("=====================================");

            try (FileInputStream fis = new FileInputStream(fileName)) {
                System.setIn(fis);
                Ski.main(new String[0]);
            }

            System.setIn(originalIn);
            System.out.println();
        }
    }
}
