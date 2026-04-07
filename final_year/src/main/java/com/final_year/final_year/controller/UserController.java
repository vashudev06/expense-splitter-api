package com.final_year.final_year.controller;

import com.final_year.final_year.Response.Apiresponse;
import com.final_year.final_year.Response.ResponseBuilder;
import com.final_year.final_year.entity.User;
import com.final_year.final_year.service.UserService;
import com.final_year.final_year.service.UserServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired UserService userService;
    @PostMapping("/create")
    public ResponseEntity<Apiresponse<User>> createUser(@RequestBody User user) {
        User u= userService.createUser(user);
        if(u == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"User Not Found",true));
        }
        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(u,201,"User Created",true));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Apiresponse<User>> readUser(@PathVariable long id) {
        User user = userService.readUser(id);
        if(user == null){
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"User Not Found",true));
        }
        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(user,200,"User Found",true));
    }
    @GetMapping("/get")
    public ResponseEntity<Apiresponse<List<User>>> readUsers() {
        List<User> users=userService.readAllUser();
        if(users == null){
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Users Not Found",true));
        }
        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(users,200,"Users Found",true));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Apiresponse<String>> updateUser(@PathVariable long id, @RequestBody User user) {
            String message = userService.updateUser(id, user);
            if(message == null){
                return ResponseEntity.status(404)
                        .body(ResponseBuilder.buildresponse(null,404,"User Not Found",true));
            }
            return ResponseEntity.ok(
                ResponseBuilder.buildresponse(message,200,"User Updated",true));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Apiresponse<Boolean>> deleteUser(@PathVariable long id) {
        boolean deleted = userService.deleteUser(id);
        if(deleted == true) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null, 404, "User Not Found", true));
        }
        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(deleted,200,"User Delete",true));
    }

}
