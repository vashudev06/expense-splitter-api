package com.final_year.final_year.repository;

import com.final_year.final_year.entity.GroupMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {
    GroupMember findByGroupIdAndUserId(Long groupId, Long userID);
    List<GroupMember> findByGroupId(Long groupId);
}
