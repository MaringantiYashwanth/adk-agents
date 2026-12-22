package org.example.greetingagent;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

public class GreetingAgent {
    public static BaseAgent ROOT_AGENT = initAgent();

    private static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("greeting-agent")
                .description("Greeting Agent that greets the user")
                .model("gemini-3.5-flash-lite")
                .instruction("You are a helpful assistant that greets the user.\"" +
                        "Ask for the user's name and greet them by name.")
                .build();
    }
}
