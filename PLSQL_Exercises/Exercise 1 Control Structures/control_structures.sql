-- Scenario 1: apply 1% discount for customers older than 60
BEGIN
    FOR c IN (SELECT customer_id, age, interest_rate FROM customers) LOOP
        IF c.age > 60 THEN
            UPDATE loans
            SET interest_rate = interest_rate - 1
            WHERE customer_id = c.customer_id;
        END IF;
    END LOOP;
    COMMIT;
END;
/

-- Scenario 2: mark customers as VIP when balance is above 10000
BEGIN
    FOR c IN (SELECT customer_id, balance FROM customers) LOOP
        IF c.balance > 10000 THEN
            UPDATE customers
            SET is_vip = 'TRUE'
            WHERE customer_id = c.customer_id;
        END IF;
    END LOOP;
    COMMIT;
END;
/

-- Scenario 3: print loan reminders for loans due in next 30 days
BEGIN
    FOR l IN (
        SELECT c.name, l.loan_id, l.due_date
        FROM customers c JOIN loans l ON c.customer_id = l.customer_id
        WHERE l.due_date BETWEEN SYSDATE AND SYSDATE + 30
    ) LOOP
        DBMS_OUTPUT.PUT_LINE('Reminder: Loan ' || l.loan_id || ' for ' || l.name || ' is due on ' || l.due_date);
    END LOOP;
END;
/
