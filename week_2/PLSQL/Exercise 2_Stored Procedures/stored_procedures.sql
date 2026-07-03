-- Scenario 1:
-- The bank needs to process monthly interest for all savings accounts.
-- Write a stored procedure ProcessMonthlyInterest that updates savings balances by 1%.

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

-- Scenario 2:
-- The bank wants to implement a bonus scheme for employees based on performance.
-- Write UpdateEmployeeBonus that updates salary for a department using a bonus percentage.

CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus(
    Dept IN VARCHAR2,
    Bonus IN NUMBER
)
IS
BEGIN
    FOR eb IN (SELECT * FROM Employee) LOOP
        IF eb.Department = Dept THEN
            UPDATE Employee
            SET Salary = Salary + (Salary * (Bonus / 100))
            WHERE EmployeeID = eb.EmployeeID;
        END IF;
    END LOOP;
END;
/

-- Scenario 3:
-- Transfer money from one account to another only when the source account has enough balance.

CREATE OR REPLACE PROCEDURE TransferFunds(
    FromAccount IN NUMBER,
    ToAccount IN NUMBER,
    Amount IN NUMBER
)
IS
    FromAcc_Bal NUMBER;
BEGIN
    SELECT Balance
    INTO FromAcc_Bal
    FROM Account
    WHERE AccountID = FromAccount;

    IF FromAcc_Bal >= Amount THEN
        UPDATE Account
        SET Balance = Balance - Amount
        WHERE AccountID = FromAccount;

        UPDATE Account
        SET Balance = Balance + Amount
        WHERE AccountID = ToAccount;

        DBMS_OUTPUT.PUT_LINE('Transfer is successful');
    ELSE
        DBMS_OUTPUT.PUT_LINE('Insufficient Balance');
    END IF;
END;
/
