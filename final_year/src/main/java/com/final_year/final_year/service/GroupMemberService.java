package com.final_year.final_year.service;

import com.final_year.final_year.DTO.GroupMemberDto;
import com.final_year.final_year.DTO.GroupMembersDto;
import com.final_year.final_year.entity.GroupMember;

import java.util.List;

public interface GroupMemberService {
    GroupMember addMemberToGroup(GroupMemberDto dto);
    GroupMember addMembersToGroup(GroupMembersDto dtos);
    List<GroupMember> findByGroupId(Long groupId);
    boolean removeMemberFromGroup(Long groupId, Long userId);
    GroupMember getMemberFromGroup(Long groupId, Long userId);

}
