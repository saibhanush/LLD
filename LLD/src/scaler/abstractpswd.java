package scaler;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class abstractpswd {
    private String publicKey;
    public String getPublicKey() {
        return publicKey;
    }
    public abstract String encode(String password);

}
