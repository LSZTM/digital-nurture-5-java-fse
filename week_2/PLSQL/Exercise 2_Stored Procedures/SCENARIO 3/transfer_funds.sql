-- Scenario 3: Transfer funds only if source account has sufficient balance.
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
