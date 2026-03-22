package School.ManagementSystem.WhatsAppCRM.service;



import School.ManagementSystem.WhatsAppCRM.config.WhatsAppConfig;
import School.ManagementSystem.WhatsAppCRM.dto.*;
import School.ManagementSystem.WhatsAppCRM.entiry.WhatsAppContact;
import School.ManagementSystem.WhatsAppCRM.entiry.WhatsAppMessage;
import School.ManagementSystem.WhatsAppCRM.repository.WhatsAppContactRepository;
import School.ManagementSystem.WhatsAppCRM.repository.WhatsAppMessageRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class WhatsAppService {

    private final WhatsAppConfig config;
    private final WhatsAppMessageRepository messageRepository;
    private final WhatsAppContactRepository contactRepository;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    /**
     * Send a text message to a WhatsApp number
     */
    public SendMessageResponse sendTextMessage(String to, String messageBody) {
        try {
            SendMessageRequest request = SendMessageRequest.builder()
                    .messaging_product("whatsapp")
                    .to(to)
                    .type("text")
                    .text(TextContent.builder()
                            .body(messageBody)
                            .preview_url("false")
                            .build())
                    .build();

            SendMessageResponse response = sendMessage(request);

            log.info("WhatsApp API URL: {}", config.getMessagesUrl());
            log.info("Request Body: {}", request);

            // Save to database
            if (response != null && response.getMessages() != null && !response.getMessages().isEmpty()) {
                saveOutboundMessage(to, messageBody, response.getMessages().get(0).getId());
            }

            return response;
        } catch (Exception e) {
            log.error("Error sending text message: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to send message", e);
        }
    }

    /**
     * Send a media message (image, video, document)
     */
    public SendMessageResponse sendMediaMessage(String to, String mediaId, String mediaType, String caption) {
        try {
            SendMessageRequest request = SendMessageRequest.builder()
                    .messaging_product("whatsapp")
                    .to(to)
                    .type(mediaType)
                    .build();

            MediaContent mediaContent = MediaContent.builder()
                    .id(mediaId != null && mediaId.startsWith("http") ? null : mediaId)
                    .link(mediaId != null && mediaId.startsWith("http") ? mediaId : null)
                    .caption(caption)
                    .build();

            switch (mediaType) {
                case "image" -> request.setImage(mediaContent);
                case "video" -> request.setVideo(mediaContent);
                case "document" -> request.setDocument(mediaContent);
            }

            SendMessageResponse response = sendMessage(request);

            // Save to database
            if (response != null && response.getMessages() != null && !response.getMessages().isEmpty()) {
                WhatsAppMessage message = WhatsAppMessage.builder()
                        .messageId(response.getMessages().get(0).getId())
                        .fromNumber(config.getPhoneNumberId())
                        .toNumber(to)
                        .messageType(mediaType)
                        .messageBody(caption)
                        .mediaId(mediaId)
                        .direction("OUTBOUND")
                        .status("sent")
                        .timestamp(System.currentTimeMillis())
                        .build();
                messageRepository.save(message);
            }

            return response;
        } catch (Exception e) {
            log.error("Error sending media message: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to send media message", e);
        }
    }

    /**
     * Send a static location message
     */
    public SendMessageResponse sendLocationMessage(String to, Double latitude, Double longitude, String name, String address) {
        try {
            SendMessageRequest request = SendMessageRequest.builder()
                    .messaging_product("whatsapp")
                    .to(to)
                    .type("location")
                    .location(LocationContent.builder()
                            .latitude(latitude)
                            .longitude(longitude)
                            .name(name)
                            .address(address)
                            .build())
                    .build();

            SendMessageResponse response = sendMessage(request);

            // Save to database
            if (response != null && response.getMessages() != null && !response.getMessages().isEmpty()) {
                saveOutboundLocationMessage(to, latitude, longitude, name, address, response.getMessages().get(0).getId());
            }

            return response;
        } catch (Exception e) {
            log.error("Error sending location message: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to send location message", e);
        }
    }

    /**
     * Send an interactive message to request user location
     */
    public SendMessageResponse sendInteractiveLocationRequestMessage(String to, String bodyText, String headerText) {
        try {
            InteractiveHeader header = null;
            if (headerText != null && !headerText.isEmpty()) {
                header = InteractiveHeader.builder()
                        .type("text")
                        .text(headerText)
                        .build();
            }

            SendMessageRequest request = SendMessageRequest.builder()
                    .messaging_product("whatsapp")
                    .to(to)
                    .type("interactive")
                    .interactive(InteractiveContent.builder()
                            .type("location_request_message")
                            .header(header)
                            .body(InteractiveBody.builder().text(bodyText).build())
                            .action(InteractiveAction.builder().name("send_location").build())
                            .build())
                    .build();

            SendMessageResponse response = sendMessage(request);

            // Optionally save the outbound interactive message to the database
            if (response != null && response.getMessages() != null && !response.getMessages().isEmpty()) {
                saveOutboundInteractiveMessage(to, bodyText, response.getMessages().get(0).getId(), "location_request");
            }

            return response;
        } catch (Exception e) {
            log.error("Error sending interactive location request message: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to send interactive location request message", e);
        }
    }

    /**
     * Send a template message
     */
    public SendMessageResponse sendTemplateMessage(
            String to,
            String templateName,
            String languageCode,
            List<String> parameters) {

        try {
            TemplateContent.TemplateContentBuilder templateBuilder = TemplateContent.builder()
                    .name(templateName)
                    .language(LanguageContent.builder()
                            .code(languageCode) // MUST be like en_US
                            .build());

            // ✅ Add components ONLY if parameters exist
            if (parameters != null && !parameters.isEmpty()) {

                List<ParameterContent> params = parameters.stream()
                        .map(param -> ParameterContent.builder()
                                .type("text")
                                .text(param)
                                .build())
                        .toList();

                ComponentContent component = ComponentContent.builder()
                        .type("body")
                        .parameters(params)
                        .build();

                templateBuilder.components(List.of(component));
            }

            SendMessageRequest request = SendMessageRequest.builder()
                    .messaging_product("whatsapp")
                    .to(to)
                    .type("template")
                    .template(templateBuilder.build())
                    .build();

            return sendMessage(request);

        } catch (Exception e) {
            log.error("Error sending template message: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to send template message", e);
        }
    }
    /**
     * Core method to send message to WhatsApp API
     */
    private SendMessageResponse sendMessage(SendMessageRequest request) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(config.getAccessToken());

            HttpEntity<SendMessageRequest> entity = new HttpEntity<>(request, headers);

            log.info("Sending message to WhatsApp API: {}", config.getMessagesUrl());
            log.debug("Request payload: {}", objectMapper.writeValueAsString(request));

            ResponseEntity<SendMessageResponse> response = restTemplate.exchange(
                    config.getMessagesUrl(),
                    HttpMethod.POST,
                    entity,
                    SendMessageResponse.class
            );

            log.info("Message sent successfully. Response: {}", response.getBody());
            return response.getBody();
        } catch (Exception e) {
            log.error("Error in sendMessage: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to send message to WhatsApp API", e);
        }
    }

    /**
     * Process incoming webhook message
     */
    public void processIncomingMessage(WebhookPayload payload) {
        try {
            if (payload.getEntry() == null || payload.getEntry().isEmpty()) {
                return;
            }

            for (Entry entry : payload.getEntry()) {
                if (entry.getChanges() == null) continue;

                for (Change change : entry.getChanges()) {
                    if (change.getValue() == null) continue;

                    Value value = change.getValue();

                    // Process messages
                    if (value.getMessages() != null) {
                        for (Message message : value.getMessages()) {
                            processMessage(message, value.getContacts());
                        }
                    }

                    // Process status updates
                    if (value.getStatuses() != null) {
                        for (Status status : value.getStatuses()) {
                            updateMessageStatus(status);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("Error processing incoming message: {}", e.getMessage(), e);
        }
    }

    /**
     * Process individual message
     */
    private void processMessage(Message message, List<Contact> contacts) {
        try {
            String contactName = null;
            if (contacts != null && !contacts.isEmpty()) {
                contactName = contacts.get(0).getProfile().getNamee();
            }

            WhatsAppMessage whatsAppMessage = WhatsAppMessage.builder()
                    .messageId(message.getId())
                    .fromNumber(message.getFrom())
                    .messageType(message.getType())
                    .timestamp(Long.parseLong(message.getTimestamp()) * 1000L) // Convert to milliseconds
                    .direction("INBOUND")
                    .status("received")
                    .contactName(contactName)
                    .build();

            // Extract message content based on type
            switch (message.getType()) {
                case "text" -> whatsAppMessage.setMessageBody(message.getText().getBody());
                case "image" -> {
                    whatsAppMessage.setMediaId(message.getImage().getId());
                    whatsAppMessage.setMessageBody(message.getImage().getCaption());
                }
                case "video" -> {
                    whatsAppMessage.setMediaId(message.getVideo().getId());
                    whatsAppMessage.setMessageBody(message.getVideo().getCaption());
                }
                case "document" -> whatsAppMessage.setMediaId(message.getDocument().getId());
                case "audio" -> whatsAppMessage.setMediaId(message.getAudio().getId());
                case "location" -> {
                    whatsAppMessage.setLatitude(message.getLocation().getLatitude());
                    whatsAppMessage.setLongitude(message.getLocation().getLongitude());
                    whatsAppMessage.setMessageBody(message.getLocation().getName()); // Store name in message body
                }
            }

            // Save message
            messageRepository.save(whatsAppMessage);
            log.info("Saved incoming message from {}: {}", message.getFrom(), message.getType());

            // Update or create contact
            updateContact(message.getFrom(), contactName);

            // Process business logic (auto-reply, notifications, etc.)
            handleBusinessLogic(whatsAppMessage);

        } catch (Exception e) {
            log.error("Error processing message: {}", e.getMessage(), e);
        }
    }

    /**
     * Update message status (delivered, read, etc.)
     */
    private void updateMessageStatus(Status status) {
        try {
            messageRepository.findByMessageId(status.getId()).ifPresent(message -> {
                message.setStatus(status.getStatus());
                messageRepository.save(message);
                log.info("Updated message {} status to {}", status.getId(), status.getStatus());
            });
        } catch (Exception e) {
            log.error("Error updating message status: {}", e.getMessage(), e);
        }
    }

    /**
     * Update or create contact
     */
    private void updateContact(String phoneNumber, String profileName) {
        try {
            WhatsAppContact contact = contactRepository.findByPhoneNumber(phoneNumber)
                    .orElse(WhatsAppContact.builder()
                            .phoneNumber(phoneNumber)
                            .messageCount(0)
                            .isActive(true)
                            .build());

            contact.setProfileName(profileName);
            contact.setLastMessageAt(LocalDateTime.now());
            contact.setMessageCount(contact.getMessageCount() + 1);

            contactRepository.save(contact);
            log.info("Updated contact: {}", phoneNumber);
        } catch (Exception e) {
            log.error("Error updating contact: {}", e.getMessage(), e);
        }
    }

    /**
     * Handle business logic for incoming messages
     */
    private void handleBusinessLogic(WhatsAppMessage message) {
        // Implement your CRM business logic here
        // Examples:
        // - Auto-reply based on keywords
        // - Create tickets
        // - Send notifications
        // - Update CRM records

        log.info("Processing business logic for message: {}", message.getMessageId());

        // Example: Simple auto-reply for specific keywords
        if (message.getMessageType().equals("text") && message.getMessageBody() != null) {
            String body = message.getMessageBody().toLowerCase();

            if (body.contains("help") || body.contains("support")) {
                sendTextMessage(message.getFromNumber(),
                        "Thank you for contacting us! Our support team will get back to you shortly.");
            }
        }
    }

    /**
     * Get a temporary URL for media (image, video, document)
     */
    public MediaUrlResponse getMediaUrl(String mediaId) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(config.getAccessToken());

            HttpEntity<String> entity = new HttpEntity<>(headers);

            String mediaUrl = String.format("%s/%s", config.getApiUrl(), mediaId);
            log.info("Fetching media URL from WhatsApp API: {}", mediaUrl);

            ResponseEntity<MediaUrlResponse> response = restTemplate.exchange(
                    mediaUrl,
                    HttpMethod.GET,
                    entity,
                    MediaUrlResponse.class
            );

            log.info("Media URL fetched successfully. Response: {}", response.getBody());
            return response.getBody();
        } catch (Exception e) {
            log.error("Error fetching media URL for {}: {}", mediaId, e.getMessage(), e);
            throw new RuntimeException("Failed to fetch media URL", e);
        }
    }

    /**
     * Save outbound message to database
     */
    private void saveOutboundMessage(String to, String messageBody, String messageId) {
        try {
            WhatsAppMessage message = WhatsAppMessage.builder()
                    .messageId(messageId)
                    .fromNumber(config.getPhoneNumberId())
                    .toNumber(to)
                    .messageType("text")
                    .messageBody(messageBody)
                    .direction("OUTBOUND")
                    .status("sent")
                    .timestamp(System.currentTimeMillis())
                    .build();

            messageRepository.save(message);
            log.info("Saved outbound message to {}", to);
        } catch (Exception e) {
            log.error("Error saving outbound message: {}", e.getMessage(), e);
        }
    }

    /**
     * Save outbound location message to database
     */
    private void saveOutboundLocationMessage(String to, Double latitude, Double longitude, String name, String address, String messageId) {
        try {
            WhatsAppMessage message = WhatsAppMessage.builder()
                    .messageId(messageId)
                    .fromNumber(config.getPhoneNumberId())
                    .toNumber(to)
                    .messageType("location")
                    .latitude(latitude)
                    .longitude(longitude)
                    .messageBody(name != null ? name + (address != null ? " (" + address + ")" : "") : address)
                    .direction("OUTBOUND")
                    .status("sent")
                    .timestamp(System.currentTimeMillis())
                    .build();

            messageRepository.save(message);
            log.info("Saved outbound location message to {}", to);
        } catch (Exception e) {
            log.error("Error saving outbound location message: {}", e.getMessage(), e);
        }
    }

    /**
     * Save outbound interactive message to database
     */
    private void saveOutboundInteractiveMessage(String to, String body, String messageId, String interactiveType) {
        try {
            WhatsAppMessage message = WhatsAppMessage.builder()
                    .messageId(messageId)
                    .fromNumber(config.getPhoneNumberId())
                    .toNumber(to)
                    .messageType("interactive")
                    .messageBody(body)
                    .direction("OUTBOUND")
                    .status("sent")
                    .build();

            // You might want to store interactiveType as well, or parse it from messageBody

            messageRepository.save(message);
            log.info("Saved outbound interactive message to {}", to);
        } catch (Exception e) {
            log.error("Error saving outbound interactive message: {}", e.getMessage(), e);
        }
    }

    /**
     * Get conversation history for a contact
     */
    public List<WhatsAppMessage> getConversationHistory(String phoneNumber) {
        List<WhatsAppMessage> messages = messageRepository.findByFromNumberOrderByCreatedAtDesc(phoneNumber);
        messages.forEach(message -> {
            if ("location".equals(message.getMessageType()) && message.getLatitude() != null && message.getLongitude() != null) {
                // Generate Google Maps URL
                String mapUrl = String.format("https://www.google.com/maps/search/?api=1&query=%s,%s",
                        message.getLatitude(), message.getLongitude());
                message.setMapUrl(mapUrl);
            }
        });
        return messages;
    }

    /**
     * Get all contacts
     */
    public List<WhatsAppContact> getAllContacts() {
        return contactRepository.findByIsActiveTrueOrderByLastMessageAtDesc();
    }

    /**
     * Get recent messages
     */
    public List<WhatsAppMessage> getRecentMessages() {
        return messageRepository.findTop50ByOrderByCreatedAtDesc();
    }
}
