SELECT e.employee_id,
	e.department_id
FROM Employee e
	LEFT OUTER JOIN (
		SELECT employee_id
		FROM Employee
		GROUP BY employee_id
		HAVING COUNT(*) = 1
	) single_department ON e.employee_id = single_department.employee_id
WHERE e.primary_flag = 'Y'
	OR single_department.employee_id IS NOT NULL;