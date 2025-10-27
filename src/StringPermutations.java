import java.util.*;

/**
 * Recursively generates all permutations of a given string.
 *
 * @param str    The input string whose permutations are to be generated.
 * @param result The partially built permutation string (used during recursion).
 * @param set    A Set used to store unique permutations.
 *
 * Preconditions:
 *  - str may be empty but not null.
 *  - result must not be null.
 *  - set must be initialized before calling this method.
 *
 * Postconditions:
 *  - All unique permutations of the input string are added to the set.
 *  - The method performs no return but modifies the provided set.
 */
public class StringPermutations {

    // Recursive function to generate all permutations
    public static void generatePermutations(String str, String result, Set<String> set) {
        if (str.isEmpty()) {
            set.add(result);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String remaining = str.substring(0, i) + str.substring(i + 1);
            generatePermutations(remaining, result + ch, set);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.print("Include duplicate permutations? (true/false): ");
        boolean includeDuplicates = sc.nextBoolean();

        Set<String> permutations;
        if (includeDuplicates)
            permutations = new LinkedHashSet<>(); // may include duplicates manually
        else
            permutations = new HashSet<>(); // remove duplicates automatically

        generatePermutations(input, "", permutations);

        System.out.println("\nAll Permutations:");
        for (String s : permutations) System.out.println(s);

        System.out.println("\nTotal permutations generated: " + permutations.size());
        sc.close();
    }
}
