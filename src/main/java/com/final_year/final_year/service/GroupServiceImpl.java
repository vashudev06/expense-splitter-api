package com.final_year.final_year.service;

import com.final_year.final_year.DTO.GroupDto;
import com.final_year.final_year.entity.GroupMember;
import com.final_year.final_year.entity.Room;
import com.final_year.final_year.entity.User;
import com.final_year.final_year.repository.GroupMemberRepository;
import com.final_year.final_year.repository.GroupRepository;
import com.final_year.final_year.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class GroupServiceImpl implements GroupService {
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private GroupMemberRepository groupMemberRepository;

    @Override
    public Room createGroup(GroupDto dto) {

            User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
            Room group = new Room();
            group.setGroupname(dto.getGroupname());
            group.setCreatedBy(user);
            Room savedgroup= groupRepository.save(group);
            GroupMember member = new GroupMember();

            member.setGroup(savedgroup);
            member.setUser(user);

            groupMemberRepository.save(member);
            return savedgroup;

    }

    @Override
    public List<Room> readAllGroup() {
        try {
            List<Room> groups = groupRepository.findAll();
            List<Room> gr = new ArrayList<>();
            for (Room group : groups) {
                Room g = new Room();
                g.setCreatedBy(group.getCreatedBy());
                g.setId(group.getId());
                g.setGroupname(group.getGroupname());
                gr.add(g);
            }
            return gr;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteGroup(long id) {
        try {
            if (groupRepository.existsById(id)) {
                groupRepository.deleteById(id);
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String updateGroup(long id, GroupDto dto) {

        try {
            if (groupRepository.existsById(id)) {
                Room g = groupRepository.findById(id).get();
                if(dto.getGroupname()!=null) {
                    g.setGroupname(dto.getGroupname());
                }
                groupRepository.save(g);
                return dto.getGroupname();
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
        return "Not Found";
    }

    @Override
    public Room readGroup(long id) {
        try {

            Room g = groupRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Group not found"));
            Room g1 = new Room();
            g1.setCreatedBy(g.getCreatedBy());
            g1.setId(g.getId());
            g1.setGroupname(g.getGroupname());
            return g1;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
