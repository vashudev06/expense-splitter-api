package com.final_year.final_year.DTO;

import lombok.Data;

import java.util.List;

@Data
public class GroupMemberDto {
    private long userId;
    private long groupId;

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public long getGroupId() {
        return groupId;
    }

    public void setGroupId(long groupId) {
        this.groupId = groupId;
    }
}
