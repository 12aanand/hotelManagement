package School.ManagementSystem.WhatsAppCRM.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MediaUrlResponse {
    private String url;
    private String mime_type;
    private String sha256;
    private Long file_size;
    private String id;
}

