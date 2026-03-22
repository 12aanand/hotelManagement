package School.ManagementSystem.WhatsAppCRM.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendMessageRequest {
    @Builder.Default
    private String messaging_product = "whatsapp";
    @Builder.Default
    private String recipient_type = "individual";
    private String to;
    private String type;
    private TextContent text;
    private MediaContent image;
    private MediaContent video;
    private MediaContent document;
    private LocationContent location;
    private TemplateContent template;
    private InteractiveContent interactive;
}