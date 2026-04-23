package org.assignment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LoanAccountService {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX 1: Changed null to new ArrayList<>() — result was null,
        // calling result.add() caused NullPointerException
        List<LoanAccount> result = new ArrayList<>();

        for (LoanAccount account : accounts) {

            // FIX 2: Added null check for account itself
            if (account == null) {
                continue;
            }

            // FIX 3: Added null check for dueDate — may be null for
            // restructured accounts, calling .before() on null threw NPE
            if (account.getDueDate() != null
                    && account.getDueDate().before(new Date())) {

                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }
        return result;
    }
}
