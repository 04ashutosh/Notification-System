package  io.signalstream.notify.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig  implements WebSocketMessageBrokerConfigurer {
    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // "/topic" is where the server broadcasts messages
        config.enableSimpleBroker("/topic");

        //"/app" is for messages sent to the server
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        //Client connects to "ws://localhost:8080/ws"
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*") //Allow frontend to connect
                .withSockJS(); //Enable fallback for browsers that don't supports WebSockets
    }
}