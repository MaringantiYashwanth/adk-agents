package org.example.sessions_and_state;

import com.google.adk.runner.Runner;
import com.google.adk.sessions.InMemorySessionService;
import com.google.adk.sessions.Session;
import com.google.genai.types.Content;
import com.google.genai.types.Part;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class BasicStatefulSession {
    public static void main(String[] args) {
        // Step1 : create the session service
        InMemorySessionService sessionService = new InMemorySessionService();
        // Step 2: Define the initial state
        Map<String, Object> initialState = Map.of(
                "user_name", "Yashwanth Maringanti",
                "user_preferences", """
                        like to play pickleball, disc, golf and tennis.
                        My favorite food is Mexican. My favorite TV show is Game of Thrones.
                        Loves it when the people like and subscribe to his Youtube channel.
                        """
        );
        // Step 3: Define identifiers
        String appName = "Yash bot";
        String userId = "Yashwanth_Maringanti";
        String sessionId = UUID.randomUUID().toString();

        // Step 4: Create session
        Session session = sessionService.createSession(appName, userId, initialState, sessionId)
                .blockingGet();
        System.out.println("CREATED NEW SESSION");
        System.out.println("Session ID: " + session.id());

        // Step 5: Create a runner
        Runner runner = Runner.builder()
                .agent(QuestionAnsweringAgent.ROOT_AGENT)
                .appName(appName)
                .sessionService(sessionService)
                .build();
        // Step 6: Create a user message
        Content message = Content.fromParts(Part.fromText("What is Yashwanth's favorite TV show?"));

        // Step 7 : Execute the agent
        runner.runAsync(userId, sessionId, message).blockingForEach(event -> {
            if (event.finalResponse()) {
                System.out.println("Final Response" + event.stringifyContent());
            }
        });

        // Step 8: Retrieve session
        Session updatedSession = sessionService
                .getSession(appName, userId, sessionId, Optional.empty()).blockingGet();
        // Step 9: print the state
        System.out.println("===Final Session State ===");
        updatedSession.state().forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
