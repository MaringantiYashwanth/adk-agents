package org.example.sessions_and_state;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

public class QuestionAnsweringAgent {
    public static final BaseAgent ROOT_AGENT = initAgent();

    private static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("question_answering_agent")
                .description("Question answering agent")
                .model("gemini-3.5-flash-lite")
                .instruction("""
                        You are a helpful assistant that answers questions about the user's preferences." +
                        "Here is some information about the user:" +
                        "Name: {user_name}" +
                        "Preferences: {user_preferences}
                        """)
                .build();
    }
}
