package School.ManagementSystem.WhatsAppCRM.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SendMessageResponse {
    private String messaging_product;
    private List<MessageResponse> messages;
    private List<ContactResponse> contacts;
}