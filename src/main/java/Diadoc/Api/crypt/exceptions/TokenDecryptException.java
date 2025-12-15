package Diadoc.Api.crypt.exceptions;

public class TokenDecryptException extends Exception {
    public TokenDecryptException(String message) { super(message); }
    public TokenDecryptException(Throwable cause) { super(cause); }
}