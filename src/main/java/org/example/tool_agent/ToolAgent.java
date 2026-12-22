package org.example.tool_agent;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.FunctionTool;
import dev.langchain4j.agent.tool.Tool;

import java.time.LocalDateTime;
import java.util.Map;

public class ToolAgent {
    public static BaseAgent ROOT_AGENT = initAgent();
    public static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("tool-agent")
                .description("Get the current time in the format.")
                .model("gemini-3.5-flash-lite")
                .instruction("You are a helpful assistant that tells the current time in the format." +
                        "Use the 'getCurrentTime' tool for this purpose")
                .tools(FunctionTool.create(ToolAgent.class, "getCurrentTime"))
                .build();
    }

    /* Mock Tool implementation */
//    @Annotations.Schema(description = "Get the current time for the given city.")
//    public static Map<String, String> getCurrentTime(
//            @Annotations.Schema(name = "city", description = "Name of the city to get time for") String city
//    ) {
//        return Map.of("city", city, "forecast", "The time is 10:30am.");
//    }
    @Tool("Get the current time in the format")
    public static Map<String, String> getCurrentTime() {
        System.out.println("=======Tool Executed=======");
        // in the map value I want to pass YYYY-MM-DD HH:MM:SS format of the current time
        // don't use built in tools with custom function tools
        return Map.of("current time: ", LocalDateTime.now().toString());
    }
    // do google search
    @Tool("google search")
    public static Map<String, String> googleSearch() {
        System.out.println("=======Tool Executed=======");
        // in the map value I want to pass YYYY-MM-DD HH:MM:SS format of the current time
        // don't use built in tools with custom function tools
        return Map.of("google search: ", "https://www.google.com/search?q=java");
    }

}
