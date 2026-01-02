package scaler;
import org.junit.jupiter.api.Test;
public class passwordEncoderTest {
    @Test
    public void encoderr(){
        passwordEncoder encoder = new reverseEncoder();
        String encoded = encoder.encode("samasm");
        assert(encoded.equals("samasm"));
    }
}

