import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * LectureCompendium: one program that demonstrates everything from Weeks 1 to 6.
 *
 *  1. Week 1  : sequence, selection (if / switch), iteration (for / while / do-while), 1D arrays
 *  2. Week 2  : two-dimensional arrays
 *  3. Week 2  : ArrayList
 *  4. Week 3  : FileReader and FileWriter
 *  5. Week 3  : BufferedReader and BufferedWriter
 *  6. Week 4-5: methods (void / value-returning, with / without parameters)
 *  7. Week 5  : method overloading
 *  8. Week 6  : recursion
 *  9. Bonus   : regular expressions (Pattern / Matcher)
 *
 * Compile:  javac LectureCompendium.java
 * Run:      java LectureCompendium
 */
public class LectureCompendium {

    static final Scanner sc = new Scanner(System.in);

    // =====================================================================
    //  INPUT HELPERS (methods that return a value and take parameters)
    // =====================================================================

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

    static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    static int readPositive(String prompt) {
        int value;
        do {                                          // do-while: ask at least once
            value = readInt(prompt);
            if (value < 1) {
                System.out.println("Must be at least 1.");
            }
        } while (value < 1);
        return value;
    }

    static void header(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }

    // =====================================================================
    //  MAIN MENU
    // =====================================================================

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println();
            System.out.println("########## JAVA LECTURE COMPENDIUM ##########");
            System.out.println("1. Week 1   Sequence, selection, iteration, 1D arrays");
            System.out.println("2. Week 2   Two-dimensional arrays");
            System.out.println("3. Week 2   ArrayList");
            System.out.println("4. Week 3   FileReader / FileWriter");
            System.out.println("5. Week 3   BufferedReader / BufferedWriter");
            System.out.println("6. Week 4-5 Methods");
            System.out.println("7. Week 5   Method overloading");
            System.out.println("8. Week 6   Recursion");
            System.out.println("9. Bonus    Regular expressions");
            System.out.println("0. Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1: week1(); break;
                case 2: twoDimensionalArrays(); break;
                case 3: arrayListDemo(); break;
                case 4: fileHandlingDemo(); break;
                case 5: bufferedDemo(); break;
                case 6: methodsDemo(); break;
                case 7: overloadingDemo(); break;
                case 8: recursionDemo(); break;
                case 9: regexDemo(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        sc.close();
    }

    // =====================================================================
    //  WEEK 1: SEQUENCE, SELECTION, ITERATION, 1D ARRAYS
    // =====================================================================

    static void week1() {
        sequenceDemo();
        selectionDemo();
        iterationDemo();
        oneDimensionalArrayDemo();
    }

    // ---- Sequence: statements run in order ----
    static void sequenceDemo() {
        header("Week 1: Sequence");
        int price = readInt("Price: ");
        int quantity = readInt("Quantity: ");
        double discountPercent = readDouble("Discount in percent (e.g. 10): ");

        int total = price * quantity;
        double amountDue = total - (total * discountPercent / 100);
        System.out.println("Total: " + total);
        System.out.println("Amount due: " + amountDue);
    }

    // ---- Selection: if / else-if / else, logical operators, switch ----
    static void selectionDemo() {
        header("Week 1: Selection");
        int score = readInt("Enter a score (0-100): ");

        if (score < 0 || score > 100) {                 // logical OR
            System.out.println("Invalid score");
        } else if (score >= 90) {
            System.out.println("Excellent");
        } else if (score >= 75) {
            System.out.println("Passed");
        } else {
            System.out.println("Needs improvement");
        }

        int day = readInt("Enter a day number (1-7): ");
        switch (day) {
            case 1: System.out.println("Monday");    break;
            case 2: System.out.println("Tuesday");   break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday");  break;
            case 5: System.out.println("Friday");    break;
            case 6: System.out.println("Saturday");  break;
            case 7: System.out.println("Sunday");    break;
            default: System.out.println("Invalid day");
        }
    }

    // ---- Iteration: for, while, do-while ----
    static void iterationDemo() {
        header("Week 1: Iteration");
        int n = readPositive("Count up to (for loop): ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        int countdown = n;
        System.out.print("Countdown (while loop): ");
        while (countdown > 0) {
            System.out.print(countdown-- + " ");
        }
        System.out.println();

        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += i;                                 // accumulator
        }
        System.out.println("Sum of 1 to " + n + " = " + total);

        int valid;
        do {                                            // do-while validation
            valid = readInt("Enter a number from 1 to 10: ");
        } while (valid < 1 || valid > 10);
        System.out.println("Accepted: " + valid);
    }

    // ---- One-dimensional arrays ----
    static void oneDimensionalArrayDemo() {
        header("Week 1: One-dimensional array");
        int n = readPositive("How many scores? ");
        int[] scores = new int[n];

        for (int i = 0; i < scores.length; i++) {
            scores[i] = readInt("Score " + (i + 1) + ": ");
        }

        int total = 0;
        int highest = scores[0];
        int lowest = scores[0];
        for (int s : scores) {                          // enhanced for loop
            total += s;
            if (s > highest) highest = s;
            if (s < lowest) lowest = s;
        }

        System.out.print("Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(" [" + i + "]=" + scores[i]);
        }
        System.out.println();
        System.out.println("Total: " + total);
        System.out.println("Average: " + (double) total / scores.length);   // cast avoids integer division
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
    }

    // =====================================================================
    //  WEEK 2: TWO-DIMENSIONAL ARRAYS
    // =====================================================================

    static void twoDimensionalArrays() {
        header("Week 2: Two-dimensional array");
        int rows = readPositive("Rows: ");
        int cols = readPositive("Columns: ");
        int[][] data = new int[rows][cols];             // [row][column]

        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                data[r][c] = readInt("Value for [" + r + "][" + c + "]: ");
            }
        }

        System.out.println("Table:");
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                System.out.printf("%5d", data[r][c]);
            }
            System.out.println();
        }

        // Row totals and averages: total is reset inside the outer loop
        for (int r = 0; r < data.length; r++) {
            int rowTotal = 0;
            for (int c = 0; c < data[r].length; c++) {
                rowTotal += data[r][c];
            }
            System.out.println("Row " + r + ": total = " + rowTotal
                    + ", average = " + (double) rowTotal / data[r].length);
        }

        // Column totals: swap the loops
        for (int c = 0; c < cols; c++) {
            int colTotal = 0;
            for (int r = 0; r < rows; r++) {
                colTotal += data[r][c];
            }
            System.out.println("Column " + c + " total = " + colTotal);
        }
    }

    // =====================================================================
    //  WEEK 2: ARRAYLIST
    // =====================================================================

    static void arrayListDemo() {
        header("Week 2: ArrayList (task list)");
        ArrayList<String> tasks = new ArrayList<>();
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add  2. View  3. Update  4. Remove  5. Search  6. Clear  0. Back");
            choice = readInt("Choose: ");

            if (choice == 1) {
                tasks.add(readLine("Task: "));                      // add()
            } else if (choice == 2) {
                if (tasks.isEmpty()) {                              // isEmpty()
                    System.out.println("No tasks yet.");
                } else {
                    for (int i = 0; i < tasks.size(); i++) {        // size(), get()
                        System.out.println((i + 1) + ". " + tasks.get(i));
                    }
                    System.out.println(tasks);                      // prints [a, b, c]
                }
            } else if (choice == 3) {
                int num = readInt("Task number to update: ");
                if (num >= 1 && num <= tasks.size()) {
                    tasks.set(num - 1, readLine("New text: "));     // set()
                } else {
                    System.out.println("Invalid number.");
                }
            } else if (choice == 4) {
                int num = readInt("Task number to remove: ");
                if (num >= 1 && num <= tasks.size()) {
                    tasks.remove(num - 1);                          // remove(index)
                    System.out.println("Removed.");
                } else {
                    System.out.println("Invalid number.");
                }
            } else if (choice == 5) {
                String text = readLine("Search for: ");
                System.out.println("Contains? " + tasks.contains(text));       // contains()
                System.out.println("Position: " + tasks.indexOf(text));        // indexOf(): -1 if absent
            } else if (choice == 6) {
                tasks.clear();                                      // clear()
                System.out.println("List cleared.");
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        // ArrayList<Integer>: wrapper type for primitives
        ArrayList<Integer> scores = new ArrayList<>();
        System.out.println("Enter scores for the analyzer (-1 to stop).");
        int s = readInt("Score: ");
        while (s != -1) {                                           // sentinel-controlled loop
            scores.add(s);
            s = readInt("Score: ");
        }
        if (scores.isEmpty()) {
            System.out.println("No scores entered.");
        } else {
            int total = 0;
            int atLeast85 = 0;
            for (int score : scores) {
                total += score;
                if (score >= 85) atLeast85++;
            }
            System.out.println("Scores: " + scores);
            System.out.println("Total: " + total);
            System.out.println("Average: " + (double) total / scores.size());
            System.out.println("Scores at least 85: " + atLeast85);
        }
    }

    // =====================================================================
    //  WEEK 3: FILEREADER AND FILEWRITER (character streams)
    // =====================================================================

    static void fileHandlingDemo() {
        header("Week 3: FileWriter / FileReader");
        int choice;
        do {
            System.out.println();
            System.out.println("1. Write  2. Append  3. Read  4. Copy  5. Uppercase copy  0. Back");
            choice = readInt("Choose: ");

            if (choice == 1 || choice == 2) {
                String fileName = readLine("File name (e.g. notes.txt): ");
                String text = readLine("Text to write: ");
                boolean append = (choice == 2);                     // true = add to end, false = overwrite
                try (FileWriter writer = new FileWriter(fileName, append)) {
                    writer.write(text + System.lineSeparator());
                    System.out.println(append ? "Text appended." : "Text written (old content replaced).");
                } catch (IOException e) {
                    System.out.println("Could not write: " + e.getMessage());
                }
            } else if (choice == 3) {
                String fileName = readLine("File to read: ");
                try (FileReader reader = new FileReader(fileName)) {
                    int ch;
                    while ((ch = reader.read()) != -1) {            // -1 = end of file
                        System.out.print((char) ch);                // int to char
                    }
                } catch (IOException e) {
                    System.out.println("Could not read: " + e.getMessage());
                }
            } else if (choice == 4) {
                String source = readLine("Source file: ");
                String copy = readLine("Name of the copy: ");
                try (FileReader reader = new FileReader(source);
                     FileWriter writer = new FileWriter(copy)) {
                    int ch;
                    while ((ch = reader.read()) != -1) {
                        writer.write(ch);
                    }
                    System.out.println("File copied successfully.");
                } catch (IOException e) {
                    System.out.println("File operation failed: " + e.getMessage());
                }
            } else if (choice == 5) {
                String source = readLine("Input file: ");
                String target = readLine("Uppercase output file: ");
                try (FileReader reader = new FileReader(source);
                     FileWriter writer = new FileWriter(target)) {
                    int ch;
                    while ((ch = reader.read()) != -1) {
                        writer.write(Character.toUpperCase((char) ch));
                    }
                    System.out.println("Uppercase file created.");
                } catch (IOException e) {
                    System.out.println("File processing error: " + e.getMessage());
                }
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    // =====================================================================
    //  WEEK 3: BUFFEREDREADER AND BUFFEREDWRITER
    // =====================================================================

    static void bufferedDemo() {
        header("Week 3: BufferedWriter / BufferedReader");
        int n = readPositive("How many student names? ");
        String fileName = "names.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 1; i <= n; i++) {
                writer.write(readLine("Name " + i + ": "));
                writer.newLine();                                   // line break in the file
            }
            System.out.println("Names saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        System.out.println("STUDENT DIRECTORY");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int count = 1;
            while ((line = reader.readLine()) != null) {            // null = end of file
                System.out.println(count++ + ". " + line);
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }

        // Reading numbers from a file line by line
        String numberFile = readLine("File with one number per line (Enter to skip): ");
        if (!numberFile.isEmpty()) {
            int total = 0;
            int count = 0;
            try (BufferedReader reader = new BufferedReader(new FileReader(numberFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    total += Integer.parseInt(line.trim());
                    count++;
                }
                if (count > 0) {
                    System.out.println("Average: " + (double) total / count);
                } else {
                    System.out.println("The file is empty.");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("A line was not a whole number.");
            }
        }
    }

    // =====================================================================
    //  WEEKS 4-5: METHODS
    //  1. void, no parameters      2. void, with parameters
    //  3. returns a value, none    4. returns a value, with parameters
    // =====================================================================

    // Type 1: void + non-parameterized
    static void showWelcome() {
        System.out.println("Welcome to Java Programming!");
        System.out.println("Let us learn methods.");
    }

    // Type 2: void + parameterized (name and yearLevel are PARAMETERS)
    static void displayStudent(String name, int yearLevel) {
        System.out.println("Student: " + name);
        System.out.println("Year level: " + yearLevel);
    }

    // Type 3: value-returning + non-parameterized
    static int getPassingScore() {
        return 75;
    }

    // Type 4: value-returning + parameterized
    static double calculateAverage(double quiz, double exam) {
        return (quiz + exam) / 2;
    }

    // A void method may use a bare return; to exit early
    static void checkAge(int age) {
        if (age < 0) {
            System.out.println("Age cannot be negative.");
            return;
        }
        System.out.println("Age recorded: " + age);
    }

    // Arrays can be passed to methods
    static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int n : numbers) {
            if (n > max) max = n;
        }
        return max;
    }

    static void methodsDemo() {
        header("Weeks 4-5: Methods");
        showWelcome();                                              // method CALL, no arguments

        String name = readLine("Student name: ");
        int year = readInt("Year level: ");
        displayStudent(name, year);                                 // arguments match the parameters

        int passing = getPassingScore();                            // returned value is stored
        double quiz = readDouble("Quiz score: ");
        double exam = readDouble("Exam score: ");
        double average = calculateAverage(quiz, exam);

        System.out.println("Average: " + average);
        System.out.println("Passing score: " + passing);
        System.out.println(average >= passing ? "Result: Passed" : "Result: Not passed");

        checkAge(readInt("Age: "));

        int[] numbers = new int[3];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = readInt("Number " + (i + 1) + " of 3: ");
        }
        System.out.println("Highest: " + findMax(numbers));
    }

    // =====================================================================
    //  WEEK 5: METHOD OVERLOADING
    //  Same name, different parameter list (number, type, or order).
    //  Changing only the return type or parameter names is NOT overloading.
    // =====================================================================

    // Different number of parameters
    static int add(int a, int b)        { return a + b; }
    static int add(int a, int b, int c) { return a + b + c; }

    // Different types
    static void show(int value)    { System.out.println("Integer: " + value); }
    static void show(double value) { System.out.println("Double: " + value); }
    static void show(String value) { System.out.println("Text: " + value); }

    // Different order
    static void display(String name, int age) { System.out.println(name + " is " + age); }
    static void display(int age, String name) { System.out.println(age + " years old: " + name); }

    // Real-world: area calculator
    static double area(double side)                  { return side * side; }                // square
    static double area(double length, double width)  { return length * width; }             // rectangle
    static double area(double radius, boolean isCircle) { return Math.PI * radius * radius; } // circle

    // printMessage three ways
    static void printMessage() {
        System.out.println("Hello, welcome to Java!");
    }
    static void printMessage(String name) {
        System.out.println("Hello, " + name + "!");
    }
    static void printMessage(String name, int age) {
        System.out.println(name + " is " + age + " years old.");
    }

    // Discount calculator (rates are percents; members get 2% extra)
    static double calculateDiscount(double price) {
        return price - (price * 0.05);
    }
    static double calculateDiscount(double price, double rate) {
        return price - (price * rate / 100);
    }
    static double calculateDiscount(double price, double rate, boolean isMember) {
        double totalRate = isMember ? rate + 2 : rate;
        return price - (price * totalRate / 100);
    }

    static void overloadingDemo() {
        header("Week 5: Method overloading");
        int x = readInt("First whole number: ");
        int y = readInt("Second whole number: ");
        int z = readInt("Third whole number: ");
        System.out.println("add(x, y)    = " + add(x, y));          // 2-parameter version
        System.out.println("add(x, y, z) = " + add(x, y, z));       // 3-parameter version

        show(x);                                                    // int version
        show(readDouble("A decimal number: "));                     // double version
        show(readLine("A word: "));                                 // String version

        String name = readLine("Your name: ");
        int age = readInt("Your age: ");
        display(name, age);                                         // (String, int)
        display(age, name);                                         // (int, String)

        printMessage();
        printMessage(name);
        printMessage(name, age);

        System.out.println("Area of a square (side 5):      " + area(5));
        System.out.println("Area of a rectangle (5 x 3):    " + area(5, 3));
        System.out.printf("Area of a circle (radius 4):    %.2f%n", area(4, true));

        double price = readDouble("Price: ");
        System.out.println("5% off:               " + calculateDiscount(price));
        System.out.println("10% off:              " + calculateDiscount(price, 10));
        System.out.println("10% + 2% (member):    " + calculateDiscount(price, 10, true));
    }

    // =====================================================================
    //  WEEK 6: RECURSION
    //  Every recursive method needs a BASE CASE (stops) and a
    //  RECURSIVE CASE (calls itself with a smaller input).
    // =====================================================================

    static void countdown(int n) {
        if (n == 0) {                                   // base case
            System.out.println("Go!");
        } else {
            System.out.println(n);
            countdown(n - 1);                           // recursive case
        }
    }

    static long factorial(int n) {
        if (n <= 1) {
            return 1;                                   // base case
        }
        return n * factorial(n - 1);                    // recursive case
    }

    static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sum(n - 1);
    }

    static void printDown(int n) {                      // n down to 1
        if (n <= 0) return;
        System.out.print(n + " ");                      // print first, then recurse
        printDown(n - 1);
    }

    static void printUp(int n) {                        // 1 up to n
        if (n <= 0) return;
        printUp(n - 1);                                 // recurse first, then print
        System.out.print(n + " ");
    }

    static int fib(int n) {                             // two base cases, two recursive calls
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    static int countDigits(int n) {
        if (n < 10) return 1;
        return 1 + countDigits(n / 10);
    }

    static void recursionDemo() {
        header("Week 6: Recursion");
        int n = readInt("Enter a number from 0 to 20: ");
        if (n < 0 || n > 20) {                          // keeps factorial inside the range of long
            System.out.println("Out of range.");
            return;
        }

        System.out.println("Countdown:");
        countdown(n);
        System.out.println(n + "! = " + factorial(n));
        System.out.println("Sum of 1 to " + n + " = " + sum(n));

        System.out.print("printDown: ");
        printDown(n);
        System.out.println();
        System.out.print("printUp:   ");
        printUp(n);
        System.out.println();

        if (n <= 30) {
            System.out.println("Fibonacci(" + n + ") = " + fib(n));
        }
        System.out.println("Digits in " + n + " = " + countDigits(n));
    }

    // =====================================================================
    //  BONUS: REGULAR EXPRESSIONS
    // =====================================================================

    static void regexDemo() {
        header("Bonus: Regular expressions");

        String phone = readLine("Mobile number (11 digits starting with 09): ");
        System.out.println(phone.matches("09[0-9]{9}") ? "Valid number" : "Invalid number");

        String email = readLine("Email: ");
        boolean ok = email.matches("[a-zA-Z0-9._]+@[a-zA-Z0-9]+[.][a-z]{2,}");
        System.out.println(ok ? "Valid email" : "Invalid email");

        String text = readLine("Type a sentence with some numbers in it: ");
        Pattern pattern = Pattern.compile("[0-9]+");
        Matcher matcher = pattern.matcher(text);
        int found = 0;
        while (matcher.find()) {                        // find() moves to the next match
            System.out.println("Found number: " + matcher.group());
            found++;
        }
        System.out.println("Numbers found: " + found);
        System.out.println("Numbers replaced with #: " + text.replaceAll("[0-9]+", "#"));
    }
}
