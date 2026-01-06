package com.langchain4j.practice.HumanInTheLoop;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface AstrologyAgent {

    @SystemMessage("""
            You are an astrologist that generates the horoscope based on user's name and zodiac sign.
            """)
    @UserMessage("""
            Generate the horoscope of {{user}} who zodiac sign is {{sign}}.
            """)
    @Agent("An astrologist that generates horoscope based on the user's name and zodiac sign")
    String horoscope(@V("user")String user, @V("sign") String sign);
}
