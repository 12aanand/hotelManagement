package School.ManagementSystem.WhatsAppCRM.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InteractiveContent {
    private String type;
    private InteractiveBody body;
    private InteractiveAction action;

    @JsonProperty("header")
    private InteractiveHeader header;
}
