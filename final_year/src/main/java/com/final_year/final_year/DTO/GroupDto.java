package com.final_year.final_year.DTO;

import lombok.Data;

@Data
public class GroupDto {
    private String groupname;
    private long userId;

    public String getGroupname() {
        return groupname;
    }

    public long getUserId() {
        return userId;
    }
}
