package com.final_year.final_year.Response;

public class ResponseBuilder {
    public static <T> Apiresponse<T> buildresponse(T data ,int status,String message,boolean success) {
        Apiresponse<T> response=new Apiresponse<>();
            response.setResponse(data);
            response.setStatus(status);
            response.setMessage(message);
            response.setSuccess( success);
            return response;
    }
}
