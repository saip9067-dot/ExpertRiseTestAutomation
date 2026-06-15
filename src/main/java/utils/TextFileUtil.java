package utils;

import java.io.*;
import java.nio.file.Files;
import java.util.List;

public class TextFileUtil {

    // S1 - Create Text File
    public static File createTextFile(String fileName, String directoryPath) {

        File file = new File(directoryPath, fileName + ".txt");

        try {

            File directory = new File(directoryPath);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return file;
    }

    // S2 - Write Data
    public static void writeToTextFile(File file, String content) {

        try (FileWriter writer = new FileWriter(file)) {

            writer.write(content);

            System.out.println("Data written successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // S3 - Read Complete File
    public static String readFromTextFile(File file) {

        StringBuilder data = new StringBuilder();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                data.append(line).append("\n");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data.toString();
    }

    // S4 - Append Data
    public static void appendToTextFile(File file, String content) {

        try (FileWriter writer =
                     new FileWriter(file, true)) {

            writer.write("\n" + content);

            System.out.println("Data appended");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // S5 - Read Specific Line
    public static String readLineFromTextFile(
            File file,
            int lineNumber) {

        try {

            List<String> lines =
                    Files.readAllLines(file.toPath());

            if (lineNumber > 0 &&
                    lineNumber <= lines.size()) {

                return lines.get(lineNumber - 1);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return "Line not found";
    }


    // Main Method
    public static void main(String[] args) {

        String directory =
                System.getProperty("user.dir");

        File file =
                createTextFile(
                        "SampleFile",
                        directory);

        writeToTextFile(
                file,
                "Hello\nWelcome");

        appendToTextFile(
                file,
                "This is appended");

        System.out.println("\nComplete File:");

        System.out.println(
                readFromTextFile(file));

        System.out.println(
                "Line 2: "
                        + readLineFromTextFile(
                        file,
                        2));
    }
}
