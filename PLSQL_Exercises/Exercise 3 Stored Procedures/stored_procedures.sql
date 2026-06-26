-- Process monthly interest for all savings accounts
CREATE OR REPLACE PROCEDURE ProcessMonthlyInterest IS
BEGIN
    UPDATE accounts
    SET balance = balance + (balance * 0.01)
    WHERE account_type = 'Savings';
    COMMIT;
END;
/

-- Update employee bonus based on department and bonus percentage
CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus(
    p_department IN employees.department%TYPE,
    p_bonus_percentage IN NUMBER
) IS
BEGIN
    UPDATE employees
    SET salary = salary + (salary * p_bonus_percentage / 100)
    WHERE department = p_department;
    COMMIT;
END;
/

-- Transfer funds between accounts with balance validation
CREATE OR REPLACE PROCEDURE TransferFunds(
    p_from_account IN accounts.account_id%TYPE,
    p_to_account IN accounts.account_id%TYPE,
    p_amount IN NUMBER
) IS
    v_balance accounts.balance%TYPE;
BEGIN
    SELECT balance INTO v_balance FROM accounts WHERE account_id = p_from_account FOR UPDATE;

    IF v_balance < p_amount THEN
        RAISE_APPLICATION_ERROR(-20001, 'Insufficient balance');
    END IF;

    UPDATE accounts SET balance = balance - p_amount WHERE account_id = p_from_account;
    UPDATE accounts SET balance = balance + p_amount WHERE account_id = p_to_account;
    COMMIT;
END;
/
