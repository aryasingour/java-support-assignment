package org.assignment;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class LoanAccountServiceTest {

    private LoanAccountService service;

    @BeforeEach
    void setUp() {
        service = new LoanAccountService();
    }

    @Test
    void getOverdueLoans_emptyList_returnsEmptyNotNull() {
        List<LoanAccount> result = service.getOverdueLoans(new ArrayList<>());
        assertNotNull(result, "Result should never be null");
        assertTrue(result.isEmpty());
    }

    @Test
    void getOverdueLoans_nullDueDate_doesNotThrow() {
        LoanAccount restructured = new LoanAccount(null, 500.0, "ACC001");
        List<LoanAccount> accounts = List.of(restructured);
        assertDoesNotThrow(() -> service.getOverdueLoans(accounts),
                "Should not throw NPE when dueDate is null");
    }

    @Test
    void getOverdueLoans_nullDueDate_accountExcludedFromResults() {
        LoanAccount restructured = new LoanAccount(null, 500.0, "ACC001");
        List<LoanAccount> result = service.getOverdueLoans(List.of(restructured));
        assertTrue(result.isEmpty(),
                "Account with null dueDate should not appear in overdue list");
    }

    @Test
    void getOverdueLoans_nullAccountInList_doesNotThrow() {
        List<LoanAccount> accounts = new ArrayList<>();
        accounts.add(null);
        assertDoesNotThrow(() -> service.getOverdueLoans(accounts),
                "Should not throw NPE when list contains a null account");
    }

    @Test
    void getOverdueLoans_overdueAccount_isIncluded() {
        Date pastDate = new Date(System.currentTimeMillis() - 86_400_000L);
        LoanAccount overdue = new LoanAccount(pastDate, 1000.0, "ACC002");
        List<LoanAccount> result = service.getOverdueLoans(List.of(overdue));
        assertEquals(1, result.size());
        assertEquals("ACC002", result.get(0).getAccountId());
    }

    @Test
    void getOverdueLoans_zeroBalance_notIncluded() {
        Date pastDate = new Date(System.currentTimeMillis() - 86_400_000L);
        LoanAccount zeroBal = new LoanAccount(pastDate, 0.0, "ACC003");
        List<LoanAccount> result = service.getOverdueLoans(List.of(zeroBal));
        assertTrue(result.isEmpty(),
                "Account with zero outstanding balance should not be overdue");
    }

    @Test
    void getOverdueLoans_futureDueDate_notIncluded() {
        Date futureDate = new Date(System.currentTimeMillis() + 86_400_000L);
        LoanAccount notDue = new LoanAccount(futureDate, 500.0, "ACC004");
        List<LoanAccount> result = service.getOverdueLoans(List.of(notDue));
        assertTrue(result.isEmpty(),
                "Account with future due date should not be overdue");
    }
}
