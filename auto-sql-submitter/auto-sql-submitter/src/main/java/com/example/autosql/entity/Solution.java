package com.example.autosql.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "solutions")
public class Solution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String regNo;

    @Lob
    @Column(nullable = false)
    private String finalQuery;

    @Column(nullable = false)
    private OffsetDateTime createdAt;

    public Solution() {}

    public Long getId() { return id; }
    public String getRegNo() { return regNo; }
    public String getFinalQuery() { return finalQuery; }
    public OffsetDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
