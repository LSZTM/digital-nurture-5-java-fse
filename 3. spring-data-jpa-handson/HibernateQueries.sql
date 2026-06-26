-- HQL query examples
SELECT c FROM Country c WHERE c.name LIKE :name;
SELECT e FROM Employee e WHERE e.department = :department;

-- Native query examples
SELECT * FROM country WHERE code = ?;
SELECT * FROM employee WHERE department = ?;
