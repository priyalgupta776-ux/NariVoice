package NariVoice.NariVoice.controller;
import NariVoice.NariVoice.ScreeningState;
import NariVoice.NariVoice.ScreeningEvaluator;
import NariVoice.NariVoice.ScreeningResult;
import NariVoice.NariVoice.ScreeningState;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/screening")
public class ScreeningController {
    private final ChatClient chatClient;
    private final ScreeningState screeningState = new ScreeningState();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final List<String> conversation = new ArrayList<>();
    private final ScreeningEvaluator screeningEvaluator = new ScreeningEvaluator();
    public ScreeningController(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    @PostMapping("/chat")
public String chat(@RequestBody String message) throws Exception {

    conversation.add("User: " + message);

    String history = String.join("\n", conversation);

    // 1. Extract structured information first
    String extractedData = chatClient
            .prompt()
            .user("""
            Extract only the screening information clearly mentioned
by the user in this conversation.

Do NOT extract information from questions asked by NariVoice.
Only use information actually stated by the user.

For yes/no questions, ALWAYS normalize the answer to:
- "yes"
- "no"
- "unknown"

For these fields:
- pain
- periodRelatedPain
- affectsDailyLife
- heavyBleeding
- painDuringBowelMovement
- painDuringUrination
- infertility
- familyHistory

use ONLY:
"yes", "no", or "unknown".

Examples:
- "Yes, I have it" → "yes"
- "No, I don't have it" → "no"
- "Not sure" → "unknown"
- "I don't experience heavy bleeding" → "no"

For painSeverity, use:
"none", "mild", "moderate", "severe", or "unknown".

For painDuration, preserve the duration stated by the user.
For example:
"around three years" → "around three years"

Preserve information that was already mentioned earlier.
Do not replace known information with "unknown".
IMPORTANT:
The JSON field name MUST be exactly "painDurationMonths".
NEVER use "painDuration".
NEVER return a duration as text.

Return ONLY valid JSON:

{
  "pain": "",
  "painSeverity": "",
  "periodRelatedPain": "",
  "affectsDailyLife": "",
  "painDuration": -1,
  "heavyBleeding": "",
  "painDuringBowelMovement": "",
  "painDuringUrination": "",
  "infertility": "",
  "familyHistory": ""
}
For periodRelatedPain, use "yes" when the user clearly says the pain occurs during or around their periods.
Use "no" when they clearly say it is unrelated to their periods.
Use "unknown" when this is not mentioned.

Conversation:
""" + history)
            .call()
            .content();

    // 2. Clean Gemini's response before parsing JSON
    extractedData = extractedData
            .replace("```json", "")
            .replace("```", "")
            .trim();

    // 3. Convert JSON into ScreeningState
    ScreeningState extractedState =
            objectMapper.readValue(extractedData, ScreeningState.class);

    if (!extractedState.pain.equals("unknown")) {
    screeningState.pain = extractedState.pain;
}

if (!extractedState.painSeverity.equals("unknown")) {
    screeningState.painSeverity = extractedState.painSeverity;
}
if (!extractedState.periodRelatedPain.equals("unknown")) {
    screeningState.periodRelatedPain =
            extractedState.periodRelatedPain;
}

if (!extractedState.affectsDailyLife.equals("unknown")) {
    screeningState.affectsDailyLife = extractedState.affectsDailyLife;
}

if (extractedState.painDurationMonths != -1) {
    screeningState.painDurationMonths =
            extractedState.painDurationMonths;
}

if (!extractedState.heavyBleeding.equals("unknown")) {
    screeningState.heavyBleeding = extractedState.heavyBleeding;
}

if (!extractedState.painDuringBowelMovement.equals("unknown")) {
    screeningState.painDuringBowelMovement = extractedState.painDuringBowelMovement;
}
if (!extractedState.painDuringUrination.equals("unknown")) {
    screeningState.painDuringUrination = extractedState.painDuringUrination;
}

if (!extractedState.infertility.equals("unknown")) {
    screeningState.infertility = extractedState.infertility;
}

if (!extractedState.familyHistory.equals("unknown")) {
    screeningState.familyHistory = extractedState.familyHistory;
}
boolean screeningComplete =
        !screeningState.pain.equals("unknown") &&
        !screeningState.periodRelatedPain.equals("unknown") &&
        !screeningState.painSeverity.equals("unknown") &&
        !screeningState.affectsDailyLife.equals("unknown") &&
        screeningState.painDurationMonths != -1 &&
        !screeningState.heavyBleeding.equals("unknown") &&
        !screeningState.painDuringBowelMovement.equals("unknown") &&
        !screeningState.painDuringUrination.equals("unknown") &&
        !screeningState.infertility.equals("unknown") &&
        !screeningState.familyHistory.equals("unknown");
if (screeningComplete) {
    conversation.add("NariVoice: Screening information is complete.");
    return "The screening information is complete. We can now evaluate the information.";
}

    // 4. Generate the next NariVoice question using UPDATED state
    String response = chatClient
            .prompt()
            .system("""
            You are NariVoice, a voice-first early screening assistant
            for frontline health workers such as ASHA and ANM workers.

            Your goal is to collect the information required for an
            early screening conversation.

            You must:
            - understand the user's answers
            - look at the current screening information
            - identify what information is still missing
            - ask ONE simple follow-up question at a time
            - never ask for information that is already known
            - never diagnose a medical condition
            - never prescribe treatment or medication

            Keep questions simple and easy for a frontline health worker
            to ask and understand.

            If all required screening information is available,
            say that the screening information is complete.
            Do not provide a diagnosis.
            """)
            .user("""
            Current screening information:

            
pain: %s
periodRelatedPain: %s
painSeverity: %s
affectsDailyLife: %s
painDurationMonths: %s
heavyBleeding: %s
painDuringBowelMovement: %s
painDuringUrination: %s
infertility: %s
familyHistory: %s

            Conversation so far:
            %s
            """.formatted(
                   screeningState.pain,
                   screeningState.periodRelatedPain,

screeningState.painSeverity,
screeningState.affectsDailyLife,
screeningState.painDurationMonths,
screeningState.heavyBleeding,
screeningState.painDuringBowelMovement,
screeningState.painDuringUrination,
screeningState.infertility,
screeningState.familyHistory,
history
            ))
            .call()
            .content();

    // 5. Save NariVoice's response
    conversation.add("NariVoice: " + response);

    return response;
}

    

@GetMapping("/state")
public ScreeningResult getState() {
    return screeningEvaluator.evaluate(screeningState);
}
@GetMapping("/state/raw")
public ScreeningState getRawState() {
    return screeningState;
}
}