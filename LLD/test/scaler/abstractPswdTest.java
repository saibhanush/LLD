package scaler;

import org.junit.jupiter.api.Test;

public class abstractPswdTest {
    @Test
    public void testEncode() {
        abstractPswdTest encoder = new subStringEncoder("public");
        String encoded = encoder.encode("abc");
        String expected = "abpublic";
        assert(encoded.equals(expected));
    }
}
