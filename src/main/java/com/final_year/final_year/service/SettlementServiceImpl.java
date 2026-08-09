package com.final_year.final_year.service;

import com.final_year.final_year.DTO.SettlementDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
@Service
public class SettlementServiceImpl implements SettlementService {

    @Autowired
    private BalanceService balanceService;
    @Override
    public List<SettlementDto> settle(Long groupId) {
        Map<Long, Double> balanceMap = balanceService.calculateBalance(groupId);

        List<SettlementDto> result = new ArrayList<>();

        List<Map.Entry<Long, Double>> positive = new ArrayList<>();

        List<Map.Entry<Long, Double>> negative = new ArrayList<>();

        for (Map.Entry<Long, Double> entry : balanceMap.entrySet()) {

            if (entry.getValue() > 0) {
                positive.add(entry);
            } else if (entry.getValue() < 0) {
                negative.add(entry);
            }
        }

        int i = 0, j = 0;

        while (i < positive.size() && j < negative.size()) {

            Long creditor = positive.get(i).getKey();
            double credit = positive.get(i).getValue();

            Long debtor = negative.get(j).getKey();
            double debt = -negative.get(j).getValue();

            double settledAmount = Math.min(credit, debt);

            result.add(new SettlementDto(debtor, creditor, settledAmount));

            positive.get(i).setValue(credit - settledAmount);
            negative.get(j).setValue(-(debt - settledAmount));

            if (positive.get(i).getValue() == 0) i++;
            if (negative.get(j).getValue() == 0) j++;
        }

        return result;
    }
    }

