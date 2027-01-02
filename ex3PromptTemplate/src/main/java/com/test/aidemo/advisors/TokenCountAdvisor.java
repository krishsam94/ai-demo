package com.test.aidemo.advisors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;

public class TokenCountAdvisor implements CallAdvisor {
    private static final Logger logger = LoggerFactory.getLogger(TokenCountAdvisor.class);

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        ChatClientResponse response = callAdvisorChain.nextCall(chatClientRequest);
        ChatResponse chatResponse = response.chatResponse();

        if(chatResponse != null) {
            Usage usage = chatResponse.getMetadata().getUsage();

            logger.info("Token usage details : {}", usage.toString());
        }
        return response;
    }

    @Override
    public String getName() {
        return "TokenCountAdvisor";
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
