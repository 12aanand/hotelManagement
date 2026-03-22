package School.ManagementSystem.WhatsAppCRM.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Message {
    private String from;
    private String id;
    private String timestamp;
    private String type;
    private TextMessage text;
    private MediaMessage image;
    private MediaMessage video;
    private MediaMessage document;
    private MediaMessage audio;
    private LocationMessage location;
}
