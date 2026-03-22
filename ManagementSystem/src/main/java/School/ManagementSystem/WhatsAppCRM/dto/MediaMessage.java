package School.ManagementSystem.WhatsAppCRM.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MediaMessage {
    private String id;
    private String mime_type;
    private String sha256;
    private String caption;
}