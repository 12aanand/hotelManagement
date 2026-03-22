package School.ManagementSystem.WhatsAppCRM.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MediaContent {
    private String id;
    private String link;
    private String caption;
}