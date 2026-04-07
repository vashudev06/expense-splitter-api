package com.final_year.final_year.Response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class Apiresponse <T>{
    T response;
    private Integer status;
    private String message;
    private boolean success;
    private String salt;
    private String key;
}
