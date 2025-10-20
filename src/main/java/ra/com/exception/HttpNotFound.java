package ra.com.exception;

public class HttpNotFound extends RuntimeException{
    public HttpNotFound(String message){
        super(message);
    }
}
