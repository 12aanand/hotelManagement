package School.ManagementSystem.WhatsAppCRM.controller;

import School.ManagementSystem.WhatsAppCRM.config.WhatsAppConfig;
import School.ManagementSystem.WhatsAppCRM.dto.WebhookPayload;
import School.ManagementSystem.WhatsAppCRM.service.WhatsAppService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.io.BufferedReader;
import java.io.IOException;

@RestController
@RequestMapping("/api/whatsapp/webhook")
@RequiredArgsConstructor
@Slf4j
public class WhatsAppWebhookController {

    private final WhatsAppConfig config;
    private final WhatsAppService whatsAppService;

    /**
     * Webhook verification endpoint (GET)
     * This is called by Meta when you configure the webhook
     */
    @GetMapping
    public ResponseEntity<String> verifyWebhook(
            @RequestParam(name = "hub.mode", required = false) String mode,
            @RequestParam(name = "hub.verify_token", required = false) String token,
            @RequestParam(name = "hub.challenge", required = false) String challenge) {

        log.info("Webhook verification request received");
        log.debug("Mode: {}, Token: {}, Challenge: {}", mode, token, challenge);

        if ("subscribe".equals(mode) && token != null && token.equals(config.getVerifyToken())) {
            log.info("Webhook verified successfully");
            // Return challenge as plain text (HTTP 200)
            return ResponseEntity.ok(challenge);
        } else {
            log.warn("Webhook verification failed - token mismatch or missing params");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Verification failed");
        }
    }

    /**
     * Webhook endpoint to receive messages (POST)
     * This is called by Meta when messages are sent/received
     */
    @PostMapping(consumes = {"application/json", "application/*+json"})
    public ResponseEntity<String> receiveWebhook(
            @RequestBody(required = false) WebhookPayload payload,
            HttpServletRequest request) {

        try {
            log.info("Webhook POST received");

            if (payload == null) {
                // Try to capture raw body for debugging (in case mapping failed)
                String rawBody = readRawBody(request);
                log.warn("RequestBody was null. Raw body: {}", rawBody);
            } else {
                log.debug("Mapped payload: {}", payload);
                // Process asynchronously (your service)
                whatsAppService.processIncomingMessage(payload);
            }

            // Always return 200 OK immediately to acknowledge receipt
            return ResponseEntity.ok("EVENT_RECEIVED");
        } catch (Exception e) {
            log.error("Error processing webhook: {}", e.getMessage(), e);
            // Return 200 to prevent Meta from retrying aggressively
            return ResponseEntity.ok("EVENT_RECEIVED");
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Webhook is running");
    }

    // Helper to read raw request body for debugging
    private String readRawBody(HttpServletRequest request) {
        StringBuilder raw = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                raw.append(line);
            }
        } catch (IOException e) {
            log.error("Failed to read raw request body: {}", e.getMessage(), e);
        }
        return raw.toString();
    }
}