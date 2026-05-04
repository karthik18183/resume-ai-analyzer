# 🤖 Resume AI Analyzer

> An AI-powered resume analysis tool built with **Java Spring Boot** + **OpenAI GPT** that gives you an instant fit score, missing keywords, and a rewritten professional summary — in seconds.

[![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)](https://java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![OpenAI](https://img.shields.io/badge/OpenAI-GPT--3.5-412991?style=flat-square&logo=openai)](https://openai.com)
[![License](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](LICENSE)

![Resume AI Analyzer Screenshot](./docs/screenshot.png)

---

## ✨ Features

- 🎯 **Fit Score** — Instant 0–100 match score between your resume and the job description
- 🔑 **Keyword Analysis** — See exactly which keywords you have and which you're missing
- 📝 **AI Resume Rewrite** — Get a GPT-powered professional summary tailored to the role
- 💡 **5 Actionable Improvements** — Specific, prioritized suggestions to improve your chances
- 🏷️ **Experience Level Detection** — Junior / Mid-Level / Senior classification
- ⚡ **REST API** — Clean Spring Boot REST API, ready to integrate anywhere
- 🎨 **Beautiful UI** — Dark-themed frontend, no framework needed

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────┐
│                   Resume AI Analyzer                     │
│                                                          │
│  Frontend (HTML/CSS/JS)  ──►  Spring Boot REST API      │
│       index.html              POST /api/analyze          │
│                                    │                     │
│                               OpenAI GPT-3.5            │
│                               (LLM Analysis)             │
└─────────────────────────────────────────────────────────┘
```

**Tech Stack:**
| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.2 |
| AI/LLM | OpenAI GPT-3.5-turbo |
| Frontend | Vanilla HTML/CSS/JS |
| HTTP Client | Spring RestTemplate |
| Build | Maven |

---

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+
- OpenAI API Key ([get one here](https://platform.openai.com/api-keys))

### 1. Clone the repo
```bash
git clone https://github.com/YOUR_USERNAME/resume-ai-analyzer.git
cd resume-ai-analyzer
```

### 2. Set your OpenAI API key
```bash
# Linux/Mac
export OPENAI_API_KEY=sk-your-key-here

# Windows
set OPENAI_API_KEY=sk-your-key-here
```

### 3. Build and run
```bash
mvn clean package -DskipTests
mvn spring-boot:run
```

### 4. Open the frontend
Open `frontend/index.html` in your browser, or serve it:
```bash
# Using Python
cd frontend
python3 -m http.server 3000
# Then visit http://localhost:3000
```

### 5. Or use the API directly
```bash
curl -X POST http://localhost:8080/api/analyze \
  -H "Content-Type: application/json" \
  -d '{
    "resumeText": "Full Stack Java Developer with 6 years...",
    "jobDescription": "We are looking for a Senior Java Developer..."
  }'
```

---

## 📡 API Reference

### `POST /api/analyze`
Analyze a resume against a job description.

**Request:**
```json
{
  "resumeText": "Your resume content as plain text",
  "jobDescription": "The job description to match against"
}
```

**Response:**
```json
{
  "fitScore": 78,
  "summary": "Strong match on backend skills. Missing cloud certifications.",
  "matchedKeywords": ["Java", "Spring Boot", "REST APIs", "Microservices"],
  "missingKeywords": ["Kubernetes", "GraphQL", "Redis"],
  "improvements": [
    "Add Kubernetes experience or complete a certification course",
    "Quantify impact with metrics (e.g. reduced latency by 30%)",
    "Include a link to your GitHub portfolio",
    "Add the missing tech to your skills section",
    "Tailor your summary to mention their tech stack"
  ],
  "rewrittenSummary": "Full Stack Java Developer with 6 years...",
  "experienceLevel": "Mid-Level"
}
```

### `GET /api/health`
Health check endpoint.
```json
{ "status": "UP", "service": "Resume AI Analyzer", "version": "1.0.0" }
```

---

## 🐳 Docker

```bash
# Build image
docker build -t resume-ai-analyzer .

# Run with API key
docker run -p 8080:8080 -e OPENAI_API_KEY=sk-... resume-ai-analyzer
```

**Dockerfile:**
```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/resume-ai-analyzer-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## ☁️ Deploy to AWS EC2

```bash
# 1. Build JAR
mvn clean package -DskipTests

# 2. SCP to EC2
scp -i your-key.pem target/resume-ai-analyzer-1.0.0.jar ec2-user@your-ip:/home/ec2-user/

# 3. SSH and run
ssh -i your-key.pem ec2-user@your-ip
export OPENAI_API_KEY=sk-...
java -jar resume-ai-analyzer-1.0.0.jar
```

---

## 🧪 Running Tests

```bash
mvn test
```

---

## 🗺️ Roadmap

- [ ] PDF resume upload support
- [ ] Multiple job comparison (batch analyze)
- [ ] LinkedIn profile import
- [ ] Interview question generator based on gaps
- [ ] PostgreSQL history of past analyses
- [ ] LangChain4j integration for RAG-based analysis

---

## 👨‍💻 Author

**Karthik S** — Full Stack Java Developer & AI Builder

- 🌐 [LinkedIn](https://linkedin.com/in/karthik-s-33a94918b)
- 💼 6 years experience | TCS · Verizon · UALR
- 📧 karthik18183@gmail.com

---

## 📄 License

MIT License — feel free to fork, star ⭐, and build on top of this!
