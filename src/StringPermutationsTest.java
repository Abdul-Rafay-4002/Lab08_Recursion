import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;

public class StringPermutationsTest {

    @Test
    public void testSingleCharacter() {
        Set<String> result = new HashSet<>();
        StringPermutations.generatePermutations("A", "", result);
        assertEquals(1, result.size());
        assertTrue(result.contains("A"));
    }

    @Test
    public void testTwoCharacters() {
        Set<String> result = new HashSet<>();
        StringPermutations.generatePermutations("AB", "", result);
        assertEquals(2, result.size());
        assertTrue(result.contains("AB"));
        assertTrue(result.contains("BA"));
    }

    @Test
    public void testDuplicateCharacters() {
        Set<String> result = new HashSet<>();
        StringPermutations.generatePermutations("AA", "", result);
        assertEquals(1, result.size());
    }

    @Test
    public void testEmptyString() {
        Set<String> result = new HashSet<>();
        StringPermutations.generatePermutations("", "", result);
        assertEquals(1, result.size()); // empty string permutation
        assertTrue(result.contains(""));
    }
}
