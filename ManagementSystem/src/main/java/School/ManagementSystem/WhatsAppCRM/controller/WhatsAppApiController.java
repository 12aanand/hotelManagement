package School.ManagementSystem.WhatsAppCRM.controller;


import School.ManagementSystem.WhatsAppCRM.dto.MediaUrlResponse;
import School.ManagementSystem.WhatsAppCRM.dto.SendMessageRequest;
import School.ManagementSystem.WhatsAppCRM.dto.SendMessageResponse;
import School.ManagementSystem.WhatsAppCRM.entiry.WhatsAppContact;
import School.ManagementSystem.WhatsAppCRM.entiry.WhatsAppMessage;
import School.ManagementSystem.WhatsAppCRM.service.WhatsAppService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;
import School.ManagementSystem.WhatsAppCRM.dto.LocationContent;

@RestController
@RequestMapping("/api/whatsapp")
@RequiredArgsConstructor
@Slf4j
public class WhatsAppApiController {

    private final WhatsAppService whatsAppService;

    /**
     * Send a text message
     * POST /api/whatsapp/send/text
     * Body: { "to": "919876543210", "type": "text", "text": { "body": "Hello from CRM!" } }
     */
    @PostMapping("/send/text")
    public ResponseEntity<SendMessageResponse> sendTextMessage(
            @RequestBody SendMessageRequest request) {
        try {
            if (request.getTo() == null || request.getText() == null || request.getText().getBody() == null) {
                return ResponseEntity.badRequest().build();
            }

            SendMessageResponse response = whatsAppService.sendTextMessage(request.getTo(), request.getText().getBody());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error sending text message: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Send a media message (image, video, document)
     * POST /api/whatsapp/send/media
     * Body: { "to": "919876543210", "mediaId": "123456", "mediaType": "image", "caption": "Check this out" }
     */
    @PostMapping("/send/media")
    public ResponseEntity<SendMessageResponse> sendMediaMessage(
            @RequestBody SendMessageRequest request) {
        try {
            String to = request.getTo();
            String mediaId = null;
            String mediaType = request.getType();
            String caption = null;

            if (request.getImage() != null) {
                mediaId = request.getImage().getId() != null ? request.getImage().getId() : request.getImage().getLink();
                caption = request.getImage().getCaption();
            } else if (request.getVideo() != null) {
                mediaId = request.getVideo().getId() != null ? request.getVideo().getId() : request.getVideo().getLink();
                caption = request.getVideo().getCaption();
            } else if (request.getDocument() != null) {
                mediaId = request.getDocument().getId() != null ? request.getDocument().getId() : request.getDocument().getLink();
                caption = request.getDocument().getCaption();
            }

            if (to == null || mediaId == null || mediaType == null) {
                return ResponseEntity.badRequest().build();
            }

            SendMessageResponse response = whatsAppService.sendMediaMessage(to, mediaId, mediaType, caption);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error sending media message: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Send a template message
     * POST /api/whatsapp/send/template
     * Body: { "to": "919876543210", "templateName": "hello_world", "languageCode": "en", "parameters": ["John"] }
     */
    @PostMapping("/send/template")
    public ResponseEntity<SendMessageResponse> sendTemplateMessage(
            @RequestBody Map<String, Object> request) {
        try {
            String to = (String) request.get("to");
            String templateName = (String) request.get("templateName");
            String languageCode = (String) request.get("languageCode");
            @SuppressWarnings("unchecked")
            List<String> parameters = (List<String>) request.get("parameters");

            if (to == null || templateName == null || languageCode == null) {
                return ResponseEntity.badRequest().build();
            }

            SendMessageResponse response = whatsAppService.sendTemplateMessage(
                    to, templateName, languageCode, parameters != null ? parameters : List.of());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error sending template message: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Send a static location message
     * POST /api/whatsapp/send/location
     * Body: { "to": "919876543210", "latitude": 37.758056, "longitude": -122.425332, "name": "Meta HQ", "address": "1 Hacker Way, Menlo Park, CA 94025" }
     */
    @PostMapping("/send/location")
    public ResponseEntity<SendMessageResponse> sendLocationMessage(
            @RequestBody SendMessageRequest request) {
        try {
            String to = request.getTo();
            LocationContent location = request.getLocation();

            if (to == null || location == null || location.getLatitude() == null || location.getLongitude() == null) {
                return ResponseEntity.badRequest().body(null);
            }

            SendMessageResponse response = whatsAppService.sendLocationMessage(
                    to, location.getLatitude(), location.getLongitude(), location.getName(), location.getAddress());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error sending location message: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Send an interactive message to request user location
     * POST /api/whatsapp/request/location
     * Body: { "to": "919876543210", "bodyText": "Please share your current location with us.", "headerText": "Location Request" }
     */
    @PostMapping("/request/location")
    public ResponseEntity<SendMessageResponse> requestLocationMessage(
            @RequestBody SendMessageRequest request) {
        try {
            String to = request.getTo();
            String bodyText = request.getInteractive() != null && request.getInteractive().getBody() != null ?
                    request.getInteractive().getBody().getText() : null;
            String headerText = request.getInteractive() != null && request.getInteractive().getHeader() != null ?
                    request.getInteractive().getHeader().getText() : null;

            if (to == null || bodyText == null) {
                return ResponseEntity.badRequest().body(null);
            }

            SendMessageResponse response = whatsAppService.sendInteractiveLocationRequestMessage(to, bodyText, headerText);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error requesting location message: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Get conversation history for a contact
     * GET /api/whatsapp/conversation/{phoneNumber}
     */
    @GetMapping("/conversation/{phoneNumber}")
    public ResponseEntity<List<WhatsAppMessage>> getConversation(
            @PathVariable String phoneNumber) {
        try {
            List<WhatsAppMessage> messages = whatsAppService.getConversationHistory(phoneNumber);
            return ResponseEntity.ok(messages);
        } catch (Exception e) {
            log.error("Error fetching conversation: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Get all contacts
     * GET /api/whatsapp/contacts
     */
    @GetMapping("/contacts")
    public ResponseEntity<List<WhatsAppContact>> getAllContacts() {
        try {
            List<WhatsAppContact> contacts = whatsAppService.getAllContacts();
            return ResponseEntity.ok(contacts);
        } catch (Exception e) {
            log.error("Error fetching contacts: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Get recent messages
     * GET /api/whatsapp/messages/recent
     */
    @GetMapping("/messages/recent")
    public ResponseEntity<List<WhatsAppMessage>> getRecentMessages() {
        try {
            List<WhatsAppMessage> messages = whatsAppService.getRecentMessages();
            return ResponseEntity.ok(messages);
        } catch (Exception e) {
            log.error("Error fetching recent messages: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Get media URL by ID
     * GET /api/whatsapp/media/{mediaId}
     */
    @GetMapping("/media/{mediaId}")
    public ResponseEntity<MediaUrlResponse> getMediaUrl(@PathVariable String mediaId) {
        try {
            MediaUrlResponse response = whatsAppService.getMediaUrl(mediaId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error getting media URL for {}: {}", mediaId, e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/messages")
    public ResponseEntity<List<WhatsAppMessage>> getMessages() {
        return ResponseEntity.ok(whatsAppService.getRecentMessages());
    }

    /**
     * Health check
     * GET /api/whatsapp/health
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "WhatsApp CRM Integration",
                "timestamp", String.valueOf(System.currentTimeMillis())
        ));
    }
}
