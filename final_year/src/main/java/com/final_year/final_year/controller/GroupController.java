package com.final_year.final_year.controller;

import com.final_year.final_year.DTO.GroupDto;
import com.final_year.final_year.Response.Apiresponse;
import com.final_year.final_year.Response.ResponseBuilder;
import com.final_year.final_year.entity.Room;
import com.final_year.final_year.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("group")
public class GroupController {
    @Autowired
    private GroupService groupService;
    @PostMapping("/create")
    public ResponseEntity<Apiresponse<Room>> createGroup(@RequestBody GroupDto dto) {
        Room room = groupService.createGroup(dto);
        if(room == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Not Create",true ));
        }
        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(room,201,"Created",true ));
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<Apiresponse<Room>> getGroupById(@PathVariable long id) {
        Room room=groupService.readGroup(id);
        if(room == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Not Create",true ));
        }
        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(room,201,"Created",true ));
    }
    @GetMapping("/get")
    public ResponseEntity<Apiresponse<List<Room>>> readGroupBy() {
        List<Room> room=groupService.readAllGroup();
        if(room == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Not Create",true ));
        }
        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(room,201,"Created",true ));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Apiresponse<String>>  updateGroupById(@PathVariable long id, @RequestBody GroupDto dto) {
        String s=groupService.updateGroup(id, dto);
        if(s == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Not Create",true ));
        }
        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(s,201,"Updated",true ));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Apiresponse<Boolean>> deleteGroupById(@PathVariable long id) {
        boolean result=groupService.deleteGroup(id);
        if(result==false) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Not Create",true ));
        }
        return ResponseEntity.status(200)
                .body(ResponseBuilder.buildresponse(result,200,"Deleted",true ));
    }
}
