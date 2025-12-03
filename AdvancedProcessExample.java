import java.io.*;
import java.util.concurrent.TimeUnit;
public class AdvancedProcessExample {
    public static void main(String[] args) {
        try {
            ProcessBuilder pb = new ProcessBuilder("ping", "google.com", "-n", "4");
            pb.redirectErrorStream(true);
            Process process = pb.start();
            // Read output in real-time
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
            );
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            // Wait for completion with timeout
            boolean finished = process.waitFor(30, TimeUnit.SECONDS);
            if (finished) {
                System.out.println("Process completed with exit code: " +
                process.exitValue());
            } else {
                System.out.println("Process timed out and was killed");
                process.destroyForcibly();
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}