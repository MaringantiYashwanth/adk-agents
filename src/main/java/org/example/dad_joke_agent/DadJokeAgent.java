package org.example.dad_joke_agent;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.models.langchain4j.LangChain4j;
import com.google.adk.tools.Annotations;
import com.google.adk.tools.FunctionTool;
import dev.langchain4j.model.openai.OpenAiChatModel;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.List;

public class DadJokeAgent {
    public static BaseAgent ROOT_AGENT = initAgent();

    private static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("dad-joke-agent")
                .description("Dad Joke Agent that tells dad jokes")
                .model("gemini-3.5-flash-lite")
                .instruction("You are a helpful assistant that tells dad jokes." +
                        "Ask for the user's name and tell them a dad joke.")
                .tools(FunctionTool.create(DadJokeAgent.class, "getDadJoke"))
                .build();
    }

    @Annotations.Schema(description = "Returns a random dad joke.")
    public static String getDadJoke() {
        List<String> dadJokes = List.of(
                "Why did the chicken cross the road? To get to the other side!",
                "What do you call a belt made of watches? A waist of time.",
                "What do you call fake spaghetti? An impasta!",
                "Why did the scarecrow win an award? Because he was outstanding in his field!"
        );
        return dadJokes.get((int) (Math.random() * dadJokes.size()));
        // we can also do this dadJokes.get(ThreadLocalRandom.current().nextInt(dadJokes.size()));
    }

    private static LangChain4j configureModel() {
        Dotenv dotenv = Dotenv.load();
        String apiKey = dotenv.get("OPENROUTER_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("OPENROUTER_API_KEY environment variable is not set.");
        }

        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName("openai/gpt-4o-mini")
                .baseUrl("https://openrouter.ai/api/v1")
                .build();

        return LangChain4j.builder()
                .chatModel(model)
                .modelName("openai/gpt-4o-mini")
                .build();
    }

}
