# 🌾 FARMER VOICE AI
### Your Voice. Your Language. Smarter Farming.

**An AI-powered multilingual agricultural assistant that makes crop-related guidance accessible through natural voice conversations.**

---

## 🌱 About the Project

Farmer Voice AI is an intelligent voice-based agricultural assistance platform designed to bridge the gap between farmers and digital agricultural knowledge.

Using Google's Gemini AI and Spring Boot, the application understands farmers' natural-language questions and provides relevant agricultural guidance in English and Telugu.

Our goal is to make AI-powered agricultural assistance simple, accessible and understandable for farmers, regardless of their technical background.

## 🎯 The Challenge

Agriculture plays a vital role in everyday life, but farmers can face several information-access challenges:

- Identifying crop diseases and understanding symptoms.
- Finding accessible agricultural guidance.
- Language barriers in existing digital platforms.
- Difficulty using technology that depends on complex text-based interactions.

## 💡 The Innovation

Farmer Voice AI transforms agricultural assistance into a conversational experience.

Instead of navigating complicated applications, farmers can simply speak their questions in a supported language and receive AI-generated guidance.

## ⭐ Core Capabilities

**01. Voice-First Experience**

Interact with the application using microphone-based voice input.

**02. Multilingual Communication**

Communicate in English and Telugu.

**03. Generative AI Integration**

Google Gemini AI processes natural-language questions and generates relevant responses.

**04. Agricultural Guidance**

Get information about crop-related problems, symptoms and possible diseases.

**05. Speech-Based Responses**

Listen to responses through browser speech synthesis.

**06. Accessible Interface**

A straightforward interface designed to make interaction easier for farmers.

---

## 🧰 Technology & Engineering

| Category |                                               Implementation |
|
| Programming Language                                     Java 21 |
| Backend Framework |                                      Spring Boot 3.5.7 |
| AI Engine |                                              Google Gemini API |
| Frontend |                                               HTML, CSS, JavaScript |
| Voice Input |                                            Web Speech API |
| Voice Output |                                           Speech Synthesis API |
| Build Automation |                                       Maven |
| Containerization |                                       Docker |
| Application Deployment |                                 Docker Compose |

## 🏗️ Application Workflow

```text
       FARMER
          |
          v
    Voice Question
          |
          v
   Speech Recognition
          |
          v
   Frontend Interface
          |
          v
   Spring Boot Backend
          |
          v
     Gemini API
          |
          v
   AI Response Generation
          |
          v
    Response Display
          |
          v
     Voice Output
          |
          v
        FARMER
```

---

## 🚀 Quick Start

Farmer Voice AI supports containerized execution through Docker Compose.

### System Requirements

- Docker Engine or Docker Desktop
- Docker Compose V2
- Google Gemini API key
- Internet connectivity for Gemini API access

**Note:** Java and Maven installations are not required on the host machine when using Docker Compose.

### 1. Clone the Repository

```bash
git clone https://github.com/Inagantijyothi/farmer-voice-ai.git
cd farmer-voice-ai
```

### 2. Configure Environment Variables

The application requires a Gemini API key for AI-powered functionality.

Create a `.env` file in the project root directory.

**Environment configuration:**

```env
GEMINI_API_KEY=your_gemini_api_key_here
```

### 3. Obtain Your Gemini API Key

1. Open [Google AI Studio](https://aistudio.google.com/apikey).
2. Sign in using your Google account.
3. Generate an API key.
4. Copy the key into your local `.env` file.

### 4. Launch the Application

Execute:

```bash
docker compose up
```

Docker Compose builds the application image and starts the service.

For an explicit rebuild:

```bash
docker compose up --build
```

### 5. Access the Application

After successful startup, visit:

**http://localhost:8080**

### 6. Stop the Application

```bash
docker compose down
```


## 🔐 Environment Variables Reference

| Variable | Purpose | Mandatory |

| `GEMINI_API_KEY` | Authenticates requests to Google Gemini AI | Yes |

### API Security

- API keys are supplied through environment variables.
- Actual credentials must never be committed to GitHub.
- The `.env` file must remain excluded through `.gitignore`.
- Users must generate and configure their own API credentials.

---

## 📂 Repository Structure

```text
farmer-voice-ai/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── farmervoiceai/
│       │
│       └── resources/
│           ├── static/
│           └── application.properties
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── mvnw
├── .gitignore
└── README.md
```

---

## 🌐 Language Accessibility

| Language | Support |
|---|---|
| English | Available |
| Telugu | Available |

---

## 🔭 Future Vision

Farmer Voice AI is designed with opportunities for further development:

- Broader crop and disease knowledge coverage.
- Additional Indian regional languages.
- Weather-based agricultural recommendations.
- Location-aware agricultural information.
- Agricultural expert connectivity.
- Dedicated Android application.

---

## ⚠️ Responsible AI

AI-generated agricultural responses are intended as preliminary informational guidance, not a substitute for professional agricultural diagnosis.

Farmers should consult qualified agricultural experts before making important crop-treatment decisions.

---

## 👨‍💻 Project Information

**Project Name:** Farmer Voice AI

**Developer:** I. Jyothi

**GitHub:** [Inagantijyothi](https://github.com/Inagantijyothi)

**Repository:** [Farmer Voice AI](https://github.com/Inagantijyothi/farmer-voice-ai)

---


### 🌱 Bridging Agriculture and Artificial Intelligence

**Making agricultural knowledge accessible, one conversation at a time.**

