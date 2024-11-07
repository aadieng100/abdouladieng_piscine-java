import java.io.*;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        if (args == null || args.length < 2) {
            return;
        }
        String inputFile = args[0];
        String outputFile = args[1];
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("\\s+");
                StringBuilder capitalizedLine = new StringBuilder();
                for (String word : words) {
                    if (!word.isEmpty()) {
                        capitalizedLine.append(Character.toUpperCase(word.charAt(0)))
                                .append(word.substring(1).toLowerCase())
                                .append(" ");
                    }
                }
                if (capitalizedLine.length() > 0) {
                    // Remove the trailing space
                    capitalizedLine.setLength(capitalizedLine.length() - 1);
                    writer.write(capitalizedLine.toString());
                }
            }
        }
    }
}
