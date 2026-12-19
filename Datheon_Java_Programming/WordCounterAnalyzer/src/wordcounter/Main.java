
package wordcounter;

import java.util.Scanner;
import java.io.IOException;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println("     WORD COUNTER & TEXT ANALYZER");
            System.out.println("======================================");

            System.out.println("1. Analyze Text");
            System.out.println("2. Analyze Text File");
            System.out.println("3. Exit");

            System.out.print("\nEnter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.println("\nEnter Your Text:");
                        System.out.println("(Press Enter on an empty line to finish)");

                        StringBuilder text = new StringBuilder();

                        while (true) {
                            String line = sc.nextLine();

                            if (line.isEmpty()) {
                                break;
                            }

                            if (!text.isEmpty()) {
                                text.append("\n");
                            }

                            text.append(line);
                        }

                        analyzeAndDisplay(text.toString());

                        break;

                    case 2:

                        System.out.print("\nEnter File Path: ");
                        String filePath = sc.nextLine();

                        try {
                            String fileText =
                                    TextFileReader.readFile(filePath);

                            System.out.println("\nFile Read Successfully!");

                            analyzeAndDisplay(fileText);

                        } catch (IOException e) {
                            System.out.println(
                                    "Error Reading File: " + e.getMessage()
                            );
                        }

                        break;

                    case 3:

                        System.out.println(
                                "\nThank You For Using Text Analyzer!"
                        );

                        break;

                    default:

                        System.out.println(
                                "\nInvalid Choice! Please Try Again."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "\nInvalid Input! Please Enter a Number."
                );

                choice = 0;
            }

        } while (choice != 3);

        sc.close();
    }

    // Analyze and display text statistics
    public static void analyzeAndDisplay(String text) {

        WordAnalyzer analyzer = new WordAnalyzer(text);

        System.out.println("\n======================================");
        System.out.println("             TEXT ANALYSIS");
        System.out.println("======================================");

        System.out.println(
                "Total Words       : " + analyzer.countWords()
        );

        System.out.println(
                "Total Characters  : " + analyzer.countCharacters()
        );

        System.out.println(
                "Total Sentences   : " + analyzer.countSentences()
        );

        System.out.println(
                "Unique Words      : " + analyzer.countUniqueWords()
        );

        System.out.println("\n--------------------------------------");
        System.out.println("           WORD FREQUENCY");
        System.out.println("--------------------------------------");

        Map<String, Integer> frequency =
                analyzer.getWordFrequency();

        if (frequency.isEmpty()) {

            System.out.println("No Words Found!");

        } else {

            frequency.entrySet()
                    .stream()
                    .sorted((a, b) -> {
                        int comparison =
                                b.getValue().compareTo(a.getValue());

                        if (comparison == 0) {
                            return a.getKey().compareTo(b.getKey());
                        }

                        return comparison;
                    })
                    .forEach(entry ->
                            System.out.printf(
                                    "%-20s : %d%n",
                                    entry.getKey(),
                                    entry.getValue()
                            )
                    );

            System.out.println("\n--------------------------------------");

            System.out.println(
                    "Most Frequent Word : "
                            + analyzer.getMostFrequentWord()
            );
        }

        System.out.println("======================================");
    }
}
