import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * StudentRecords: a menu-driven ArrayList program.
 *
 * Menu features
 *   1 Add      2 View     3 Search   4 Update   5 Remove
 *   6 Summary  7 Save    8 Load     9 Export report    0 Exit
 *
 * Concepts used
 *   - ArrayList<String> and ArrayList<Integer> (two lists kept in step: same index = same student)
 *   - ArrayList methods: add, get, set, remove, size, isEmpty, contains, indexOf, clear, addAll
 *   - Methods: void/value-returning, with/without parameters, overloading
 *   - File handling: BufferedWriter and BufferedReader (save/load), FileWriter (report)
 *   - Loops (for, while, do-while), if/else, switch, try-with-resources, exception handling
 *
 * Compile:  javac StudentRecords.java
 * Run:      java StudentRecords
 */
public class StudentRecords {

    static final Scanner sc = new Scanner(System.in);
    static final String DATA_FILE = "students.txt";      // save/load file
    static final String REPORT_FILE = "report.txt";      // exported summary
    static final int PASSING = 75;

    static boolean unsaved = false;                      // true when the list changed since the last save

    // =====================================================================
    //  MAIN: the menu loop
    // =====================================================================

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();      // student names
        ArrayList<Integer> scores = new ArrayList<>();    // scores (wrapper type Integer)

        System.out.println("=== STUDENT RECORDS ===");

        // Load the saved file automatically if it exists
        if (new File(DATA_FILE).exists()) {
            int count = loadFromFile(names, scores);
            if (count >= 0) {
                System.out.println("Loaded " + count + " record(s) from " + DATA_FILE);
            }
        }

        int choice;
        do {
            showMenu();
            choice = readInt("Choose: ");

            switch (choice) {
                case 1: addStudent(names, scores);      break;
                case 2: viewAll(names, scores);         break;
                case 3: searchStudent(names, scores);   break;
                case 4: updateScore(names, scores);     break;
                case 5: removeStudent(names, scores);   break;
                case 6: showSummary(names, scores);     break;
                case 7: saveToFile(names, scores);      break;
                case 8: loadMenu(names, scores);        break;
                case 9: exportReport(names, scores);    break;
                case 0: choice = confirmExit(names, scores); break;
                default: System.out.println("Invalid choice. Enter 0 to 9.");
            }
        } while (choice != 0);

        System.out.println("Goodbye!");
        sc.close();
    }

    // =====================================================================
    //  MENU AND INPUT HELPERS
    // =====================================================================

    // void, no parameters
    static void showMenu() {
        System.out.println();
        System.out.println("---------- MENU ----------");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search");
        System.out.println("4. Update a score");
        System.out.println("5. Remove a student");
        System.out.println("6. Summary");
        System.out.println("7. Save to file");
        System.out.println("8. Load from file");
        System.out.println("9. Export report");
        System.out.println("0. Exit");
    }

    // value-returning, with a parameter
    static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    // do-while validation: keeps asking until the score is 0 to 100
    static int readScore(String prompt) {
        int score;
        do {
            score = readInt(prompt);
            if (score < 0 || score > 100) {
                System.out.println("Score must be between 0 and 100.");
            }
        } while (score < 0 || score > 100);
        return score;
    }

    static String readName(String prompt) {
        String name;
        do {
            name = readLine(prompt).trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
            }
        } while (name.isEmpty());
        return name;
    }

    // =====================================================================
    //  OVERLOADED METHODS: same name, different parameter lists
    // =====================================================================

    // numbered row (used by View)
    static void printRecord(int number, String name, int score) {
        System.out.printf("%-4d %-20s %6d  %s%n", number, name, score, remark(score));
    }

    // un-numbered row (used by Search results and the report)
    static void printRecord(String name, int score) {
        System.out.printf("%-20s %6d  %s%n", name, score, remark(score));
    }

    static String remark(int score) {
        return score >= PASSING ? "Passed" : "Needs improvement";
    }

    // =====================================================================
    //  ADD, VIEW, SEARCH, UPDATE, REMOVE (ArrayList methods in action)
    // =====================================================================

    static void addStudent(ArrayList<String> names, ArrayList<Integer> scores) {
        String name = readName("Student name: ");

        if (findIndex(names, name) != -1) {                  // already in the list?
            System.out.println(name + " is already in the list. Use Update to change the score.");
            return;                                          // early exit from a void method
        }

        int score = readScore("Score (0-100): ");
        names.add(name);                                     // add() to BOTH lists
        scores.add(score);
        unsaved = true;
        System.out.println("Added " + name + ". Total students: " + names.size());
    }

    static void viewAll(ArrayList<String> names, ArrayList<Integer> scores) {
        if (names.isEmpty()) {                               // isEmpty()
            System.out.println("No students yet. Choose 1 to add one or 8 to load a file.");
            return;
        }
        System.out.printf("%-4s %-20s %6s  %s%n", "No.", "Name", "Score", "Remark");
        for (int i = 0; i < names.size(); i++) {             // size()
            printRecord(i + 1, names.get(i), scores.get(i)); // get()
        }
        System.out.println("Total: " + names.size() + " student(s)");
    }

    // Partial, case-insensitive search on the name
    static void searchStudent(ArrayList<String> names, ArrayList<Integer> scores) {
        if (names.isEmpty()) {
            System.out.println("Nothing to search. The list is empty.");
            return;
        }
        String keyword = readLine("Search name (or part of a name): ").trim().toLowerCase();

        int matches = 0;
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).toLowerCase().contains(keyword)) {
                if (matches == 0) {
                    System.out.printf("%-20s %6s  %s%n", "Name", "Score", "Remark");
                }
                printRecord(names.get(i), scores.get(i));    // overloaded printRecord
                matches++;
            }
        }
        if (matches == 0) {
            System.out.println("No student found matching \"" + keyword + "\".");
        } else {
            System.out.println(matches + " match(es) found.");
        }
    }

    static void updateScore(ArrayList<String> names, ArrayList<Integer> scores) {
        if (names.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }
        String name = readName("Name of the student to update: ");
        int index = findIndex(names, name);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Current score of " + names.get(index) + ": " + scores.get(index));
        int newScore = readScore("New score (0-100): ");
        scores.set(index, newScore);                         // set() replaces the item at that index
        unsaved = true;
        System.out.println("Score updated.");
    }

    static void removeStudent(ArrayList<String> names, ArrayList<Integer> scores) {
        if (names.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }
        String name = readName("Name of the student to remove: ");
        int index = findIndex(names, name);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }
        String removed = names.remove(index);                // remove(index) returns the removed item
        scores.remove(index);                                // keep both lists in step
        unsaved = true;
        System.out.println("Removed " + removed + ".");
    }

    // Exact, case-insensitive match. Returns the index, or -1 if not found.
    static int findIndex(ArrayList<String> names, String name) {
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    // =====================================================================
    //  SUMMARY (value-returning methods with parameters)
    // =====================================================================

    static int computeTotal(ArrayList<Integer> scores) {
        int total = 0;
        for (int score : scores) {                           // enhanced for loop
            total += score;
        }
        return total;
    }

    static double computeAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return 0;
        }
        return (double) computeTotal(scores) / scores.size();   // cast avoids integer division
    }

    static int indexOfHighest(ArrayList<Integer> scores) {
        int best = 0;
        for (int i = 1; i < scores.size(); i++) {
            if (scores.get(i) > scores.get(best)) {
                best = i;
            }
        }
        return best;
    }

    static int indexOfLowest(ArrayList<Integer> scores) {
        int worst = 0;
        for (int i = 1; i < scores.size(); i++) {
            if (scores.get(i) < scores.get(worst)) {
                worst = i;
            }
        }
        return worst;
    }

    static int countAtLeast(ArrayList<Integer> scores, int limit) {
        int count = 0;
        for (int score : scores) {
            if (score >= limit) {
                count++;
            }
        }
        return count;
    }

    static void showSummary(ArrayList<String> names, ArrayList<Integer> scores) {
        if (names.isEmpty()) {
            System.out.println("No data to summarize.");
            return;
        }
        int hi = indexOfHighest(scores);
        int lo = indexOfLowest(scores);
        int passed = countAtLeast(scores, PASSING);

        System.out.println("---------- SUMMARY ----------");
        System.out.println("Number of students : " + names.size());
        System.out.println("Total of all scores: " + computeTotal(scores));
        System.out.printf("Average score      : %.2f%n", computeAverage(scores));
        System.out.println("Highest score      : " + scores.get(hi) + " (" + names.get(hi) + ")");
        System.out.println("Lowest score       : " + scores.get(lo) + " (" + names.get(lo) + ")");
        System.out.println("Passed (>= " + PASSING + ")    : " + passed);
        System.out.println("Needs improvement  : " + (names.size() - passed));
    }

    // =====================================================================
    //  FILE HANDLING
    //  Each line of students.txt looks like:  Ana Santos,92
    // =====================================================================

    // BufferedWriter: writes one student per line. Returns true when it worked.
    static boolean saveToFile(ArrayList<String> names, ArrayList<Integer> scores) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (int i = 0; i < names.size(); i++) {
                writer.write(names.get(i) + "," + scores.get(i));
                writer.newLine();                            // line break in the file
            }
            unsaved = false;
            System.out.println("Saved " + names.size() + " record(s) to " + DATA_FILE);
            return true;
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
            return false;
        }
    }

    // BufferedReader: reads line by line until readLine() returns null.
    // Returns the number of records loaded, or -1 if the file could not be read.
    static int loadFromFile(ArrayList<String> names, ArrayList<Integer> scores) {
        ArrayList<String> loadedNames = new ArrayList<>();
        ArrayList<Integer> loadedScores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int comma = line.lastIndexOf(',');
                if (comma <= 0) {
                    continue;                                // skip blank or malformed lines
                }
                try {
                    String name = line.substring(0, comma).trim();
                    int score = Integer.parseInt(line.substring(comma + 1).trim());
                    loadedNames.add(name);
                    loadedScores.add(score);
                } catch (NumberFormatException e) {
                    System.out.println("Skipped a bad line: " + line);
                }
            }
        } catch (IOException e) {                            // includes FileNotFoundException
            System.out.println("Could not load: " + e.getMessage());
            return -1;
        }

        // Only replace the current data after the whole file was read successfully
        names.clear();
        scores.clear();
        names.addAll(loadedNames);
        scores.addAll(loadedScores);
        unsaved = false;
        return names.size();
    }

    // Asks first when loading would overwrite unsaved changes
    static void loadMenu(ArrayList<String> names, ArrayList<Integer> scores) {
        if (unsaved) {
            String answer = readLine("You have unsaved changes. Loading will replace them. Continue? (y/n): ");
            if (!answer.trim().equalsIgnoreCase("y")) {
                System.out.println("Load cancelled.");
                return;
            }
        }
        int count = loadFromFile(names, scores);
        if (count >= 0) {
            System.out.println("Loaded " + count + " record(s) from " + DATA_FILE);
        }
    }

    // FileWriter: writes a readable report (overwrites report.txt each time)
    static void exportReport(ArrayList<String> names, ArrayList<Integer> scores) {
        if (names.isEmpty()) {
            System.out.println("Nothing to export. The list is empty.");
            return;
        }
        try (FileWriter writer = new FileWriter(REPORT_FILE)) {
            String nl = System.lineSeparator();
            writer.write("STUDENT REPORT" + nl);
            writer.write("==============" + nl);
            for (int i = 0; i < names.size(); i++) {
                writer.write((i + 1) + ". " + names.get(i) + " - " + scores.get(i)
                        + " (" + remark(scores.get(i)) + ")" + nl);
            }
            writer.write(nl);
            writer.write("Students: " + names.size() + nl);
            writer.write("Average : " + String.format("%.2f", computeAverage(scores)) + nl);
            int hi = indexOfHighest(scores);
            writer.write("Highest : " + scores.get(hi) + " (" + names.get(hi) + ")" + nl);
            writer.write("Passed  : " + countAtLeast(scores, PASSING) + nl);
            System.out.println("Report written to " + REPORT_FILE);
        } catch (IOException e) {
            System.out.println("Could not write the report: " + e.getMessage());
        }
    }

    // =====================================================================
    //  EXIT: offers to save unsaved changes. Returns 0 to exit, or -1 to stay.
    // =====================================================================

    static int confirmExit(ArrayList<String> names, ArrayList<Integer> scores) {
        if (!unsaved) {
            return 0;
        }
        String answer = readLine("You have unsaved changes. Save before exiting? (y/n/c to cancel): ")
                .trim().toLowerCase();
        if (answer.equals("c")) {
            System.out.println("Exit cancelled.");
            return -1;                                       // -1 keeps the menu loop running
        }
        if (answer.equals("y")) {
            return saveToFile(names, scores) ? 0 : -1;       // stay if saving failed
        }
        return 0;                                            // exit without saving
    }
}
