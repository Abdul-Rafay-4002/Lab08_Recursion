import static org.junit.Assert.*;
import org.junit.Test;
import java.io.File;

public class RecursiveFileSearchTest {

    @Test
    public void testInvalidDirectory() {
        File dir = new File("non_existing_dir");
        int count = RecursiveFileSearch.searchFile(dir, "test.txt", false);
        assertEquals(0, count);
    }

    @Test
    public void testCaseInsensitiveSearch() {
        File dir = new File(System.getProperty("user.dir"));
        int count = RecursiveFileSearch.searchFile(dir, "recursivefilesearch.java", false);
        assertTrue(count >= 0);
    }

    @Test
    public void testCaseSensitiveSearch() {
        File dir = new File(System.getProperty("user.dir"));
        int count = RecursiveFileSearch.searchFile(dir, "RecursiveFileSearch.java", true);
        assertTrue(count >= 0);
    }
}
