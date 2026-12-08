# NariVoice

### AI-Assisted Endometriosis Symptom Screening and Referral Support

NariVoice is an AI-assisted healthcare screening platform designed to support ASHA and ANM workers in identifying, documenting, and referring women who may be experiencing symptoms associated with endometriosis.

It uses conversational AI to ask relevant follow-up questions, collect symptom information, and organize responses into structured screening data. The goal is to make early symptom recognition and documentation more accessible, particularly in communities where severe menstrual pain is often normalized or overlooked.

## Understanding the Problem: Endometriosis

Endometriosis is a chronic gynaecological disease in which tissue similar to the lining of the uterus grows outside the uterus. It can cause inflammation, scar tissue formation, and chronic pain.

Common symptoms include:

- Severe menstrual pain that may interfere with daily activities
- Chronic pelvic or lower abdominal pain
- Pain during or after sexual intercourse
- Painful bowel movements or urination, particularly during menstruation
- Heavy menstrual bleeding
- Difficulty getting pregnant in some individuals
- Fatigue and bloating

Endometriosis can take years to be recognized and diagnosed. Its symptoms vary between individuals and can overlap with other conditions.

**The challenge:** Frontline health workers often manage multiple responsibilities, while lengthy manual screening and documentation processes can make consistent symptom recording difficult.

## Our Solution

NariVoice aims to simplify the initial symptom-screening process through an AI-assisted conversational workflow.

It helps ASHA and ANM workers:

- Collect information about menstrual and pelvic pain through simple questions.
- Ask relevant follow-up questions based on responses.
- Convert conversational responses into structured symptom data.
- Evaluate collected information using a rule-based screening component.
- Generate screening results to support further medical evaluation and referral.

## Key Features

- **Conversational AI:** Uses Google Gemini to generate follow-up questions based on the conversation.
- **Structured Symptom Extraction:** Converts natural-language responses into structured screening information.
- **Rule-Based Screening:** Evaluates collected symptoms using a dedicated screening component.
- **Screening Results:** Organizes findings to support referral decisions.
- **REST APIs:** Provides backend endpoints for interacting with the screening workflow.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming language |
| Spring Boot | Backend framework |
| Spring AI | AI integration |
| Google Gemini | Conversational AI and follow-up questions |
| Maven | Build and dependency management |

## Getting Started

### Prerequisites

- Java 25
- Git
- Google Gemini API key

### 1. Clone the Repository

```bash
git clone https://github.com/priyalgupta776-ux/NariVoice.git
cd NariVoice
```

### 2. Configure the Gemini API Key

NariVoice reads the Gemini API key from an environment variable.

On macOS/Linux:

```bash
export GEMINI_API_KEY="your_gemini_api_key"
```

Do not commit your actual API key or share it publicly.

### 3. Run the Application

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/screening/chat` | Submit a response and continue the screening conversation |
| GET | `/api/screening/state` | Retrieve the current screening state |

The chat endpoint accepts plain-text input.

## Future Enhancements

- Voice-based interaction for easier use by frontline health workers.
- ASHA worker dashboard for managing screening records.
- Patient record management and screening history.
- Doctor appointment scheduling and referral tracking.
- Patient appointment notifications.

## Medical Disclaimer

NariVoice is an early-stage symptom-screening and referral-support prototype. It does not diagnose endometriosis or any other medical condition, prescribe medication, or replace professional medical evaluation. Screening results are intended to support referral to qualified healthcare professionals.

## Project Information

Developed for the **Code a Billion Hackathon – Health Track**.

**Repository:** [NariVoice on GitHub](https://github.com/priyalgupta776-ux/NariVoice)

**Medical Reference:** [World Health Organization – Endometriosis](https://www.who.int/news-room/fact-sheets/detail/endometriosis)
