package Exceptions;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ErrorHandler {

    private static final String LOG_FILE = "log.txt";

    public static void logSemanticError(Exception e) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println(e.getMessage());
            System.err.println(e.getMessage());
        } catch (IOException ioException) {
            System.err.println("Error writing to log file: " + ioException.getMessage() + "\n");
        }
    }
}
