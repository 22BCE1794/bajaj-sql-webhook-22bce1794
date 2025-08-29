package com.example.autosql.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@Service
public class SqlService {

    @Value("${solution.q1.path}")
    private Resource q1;

    @Value("${solution.q2.path}")
    private Resource q2;

    public String selectForRegNo(String regNo) {
        int lastTwo = extractLastTwoDigits(regNo);
        boolean odd = (lastTwo % 2) == 1;
        String sql = readSql(odd ? q1 : q2);
        sql = sql.replaceAll("--.*", " ").replaceAll("\\n", " ").replaceAll("\\s+", " ").trim();
        return sql;
    }

    private static int extractLastTwoDigits(String regNo) {
        String digits = regNo.replaceAll("\\D", "");
        if (digits.length() == 0) return 0;
        if (digits.length() == 1) return Integer.parseInt(digits);
        return Integer.parseInt(digits.substring(digits.length() - 2));
    }

    private String readSql(Resource r) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(r.getInputStream(), StandardCharsets.UTF_8))) {
            return br.lines().collect(Collectors.joining("\n"));
        } catch (Exception e) {
            throw new RuntimeException("Failed to read SQL from " + r, e);
        }
    }
}
