package School.ManagementSystem.WhatsAppCRM.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TextContent {
    private String preview_url = "false";
    private String body;
}