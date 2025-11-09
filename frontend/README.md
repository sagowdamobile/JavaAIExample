# JavaAIExample Frontend

React-based UI for querying tasks using natural language.

## 🚀 Quick Start

### Prerequisites
- Node.js 16 or higher
- npm (comes with Node.js)

### Installation

```powershell
# Install dependencies
npm install
```

### Development

```powershell
# Start development server (auto-reloads on changes)
npm start
```

Opens at: **http://localhost:3000**

### Production Build

```powershell
# Create optimized production build
npm run build

# Output in: build/ directory
```

## 📁 Project Structure

```
frontend/
├── public/
│   └── index.html          # HTML template
├── src/
│   ├── App.js              # Main component
│   ├── App.css             # Styles
│   ├── index.js            # React entry point
│   └── index.css           # Global styles
└── package.json            # Dependencies
```

## 🎨 Features

- **Natural Language Input**: Text box for queries
- **Example Queries**: Quick-click buttons for common queries
- **Real-time Results**: Instant display of tasks or history
- **Responsive Tables**: Mobile-friendly data display
- **Status Badges**: Color-coded task statuses
- **Error Handling**: User-friendly error messages
- **Loading States**: Visual feedback during processing

## 🔧 Configuration

### Backend API URL

The frontend proxies API requests to the backend. Edit `package.json`:

```json
"proxy": "http://localhost:8080"
```

For production, update API calls in `App.js`:

```javascript
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080';
axios.post(`${API_BASE_URL}/api/query`, { userQuery: query });
```

## 🐛 Troubleshooting

### Module not found errors
```powershell
rm -rf node_modules package-lock.json
npm install
```

### Port 3000 already in use
```powershell
# Use a different port
set PORT=3001 && npm start
```

### Cannot connect to backend
- Ensure backend is running on http://localhost:8080
- Check proxy configuration in package.json
- Verify CORS is enabled on backend

## 📦 Dependencies

- **react**: UI library
- **react-dom**: DOM rendering
- **react-scripts**: Build tooling
- **axios**: HTTP client for API calls

## 🎯 Example Queries

Try these in the UI:
- "Show me all open tasks"
- "Tasks assigned to John Doe"
- "Show completed tasks"
- "History of TASK-001"
- "All tasks in progress"

## 📖 Learn More

- [React Documentation](https://react.dev/)
- [Create React App](https://create-react-app.dev/)
- [Axios Documentation](https://axios-http.com/)
