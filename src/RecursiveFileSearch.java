import java.io.File;
import java.util.Scanner;

/**
 * Recursively searches for files within a directory and its subdirectories.
 * 
 * @param dir           The directory to search in. Must be a valid directory path.
 * @param fileName      The name of the file to search for.
 * @param caseSensitive If true, performs case-sensitive search; otherwise, ignores case.
 * @return The number of times the file was found in the directory tree.
 *
 * Preconditions:
 *  - dir must exist and be a directory.
 *  - fileName must not be null or empty.
 *
 * Postconditions:
 *  - Returns a non-negative integer representing file occurrences.
 *  - Prints the absolute path of each found file.
 */
public class RecursiveFileSearch {

    // Recursive method to search for files
    public static int searchFile(File dir, String fileName, boolean caseSensitive) {
        int count = 0;

        if (!dir.exists() || !dir.isDirectory()) return 0;

        File[] files = dir.listFiles();
        if (files == null) return 0;

        for (File file : files) {
            if (file.isDirectory()) {
                count += searchFile(file, fileName, caseSensitive); // recursive call
            } else {
                String current = caseSensitive ? file.getName() : file.getName().toLowerCase();
                String target = caseSensitive ? fileName : fileName.toLowerCase();

                if (current.equals(target)) {
                    System.out.println("Found: " + file.getAbsolutePath());
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter directory path: ");
        String dirPath = sc.nextLine();

        System.out.print("Enter file names to search (comma separated): ");
        String[] fileNames = sc.nextLine().split(",");

        System.out.print("Case sensitive search? (true/false): ");
        boolean caseSensitive = sc.nextBoolean();

        File directory = new File(dirPath);
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Invalid directory path.");
            sc.close();
            return;
        }

        for (String name : fileNames) {
            name = name.trim();
            int count = searchFile(directory, name, caseSensitive);
            if (count > 0)
                System.out.println("File '" + name + "' found " + count + " time(s).\n");
            else
                System.out.println("File '" + name + "' not found.\n");
        }

        sc.close();
    }
}
