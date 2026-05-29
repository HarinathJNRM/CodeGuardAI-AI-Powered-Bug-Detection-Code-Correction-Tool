# CodeGuard AI 🚀

An AI-powered bug detection and code correction tool built using Spring Boot, JavaScript, HTML, CSS, and Groq AI.

## 📌 Overview

CodeGuard AI helps developers identify bugs in Java code, understand why errors occur, and receive AI-generated corrected code instantly.

The application uses a Spring Boot backend integrated with Groq LLM and a responsive frontend for real-time code analysis.

## ✨ Features

* 🔍 Detects bugs in Java code
* 📍 Identifies error details and line numbers
* 💡 Explains why the error occurred
* 🔧 Generates corrected code
* 📋 Copy corrected code with one click
* 🤖 AI-powered analysis using Groq
* 🌐 Interactive web interface

## 🛠️ Technologies Used

### Backend

* Java
* Spring Boot
* REST APIs
* WebClient

### Frontend

* HTML
* CSS
* JavaScript

### AI Integration

* Groq API
* Llama 3.3 70B Versatile

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   ├── model
│   │   └── AiBugDetectorApplication
│   └── resources
│       └── application.properties

frontend
├── index.html
├── style.css
└── script.js
```

## 🚀 How to Run

### Clone Repository

```bash
git clone https://github.com/yourusername/CodeGuard-AI.git
```

### Configure API Key

Open:

```properties
src/main/resources/application.properties
```

Add:

```properties
groq.api.key=YOUR_GROQ_API_KEY
```

### Run Backend

Run:

```bash
mvn spring-boot:run
```

Backend starts at:

```text
http://localhost:8080
```

### Run Frontend

Open:

```text
index.html
```

in your browser.

## 📸 Key Functionalities

### Error Detection

Detects runtime and logical issues in Java code.

### Root Cause Analysis

Provides simple explanations for detected issues.

### Code Correction

Generates corrected code using AI.

### Copy Code

Allows users to copy the corrected code instantly.

## 🎯 Future Enhancements

* Multi-language support (Python, C++, JavaScript)
* Code quality score
* Severity levels (High/Medium/Low)
* Analysis history
* PDF report generation
* User authentication
* Database integration

## 👨‍💻 Author

Harinath Jujare

## ⭐ Support

If you found this project useful, consider giving it a star on GitHub.
