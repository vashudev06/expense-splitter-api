package com.final_year.final_year.DTO;

import lombok.Data;

import java.util.List;

@Data
public class GroupMembersDto {
    private long groupId;
    private List<Long> userIds;

    public long getGroupId() {
        return groupId;
    }

    public void setGroupId(long groupId) {
        this.groupId = groupId;
    }

    public List<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<Long> userIds) {
        this.userIds = userIds;
    }
}
