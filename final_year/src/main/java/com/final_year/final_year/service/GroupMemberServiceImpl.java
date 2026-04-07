package com.final_year.final_year.service;

import com.final_year.final_year.DTO.GroupMemberDto;
import com.final_year.final_year.DTO.GroupMembersDto;
import com.final_year.final_year.entity.Room;
import com.final_year.final_year.entity.GroupMember;
import com.final_year.final_year.entity.User;
import com.final_year.final_year.repository.GroupMemberRepository;
import com.final_year.final_year.repository.GroupRepository;
import com.final_year.final_year.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GroupMemberServiceImpl implements GroupMemberService{
    @Autowired
    private GroupMemberRepository groupMemberRepository;
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private UserRepository userRepository;



    @Override
    public GroupMember addMemberToGroup(GroupMemberDto dto) {
        try{
            Room group = groupRepository.findById(dto.getGroupId())
                            .orElseThrow(() -> new RuntimeException("Group not found"));
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            GroupMember existingMember =
                        groupMemberRepository.findByGroupIdAndUserId(dto.getGroupId(),dto.getUserId());
            if(existingMember == null){
                    GroupMember newMember = new GroupMember();
                    newMember.setGroup(group);
                    newMember.setUser(user);
                    return groupMemberRepository.save(newMember);
            }
        }catch (Exception e){
            throw  new RuntimeException(e);
        }
        return null;
    }

    @Override
    public GroupMember addMembersToGroup(GroupMembersDto dtos) {
        try{
            Room group = groupRepository.findById(dtos.getGroupId())
                    .orElseThrow(()->new RuntimeException("group not found"));
            for(Long userId : dtos.getUserIds()){
                User user = userRepository.findById(userId)
                        .orElseThrow(() -> new RuntimeException("User not found"));
                GroupMember existingMember =
                        groupMemberRepository.findByGroupIdAndUserId(dtos.getGroupId(), userId);
                if(existingMember == null){
                    GroupMember newMember = new GroupMember();

                    newMember.setGroup(group);
                    newMember.setUser(user);
                    return groupMemberRepository.save(newMember);

                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<GroupMember> findByGroupId(Long groupId) {
        try {
            Room group = groupRepository.findById(groupId)
                    .orElseThrow(() -> new RuntimeException("Group not found"));
            List<GroupMember> groupMembers = groupMemberRepository.findByGroupId(groupId);
            return groupMembers;
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean removeMemberFromGroup(Long groupId, Long userId) {
        try{
            Room group = groupRepository.findById(groupId)
                    .orElseThrow(() -> new RuntimeException("Group not found"));
            User user=userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            GroupMember existingMember =groupMemberRepository.findByGroupIdAndUserId(groupId, userId);
            if(existingMember != null){
                groupMemberRepository.delete(existingMember);
                return true;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;

    }

    @Override
    public GroupMember getMemberFromGroup(Long groupId, Long userId) {
        try {
            GroupMember existingMember = groupMemberRepository
                    .findByGroupIdAndUserId(groupId, userId);
            if (existingMember == null) {
                throw new IllegalStateException("GroupMember not found");
            }
            return existingMember;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }




}
