package School.ManagementSystem.WhatsAppCRM.config;

import lombok.Getter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class WhatsAppConfig {

    @Value("${whatsapp.api.url}")
    private String apiUrl;

    @Value("${whatsapp.phone.number.id}")
    private String phoneNumberId;

    @Value("${whatsapp.business.account.id}")
    private String businessAccountId;

    @Value("${whatsapp.access.token}")
    private String accessToken;

    @Value("${whatsapp.webhook.verify.token}")
    private String verifyToken;

    @Value("${whatsapp.app.secret}")
    private String appSecret;

    public String getMessagesUrl() {
        return apiUrl + "/" + phoneNumberId + "/messages";
    }

    public String getMediaUrl(String mediaId) {
        return apiUrl + "/" + mediaId;
    }
}
