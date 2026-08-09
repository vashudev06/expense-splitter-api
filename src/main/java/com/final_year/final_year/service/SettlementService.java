package com.final_year.final_year.service;

import com.final_year.final_year.DTO.SettlementDto;

import java.util.List;

public interface SettlementService {
    public List<SettlementDto> settle(Long groupId);
}
