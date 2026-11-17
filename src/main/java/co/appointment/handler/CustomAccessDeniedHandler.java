package co.appointment.handler;

import co.appointment.shared.handler.AbstractAccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Component
public class CustomAccessDeniedHandler extends AbstractAccessDeniedHandler {

    public CustomAccessDeniedHandler(final JsonMapper jsonMapper) {
        super(jsonMapper);
    }
}
