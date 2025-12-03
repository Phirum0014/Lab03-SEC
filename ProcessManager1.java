import java.io.*;
public class ProcessManager1 {
    public static void main(String[] args) {
        try {
            // Create a ProcessBuilder for notepad
            ProcessBuilder pb = new ProcessBuilder("notepad.exe");
            // Start the process
            Process process = pb.start();
            // Wait for the process to complete
            int exitCode = process.waitFor();
            System.out.println("Process exited with code: " + exitCode);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}