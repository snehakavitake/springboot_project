package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class WebhookService {

    // Final SQL Query for Even roll number
    public String getEvenQuery() {
        return """
            SELECT e.EMP_ID,
                   e.FIRST_NAME,
                   e.LAST_NAME,
                   d.DEPARTMENT_NAME,
                   COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT
            FROM EMPLOYEE e
            JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
            LEFT JOIN EMPLOYEE e2 
                   ON e.DEPARTMENT = e2.DEPARTMENT 
                  AND e2.DOB > e.DOB
            GROUP BY e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, d.DEPARTMENT_NAME
            ORDER BY e.EMP_ID DESC;
        """;
    }

    // Final SQL Query for Odd roll number
    public String getOddQuery() {
        return """
            SELECT p.AMOUNT AS SALARY,
                   CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,
                   TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,
                   d.DEPARTMENT_NAME
            FROM PAYMENTS p
            JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID
            JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
            WHERE DAY(p.PAYMENT_TIME) <> 1
            ORDER BY p.AMOUNT DESC
            LIMIT 1;
        """;
    }
}
