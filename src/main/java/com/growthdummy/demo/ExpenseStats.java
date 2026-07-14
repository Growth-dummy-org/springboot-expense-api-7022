package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 2). */
public final class ExpenseStats {

    private ExpenseStats() {
    }

    public static int count(List<Expense> items) {
        return items == null ? 0 : items.size();
    }
}
