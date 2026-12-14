package co.appointment.config;

import co.appointment.shared.dto.ResourceServerProperties;
import co.appointment.shared.model.CacheSettings;
import co.appointment.shared.model.OpenApiSettings;
import java.util.List;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app")
public class AppConfigProperties {
    private OpenApiSettings openApi = new OpenApiSettings();
    private String[] whiteList;
    private String[] adminRoutes = {};
    private ResourceServerProperties resourceServer;
    private List<CacheSettings> caches;
}
