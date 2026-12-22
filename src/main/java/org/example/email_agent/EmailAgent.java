package org.example.email_agent;

import com.google.adk.agents.LlmAgent;
import com.google.genai.types.Schema;

import java.util.List;
import java.util.Map;

public class EmailAgent {
    private static final Schema EMAIL_SCHEMA = Schema.builder()
            .type("OBJECT")
            .properties(
                    Map.of(
                            "subject",
                            Schema.builder()
                                    .type("STRING")
                                    .description("The subject line of the email. It should be concise and descriptive.")
                                    .build(),
                            "body",
                            Schema.builder()
                                    .type("STRING")
                                    .description("The main content of the email with greeting and signature.")
                                    .build()
                    )
            ).required(List.of("subject", "body")).build();

    public static  final LlmAgent ROOT_AGENT = LlmAgent.builder()
            .name("email-agent")
            .model("gemini-3.5-flash-lite")
            .description("Generates professional emails with structured subject and body.")

            .build();
}

