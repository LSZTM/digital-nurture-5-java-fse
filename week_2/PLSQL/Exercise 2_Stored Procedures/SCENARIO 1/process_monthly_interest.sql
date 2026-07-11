-- Scenario 1: Process monthly interest for savings accounts.
CREATE OR REPLACE PROCEDURE ProcessMonthlyInterest
IS
BEGIN
    FOR i IN (SELECT * FROM Account) LOOP
        IF i.Type = 'Savings' THEN
            UPDATE Account
            SET Balance = Balance + (Balance * 0.01)
            WHERE AccountID = i.AccountID;
        END IF;
    END LOOP;
END;
/
