package com.example.autosql.runner;

import com.example.autosql.client.WebhookClient;
import com.example.autosql.dto.SubmitRequest;
import com.example.autosql.dto.WebhookRequest;
import com.example.autosql.dto.WebhookResponse;
import com.example.autosql.service.SqlService;
import com.example.autosql.entity.Solution;
import com.example.autosql.repo.SolutionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class AppRunner implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(AppRunner.class);

    private final WebhookClient client;
    private final SqlService sqlService;
    private final SolutionRepository repo;
    private final Environment env;

    public AppRunner(WebhookClient client, SqlService sqlService, SolutionRepository repo, Environment env) {
        this.client = client;
        this.sqlService = sqlService;
        this.repo = repo;
        this.env = env;
    }

    @Override
    public void run(String... args) {
        String name = env.getProperty("candidate.name");
        String regNo = env.getProperty("candidate.regNo");
        String email = env.getProperty("candidate.email");

        log.info("Starting flow for {} ({})", name, regNo);

        // 1) Generate webhook
        WebhookRequest req = new WebhookRequest(name, regNo, email);
        WebhookResponse resp = client.generateWebhook(req);
        log.info("Received webhook url={}", resp.webhook());

        // 2) Select SQL based on regNo, store it
        String finalSql = sqlService.selectForRegNo(regNo);
        Solution s = new Solution();
        s.setRegNo(regNo);
        s.setFinalQuery(finalSql);
        s.setCreatedAt(OffsetDateTime.now());
        repo.save(s);
        log.info("Saved solution id={}", s.getId());

        // 3) Submit final query to webhook with token in Authorization header (token as-is)
        SubmitRequest submit = new SubmitRequest(finalSql);
        client.submitFinalQuery(resp.webhook(), resp.accessToken(), submit);

        log.info("Done."); 
    }
}
