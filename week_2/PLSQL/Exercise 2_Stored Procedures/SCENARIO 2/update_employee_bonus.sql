-- Scenario 2: Update salary by bonus percentage for a given department.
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
-- Example call: EXEC UpdateEmployeeBonus('IT', 30);
