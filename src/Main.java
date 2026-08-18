import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    // these 3 methods just for organizing
    public static void tabs(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("\t");
        }
    }

    public static void prntDashes() {
        System.out.println("<======================================>");
    }

    public static void solutionScreen(int solutionNumber) {
        prntDashes();
        tabs(4);
        System.out.println("Solution " + solutionNumber);
        prntDashes();
    }

    // Question 1

    /*
    1.Write a program to find all the
    longest words in a given dictionary
    */

    // Solution 1
    public static ArrayList<String> fillArrayString(Scanner input) {
        ArrayList<String> array = new ArrayList<String>();
        boolean isEnough = false;

        while (!isEnough) {
            System.out.print("Please fill your array with strings (type stop to stop): ");
            String userInput = input.nextLine();

            if (userInput.trim().equalsIgnoreCase("stop")) {
                isEnough = true;

                if (array.isEmpty()) {
                    array.add("The array is empty!");
                }
                break;
            } else {
                array.add(userInput);
            }
        }

        return array;
    }

    public static void prntLongestWordsInArray(ArrayList<String> array) {
        int longest = (array.getFirst()).length();

        for (String e : array) {
            if (e.length() >= longest) {
                longest = e.length();
            }
        }

        ArrayList<String> longestWordsArray = new ArrayList<String>();
        for (String e : array) {
            if (e.length() == longest) {
                longestWordsArray.add(e);
            }
        }

        System.out.println("The longest word is/are: " + longestWordsArray);
    }

    public static void startSolution1(Scanner input) {

        solutionScreen(1);
        prntLongestWordsInArray(fillArrayString(input));
    }

    // Question 2

    /*
    2.Write a program that displays the number
    of occurrences of an element in the array
    */

    // Solution 2
    public static ArrayList<Integer> fillArrayInt(Scanner input) {
        ArrayList<Integer> array = new ArrayList<Integer>();
        boolean isEnough = false;

        while (!isEnough) {
            System.out.print("Please fill your array with integers (type stop to stop): ");
            String userInput = input.nextLine();

            if (userInput.trim().equalsIgnoreCase("stop")) {
                isEnough = true;
                break;
            } else {
                array.add(Integer.parseInt(userInput));
            }
        }

        return array;
    }

    public static void prntNumbersFrequencies(ArrayList<Integer> array) {
        int frequency = 0;
        int max = array.getFirst();
        int min = array.getFirst();

        for (int e : array){
            if (e >= max) {
                max = e;
            }
        }
        for (int e : array){
            if (e <= min) {
                min = e;
            }
        }

        for (int i = min; i <= max; i++) {
            for (int e : array) {
                if (e == i) {
                    frequency++;
                }
            }

            if (frequency > 0) {
                System.out.println(i + " occurs " + frequency + " times");
                frequency = 0;
            }
        }
    }

    public static void startSolution2(Scanner input) {
        solutionScreen(2);
        prntNumbersFrequencies(fillArrayInt(input));
    }

    // Question 3

    /*
    3.Write a program to find the k largest elements in a
    given array. Elements in the array can be in any order
    */

    // Solution 3
    public static int findLargestInArray(ArrayList<Integer> array) {
        int largest = array.getFirst();
        for (int e : array) {
            if (e >= largest) {
                largest = e;
            }
        }

        return largest;
    }

    public static void prntLargestKValues(ArrayList<Integer> array, Scanner input) {
        System.out.print("K = number of largest elements to print, Enter (K): ");
        int kInput = input.nextInt();
        input.nextLine();

        ArrayList tempArrayClone = (ArrayList) array.clone();
        ArrayList<Integer> kValues = new ArrayList<Integer>();

        for (int i = 0; i < kInput; i++) {
            int largest = findLargestInArray(tempArrayClone);
            kValues.add(largest);

            tempArrayClone.remove(tempArrayClone.indexOf(largest));
        }

        System.out.println(kInput + " largest elements of the array are: " + kValues);

    }

    public static void startSolution3(Scanner input) {
        solutionScreen(3);

       prntLargestKValues(fillArrayInt(input), input);


    }

    // Question 4

    /*
    Create a method to reverse an array of integers.
    Implement the method without creating a new array
    */

    // Solution 4
    public static ArrayList<Integer> reverseArrayInt(ArrayList<Integer> array) {
        int lastIndex = array.size() - 1;

        for (int i = 0; i <= lastIndex; i++) {
            array.add(lastIndex - i, array.getFirst());
            array.removeFirst();
        }

        array.addFirst(array.getLast());
        array.removeLast();

        return array;
    }

    public static void startSolution4(Scanner input) {
        solutionScreen(4);


        System.out.println("Reversed array:\n" + reverseArrayInt(fillArrayInt(input)));
    }

    // Question 5

    /*
    5. Write a menu-driven Java program with following option:
    1- Accept elements of an array
    2- Display elements of an array
    3- Search the element within array
    4- Sort the array
    5- To Stop the size of the array should be entered by the user
    */

    // Solution 5
    public static void prntMenu() {
        System.out.println("(1) Add an element to the array" +
                        "\n(2) Display the elements of the array" +
                        "\n(3) Search for an element in the array" +
                        "\n(4) Sort the array" +
                        "\n(5) Exit");

        prntDashes();
        System.out.print("Enter your choice: ");
    }

    public static ArrayList<Integer> addElement(ArrayList<Integer> array, Scanner input) {

            System.out.print("Enter an element: ");
            array.add(input.nextInt());
            input.nextLine(); // to catch \n

            return array;
    }

    public static boolean searchForElement(ArrayList<Integer> array, Scanner input) {
        System.out.print("Enter an element to search in the array: ");
        int userInput = input.nextInt();
        input.nextLine(); // to catch \n

        for (int e : array) {
            if (e == userInput) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList<Integer> manualSort(ArrayList<Integer> array) {
        int temp = 0;

        for (int i = 0; i < array.size() - 1; i++) {
            for (int j = 0; j < array.size() - 1 - i; j++) {
                if (array.get(j) > array.get(j + 1)) {
                    temp = array.get(j + 1);
                    array.set(j + 1, array.get(j));
                    array.set(j, temp);
                }
            }
        }

        return array;
    }

    public static void exitScreen() {
        prntDashes();
        tabs(2);
        System.out.println("  Wish you a good luck!");
        prntDashes();
    }

    public static void selectMenu(ArrayList<Integer> array, Scanner input) {

        int selection = 0;

        do {
            System.out.println("Please select from the menu below: ");
            prntMenu();
            selection = input.nextInt();
            input.nextLine(); // to catch \n

            while (selection > 5 || selection < 0) {
                System.out.println("Wrong selection, Please select from the menu below: ");
                prntMenu();
                selection = input.nextInt();
                input.nextLine(); // to catch \n
            }

            switch (selection) {
                case 1:
                    addElement(array, input);
                    prntDashes();
                    break;

                case 2:
                    if (array.isEmpty()) {
                        System.out.println("The array is empty");
                        prntDashes();
                        break;
                    } else {
                        System.out.println("Current array: ");
                        System.out.println(array.toString());
                        prntDashes();
                        break;
                    }

                case 3:
                    if (searchForElement(array, input)) {
                        System.out.println("Yes, element exists in the array");
                        prntDashes();
                        break;
                    } else {
                        System.out.println("No, element does not exists");
                        prntDashes();
                        break;
                    }

                case 4:
                    System.out.println("Your array before sorting: ");
                    System.out.println(array.toString());
                    System.out.println("The array after sorting: ");
                    manualSort(array);
                    System.out.println(array.toString());
                    prntDashes();
                    break;

                case 5:
                    exitScreen();
                    break;

            }
        } while (selection != 5);
    }

    public static void startSolution5(Scanner input) {
        solutionScreen(5);

        ArrayList<Integer> array = new ArrayList<Integer>();
        selectMenu(array, input);
    }

    // Question 6

    /*
    Create a method that generates a random number within a given range.
    Allow the user to specify the range and call the method to display random numbers.
    */

    // Solution 6
    public static void prntRandomFromXtoY(Scanner input) {

        Random random = new Random();

        System.out.print("Enter the minimum random value: ");
        int minRandom = input.nextInt();
        input.nextLine();

        System.out.print("Enter the maximum random value: ");
        int maxRandom = input.nextInt();
        input.nextLine();

        int range = (maxRandom - minRandom);

        System.out.print("How many random values between " + minRandom + " and " + maxRandom + " do you want? ");
        int numberOfRandoms = input.nextInt();
        input.nextLine();

        System.out.println("numbers within the specified range: ");
        for (int i = 0; i < numberOfRandoms; i++) {

            System.out.print(random.nextInt(range + 1) + minRandom + ", ");
        }
        System.out.println();
    }

    public static void startSolution6(Scanner inpupt) {
        solutionScreen(6);
        prntRandomFromXtoY(inpupt);
    }

    // Question 7

     /*
     7. Write a program that checks the strength of a password. Create a method that evaluates a password based on criteria like length, inclusion of special characters, and uppercase/lowercase letters.
        * We have three methods: checkLength, checkSpecialCharacters, and checkUpperCaseLowerCase, each of which assigns a score based on specific criteria.
        * The totalScore is calculated by adding the scores from these methods.
        * Classify the password as strong (8 or more), moderately strong (5 or more), or weak based on the totalScore. - The criteria for scoring:
            • Length: 0-5 characters (0 points), 6-7 characters (2 points), 8 or more characters (3 points).
            • Special characters: Absence (0 points), Presence (2 points).
            • Uppercase and lowercase letters: Absence of both (0 points), presence of both (3 points).
    */

    // Solution 7
    public static int checkLengthStrength(String password) {
        if (password.length() <= 5){
            return 0;
        } else if (password.length() <= 7) {
            return 2;
        } else {
            return 3;
        }
    }

    public static int checkSpecialCharacters(String password) {
        if (password.isEmpty())
            return 0;

        for (Character c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c))
                return 2;
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String password) {
        int upper = 0, lower = 0;

        for (Character c : password.toCharArray()) {
            if (Character.isUpperCase(c)){
                upper++;
                break;
            }
        }

        for (Character c : password.toCharArray()) {
            if (Character.isLowerCase(c)){
                lower++;
                break;
            }
        }

        return ( (upper + lower) == 2 ) ? 3 : 0;
    }

    public static String classifyPassword(String password) {
        int sum = 0;

        sum += checkLengthStrength(password);
        sum += checkSpecialCharacters(password);
        sum += checkUpperCaseLowerCase(password);

        if (sum >= 8)
            return "strong";
        else if (sum >= 5)
            return "moderately strong";
        else
            return "weak";
    }

    public static void startSolution7(Scanner input) {

        solutionScreen(7);
        System.out.println("Strong password must have a special character, Upper case, lower case and length is more than 7");
        System.out.print("Enter a password: ");
        String password = input.nextLine();

        System.out.println("Password is " + classifyPassword(password));
    }

    // Question 8

    /*
    8. Create a method that generates the Fibonacci sequence up to a specified number of terms.

            Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with 0 and 1,
            and each subsequent number in the sequence is the sum of the two preceding ones.
    */

    // Solution 8
    public static int fibonacci(int number) {

        if (number <= 0)
            return 0;
        if (number == 1)
            return 1;


        return fibonacci(number - 1) + fibonacci(number - 2);
    }

    public static void prntFibonacci(int numberOfTerms) {

        for (int i = 0; i < numberOfTerms; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }

    public static void startSolution8(Scanner input) {
        solutionScreen(8);

        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int numberOfTerms = input.nextInt();
        input.nextLine();

        System.out.println("\nFibonacci sequence with " + numberOfTerms + " terms: ");
        prntFibonacci(numberOfTerms);
    }



    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println();

    startSolution1(input);

    startSolution2(input);

    startSolution3(input);

    startSolution4(input);

    startSolution5(input);

    startSolution6(input);

    startSolution7(input);

    startSolution8(input);


    }
}
