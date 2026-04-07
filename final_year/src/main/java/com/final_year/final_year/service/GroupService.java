package com.final_year.final_year.service;

import com.final_year.final_year.DTO.GroupDto;
import com.final_year.final_year.entity.Room;

import java.util.List;

public interface GroupService {
    Room createGroup(GroupDto dto);
    List<Room> readAllGroup();
    boolean deleteGroup(long id);
    String updateGroup(long id,GroupDto dto);
    Room readGroup(long id);
}
