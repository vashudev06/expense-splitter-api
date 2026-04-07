package com.final_year.final_year.service;

import java.util.Map;

public interface BalanceService {
    Map<Long ,Double > calculateBalance(long groupId);
}
