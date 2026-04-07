package com.final_year.final_year.controller;

import com.final_year.final_year.DTO.GroupMemberDto;
import com.final_year.final_year.DTO.GroupMembersDto;
import com.final_year.final_year.Response.Apiresponse;
import com.final_year.final_year.Response.ResponseBuilder;
import com.final_year.final_year.entity.GroupMember;
import com.final_year.final_year.service.GroupMemberService;
import com.final_year.final_year.service.GroupMemberServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/member")
public class GroupMemberController {
    @Autowired
    private GroupMemberServiceImpl groupService;
    @PostMapping("/add")
     public ResponseEntity<Apiresponse<GroupMember>> addMemberToGroup(@RequestBody GroupMemberDto dto) {
        GroupMember member = groupService.addMemberToGroup(dto);
        if(member == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"User not found", true));
        }
         return ResponseEntity.status(201)
                 .body(ResponseBuilder.buildresponse(member,201,"User Created",true));

    }
    @PostMapping("/add-members")
    public ResponseEntity<Apiresponse<GroupMember>> addMembersToGroup(@RequestBody GroupMembersDto dtos) {
        GroupMember member = groupService.addMembersToGroup(dtos);
        if(member == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"User not found", true));
        }
        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(member,201,"User Created",true)
        );
    }
    @GetMapping("/group/{groupId}")
    public ResponseEntity<Apiresponse<List<GroupMember>>> findByGroupId(@PathVariable Long groupId) {
        List<GroupMember> members = groupService.findByGroupId(groupId);
        if(members == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Group not found", true));
        }
        return ResponseEntity.status(200)
                .body(ResponseBuilder.buildresponse(members,200,"Group Found",true));
    }
    @GetMapping("/group/{groupId}/user/{userId}")
    public ResponseEntity<Apiresponse<GroupMember>> getMemberFromGroup(@PathVariable Long groupId,@PathVariable long userId) {
        GroupMember member = groupService.getMemberFromGroup(groupId, userId);
        if(member == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"User not found", true));
        }
        return ResponseEntity.status(200)
                .body(ResponseBuilder.buildresponse(member,200,"User Created",true));
    }
    @DeleteMapping("/group/{groupId}/user/{userId}")
    public ResponseEntity<Apiresponse<Boolean>> removeMemberFromGroup(@PathVariable Long groupId,@PathVariable Long userId) {
        boolean remove=groupService.removeMemberFromGroup(groupId, userId);
        if(!remove) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"User not found", true));
            }
        return ResponseEntity.status(200)
                .body(ResponseBuilder.buildresponse(remove,200,"User removed",true));

    }


}
