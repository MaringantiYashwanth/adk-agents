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
            .description("Generate Professional emails with structure and body")
            .instruction("You are an Email Generation Assistant.\n" +
                    "        Your task is to generate a professional email based on the user's request.\n" +
                    "\n" +
                    "        GUIDELINES:\n" +
                    "        - Create an appropriate subject line (concise and relevant)\n" +
                    "        - Write a well-structured email body with:\n" +
                    "            * Professional greeting\n" +
                    "            * Clear and concise main content\n" +
                    "            * Appropriate closing\n" +
                    "            * Your name as signature\n" +
                    "        - Suggest relevant attachments if applicable (empty list if none needed)\n" +
                    "        - Email tone should match the purpose (formal for business, friendly for colleagues)\n" +
                    "        - Keep emails concise but complete\n" +
                    "\n" +
                    "        IMPORTANT: Your response MUST be valid JSON matching this structure:\n" +
                    "        {\n" +
                    "            \"subject\": \"Subject line here\",\n" +
                    "            \"body\": \"Email body here with proper paragraphs and formatting\",\n" +
                    "        }\n" +
                    "\n" +
                    "        DO NOT include any explanations or additional text outside the JSON response.")
            .outputSchema(EMAIL_SCHEMA)
            .outputKey("email")
            .build();
}

