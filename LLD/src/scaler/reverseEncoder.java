package scaler;
public class reverseEncoder implements passwordEncoder {
    @Override
    public String encode(String password) {
        StringBuilder sb = new StringBuilder(password);
        return sb.reverse().toString();
    }
}
