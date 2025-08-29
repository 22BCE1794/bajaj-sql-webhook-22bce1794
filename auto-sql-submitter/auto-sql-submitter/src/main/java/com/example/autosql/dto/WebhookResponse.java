package com.example.autosql.dto;

// adjust field names if API returns different keys
public record WebhookResponse(String webhook, String accessToken) {}
