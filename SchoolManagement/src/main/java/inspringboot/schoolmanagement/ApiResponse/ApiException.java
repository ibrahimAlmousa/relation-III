package inspringboot.schoolmanagement.ApiResponse;

public class ApiException extends RuntimeException {

    public ApiException(String message){
        super(message);
    }
}
