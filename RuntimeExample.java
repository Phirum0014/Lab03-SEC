import java.io.*;
public class RuntimeExample {
    public static void main(String[] args) {
        try {
            // Execute a command
            Runtime runtime = Runtime.getRuntime();
            Process process = runtime.exec("cmd /c dir");
            // Read the output
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
            );
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            // Wait for process completion
            int exitCode = process.waitFor();
            System.out.println("Exit code: " + exitCode);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}