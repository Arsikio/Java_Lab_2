import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringProcessorTest {

    // Тесты 1 пункт
    @Test
    void testMultiplyStringPositiveN() {
        assertEquals("abcabcabc", StringProcessor.multiplyString("abc", 3));
    }

    @Test
    void testMultiplyStringZeroN() {
        assertEquals("", StringProcessor.multiplyString("abc", 0));
    }

    @Test
    void testMultiplyStringNegativeN() {
        assertThrows(IllegalArgumentException.class, () -> {
            StringProcessor.multiplyString("abc", -1);
        });
    }

    @Test
    void testMultiplyStringEmptyS() {
        assertEquals("", StringProcessor.multiplyString("", 5));
    }

    @Test
    void testMultiplyStringNullS() {
        assertEquals("", StringProcessor.multiplyString(null, 5));
    }

    //тесты 2 пункт
    @Test
    void countOccurrences() {
        assertEquals(3, StringProcessor.countOccurrences("abc_abc_abc", "abc" ));
    }

    @Test
    void countOccurrences2() {
        assertEquals(0, StringProcessor.countOccurrences("", "abc" ));
    }

    @Test
    void countOccurrences3() {
        assertThrows(IllegalArgumentException.class, () -> {
            StringProcessor.countOccurrences("abc_abc_abc", "");
        });
    }

    //тесты 3 пункт
    @Test
    void replaceNumber() {
        assertEquals("один4три", StringProcessor.replaceNumber("143"));
    }


    //тесты 4 пункт
    @Test
    void testRemoveEverySecondCharEvenLength() {
        StringBuilder sb = new StringBuilder("12345678");
        StringProcessor.removeEverySecondChar(sb);
        assertEquals("1357", sb.toString());
    }

    @Test
    void testRemoveEverySecondCharOddLength() {
        StringBuilder sb = new StringBuilder("abcdefg");
        StringProcessor.removeEverySecondChar(sb);
        assertEquals("aceg", sb.toString());
    }

    @Test
    void testRemoveEverySecondCharShortString() {
        StringBuilder sb = new StringBuilder("A");
        StringProcessor.removeEverySecondChar(sb);
        assertEquals("A", sb.toString());
    }

    @Test
    void testRemoveEverySecondCharNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            StringProcessor.removeEverySecondChar(null);
        });
    }


    //тесты 5 пункт
    @Test
    void testReverseWordsNormal() {
        assertEquals(" dd cc bbb aaa", StringProcessor.reverseWords(" aaa bbb cc dd"));
    }

    @Test
    void testReverseWordsExtraSpaces() {
        assertEquals("  world!   hello  ", StringProcessor.reverseWords("  hello   world!  "));
    }

    @Test
    void testReverseWordsSingleWord() {
        assertEquals("   Java  ", StringProcessor.reverseWords("   Java  "));
    }

    @Test
    void testReverseWordsEmptyOrNull() {
        assertEquals("", StringProcessor.reverseWords(""));
        assertEquals("   ", StringProcessor.reverseWords("   "));
        assertNull(StringProcessor.reverseWords(null));
    }

    //тесты 6 пункт
    @Test
    void testReplaceHexNormal() {
        assertEquals("Васе 16 лет", StringProcessor.replaceHex("Васе 0x00000010 лет"));
    }

    @Test
    void testReplaceHexMultiple() {
        assertEquals("255 и 10", StringProcessor.replaceHex("0x000000FF и 0x0A"));
    }

    @Test
    void testReplaceHexNoHex() {
        assertEquals("Просто текст без чисел", StringProcessor.replaceHex("Просто текст без чисел"));
    }

    @Test
    void testReplaceHexEmptyOrNull() {
        assertEquals("", StringProcessor.replaceHex(""));
        assertNull(StringProcessor.replaceHex(null));
    }

}