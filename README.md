# JavaAIExample

> Full-stack AI-powered task query system with React + Spring Boot + H2 Database + Spring AI + Phi-3 Mini (Ollama)

Ask questions about tasks in natural language and get instant results powered by AI!

## 🚀 Features

- **Natural Language Queries**: Ask about tasks using plain English
- **AI-Powered Interpretation**: Phi-3 Mini LLM interprets user intent and generates appropriate database queries
- **Two Data Models**: 
  - `task_details`: Store task information
  - `task_history`: Track task changes over time
- **React Frontend**: Modern, responsive UI with real-time query processing
- **Spring Boot Backend**: RESTful API with Spring AI integration
- **H2 Database**: Embedded database with pre-loaded sample data
- **Lightweight**: Uses Phi-3 Mini (3.8B params, ~2.3GB) - runs efficiently on CPU

## 📋 Prerequisites

- **Java 17 or higher** (you have Java 25 ✓)
- **Maven 3.6+** (installed at `C:\Users\satis\tools\apache-maven-3.9.6` ✓)
- **Node.js 16+** and **npm** (for frontend)
- **Ollama** (for running the LLM locally)

## 🎯 Quick Start

### 1. Install and Setup Ollama with Phi-3 Mini

```powershell
# Install Ollama (if not already installed)
winget install Ollama.Ollama

# Or download from: https://ollama.com/download/windows

# Pull the Phi-3 Mini model (~2.3GB download)
ollama pull phi3:mini

# Verify it's running
ollama list

# Test the model (optional)
ollama run phi3:mini "show me all open tasks"
```

**Note**: Ollama runs as a background service on Windows after installation. The API will be available at `http://localhost:11434`.

### 2. Run the Backend

```powershell
# Navigate to project root
cd c:\Projects\MyTests\sagowdatesting\JavaAIExample

# Build the project
mvn clean package -DskipTests

# Run the Spring Boot application
mvn spring-boot:run

# Or run the JAR directly
java -jar target\java-ai-example-1.0.0.jar
```

The backend will start on **http://localhost:8080**

**H2 Console**: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: (leave empty)

### 3. Run the Frontend

```powershell
# Navigate to frontend directory
cd frontend

# Install dependencies (first time only)
npm install

# Start the development server
npm start
```

The frontend will open automatically at **http://localhost:3000**

## 🧪 Try It Out

Once both backend and frontend are running, try these natural language queries:

- "Show me all open tasks"
- "Tasks assigned to John Doe"
- "Show completed tasks"
- "History of TASK-001"
- "All tasks in progress"
- "Tasks by Jane Smith"

## 📊 Database Schema

### task_details
| Column | Type | Description |
|--------|------|-------------|
| task_id | BIGINT | Primary key |
| task_number | VARCHAR(50) | Unique task number (e.g., TASK-001) |
| task_name | VARCHAR(255) | Task name |
| task_executor_name | VARCHAR(255) | Person assigned to task |
| task_status | VARCHAR(50) | OPEN, IN_PROGRESS, COMPLETED |
| task_notes | TEXT | Additional notes |
| created_date | TIMESTAMP | Creation timestamp |
| created_by | VARCHAR(255) | Creator username |
| updated_date | TIMESTAMP | Last update timestamp |
| updated_by | VARCHAR(255) | Last updater username |

### task_history
| Column | Type | Description |
|--------|------|-------------|
| history_id | BIGINT | Primary key |
| task_id | BIGINT | Foreign key to task_details |
| task_number | VARCHAR(50) | Task number |
| action | VARCHAR(100) | Action performed |
| action_by | VARCHAR(255) | Person who performed action |
| action_date | TIMESTAMP | When action occurred |
| old_status | VARCHAR(50) | Previous status |
| new_status | VARCHAR(50) | New status |
| notes | TEXT | Action notes |

## 🛠️ API Endpoints

### Query Endpoint (AI-powered)
```http
POST /api/query
Content-Type: application/json

{
  "userQuery": "show me all open tasks"
}
```

### Direct Endpoints
- `GET /api/tasks` - Get all tasks
- `GET /api/tasks/{taskNumber}` - Get specific task
- `GET /api/history` - Get all history
- `GET /api/history/{taskNumber}` - Get task history
- `GET /api/health` - Health check

## 🎨 How It Works

1. **User enters a natural language query** in the React frontend
2. **Frontend sends query to backend** via POST /api/query
3. **Backend sends query to Phi-3 Mini (Ollama)** for interpretation
4. **LLM responds with structured intent**: 
   - TYPE: TASKS or HISTORY
   - FILTER: status, executor, taskNumber, etc.
5. **Backend executes appropriate JPA repository query**
6. **Results returned as JSON** to frontend
7. **Frontend displays results** in a table

## 📝 Configuration

### Backend Configuration (`application.yml`)

```yaml
spring:
  ai:
    ollama:
      base-url: http://localhost:11434
      chat:
        options:
          model: phi3:mini
          temperature: 0.7
```

**Change the model**: Edit `model: phi3:mini` to use a different model:
- `tinyllama` (ultra-lightweight, 637MB)
- `gemma:2b` (balanced, 1.4GB)
- `llama3.2` (larger, better quality)

### Frontend Configuration (`package.json`)

The frontend proxies API calls to the backend:
```json
"proxy": "http://localhost:8080"
```

## 🐛 Troubleshooting

### "Connection refused" to Ollama
- Ensure Ollama is running: `ollama list`
- Check service status: Task Manager → Services → Ollama
- Restart Ollama: Stop and start the Ollama service

### "Model not found"
```powershell
ollama pull phi3:mini
```

### Backend won't start
- Check Java version: `java -version` (need 17+)
- Check Maven: `mvn -v`
- Check port 8080 isn't in use: `netstat -ano | findstr :8080`

### Frontend won't start
- Check Node.js: `node -v` (need 16+)
- Check npm: `npm -v`
- Delete `node_modules` and `package-lock.json`, then `npm install`

## 📦 Project Structure

```
JavaAIExample/
├── src/
│   ├── main/
│   │   ├── java/com/example/jaiai/
│   │   │   ├── JavaAIExampleApplication.java
│   │   │   ├── controller/
│   │   │   │   └── TaskController.java
│   │   │   ├── service/
│   │   │   │   └── TaskQueryService.java
│   │   │   ├── repository/
│   │   │   │   ├── TaskDetailsRepository.java
│   │   │   │   └── TaskHistoryRepository.java
│   │   │   ├── entity/
│   │   │   │   ├── TaskDetails.java
│   │   │   │   └── TaskHistory.java
│   │   │   └── dto/
│   │   │       ├── QueryRequest.java
│   │   │       └── QueryResponse.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── schema.sql
│   │       └── data.sql
│   └── test/
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── App.js
│   │   ├── App.css
│   │   ├── index.js
│   │   └── index.css
│   └── package.json
├── pom.xml
└── README.md
```

## 🔧 Tech Stack

**Backend**:
- Spring Boot 3.2.0
- Spring Data JPA
- Spring AI 0.8.1 (Ollama integration)
- H2 Database
- Lombok
- Maven

**Frontend**:
- React 18.2
- Axios
- CSS3 (responsive design)

**AI/ML**:
- Ollama (local LLM runtime)
- Phi-3 Mini 3.8B (Microsoft)

## 📖 Learn More

- [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- [Ollama Models](https://ollama.com/library)
- [Phi-3 Model Card](https://ollama.com/library/phi3)
- [H2 Database](https://www.h2database.com/)
- [React Documentation](https://react.dev/)

## 🤝 Contributing

This is a learning/demo project. Feel free to:
- Add more complex query patterns
- Implement authentication
- Add more tables and relationships
- Improve the LLM prompt engineering
- Add unit and integration tests

## 📄 License

This is a sample educational project - feel free to use and modify as needed.

---

**Made with ❤️ using Spring Boot, React, and Phi-3 Mini**
