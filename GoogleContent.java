import java.io.*;
import java.net.*;

public class GoogleContent {
    public static void main(String[] args) {
        try {
            // Create a URL object for Google
            URL url = new URL("https://itc.edu.kh/");

            // Open a connection and read the content
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(url.openStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
