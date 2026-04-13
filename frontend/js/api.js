// Configuration for connecting to the Backend
// Change this to your live Railway deployment URL before deploying to Vercel
const API_BASE = 'http://localhost:8082/api';

// Utility to get current logged in user from localStorage
function getUser() {
    const userStr = localStorage.getItem('user');
    return userStr ? JSON.parse(userStr) : null;
}

// Utility to logout
function logout() {
    localStorage.removeItem('user');
    window.location.href = 'index.html';
}

// Redirect to login if not authenticated
function requireAuth() {
    if (!getUser()) {
        window.location.href = 'index.html';
    }
}
