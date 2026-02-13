const API_URL = 'http://localhost:8080/api';

function checkAuth() {
    const token = localStorage.getItem('token');
    if (!token) {
        window.location.href = 'login.html';
    }
    return token;
}

function showError(elementId, message) {
    const errorDiv = document.getElementById(elementId);
    errorDiv.textContent = message;
    errorDiv.style.display = 'block';
    setTimeout(() => {
        errorDiv.style.display = 'none';
    }, 5000);
}

function showSuccess(elementId, message) {
    const successDiv = document.getElementById(elementId);
    successDiv.textContent = message;
    successDiv.style.display = 'block';
    setTimeout(() => {
        successDiv.style.display = 'none';
    }, 3000);
}

async function register(event) {
    event.preventDefault();
    
    const username = document.getElementById('username').value;
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    
    try {
        const response = await fetch(`${API_URL}/auth/register`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ username, email, password, role: 'USER' })
        });
        
        const data = await response.json();
        
        if (response.ok) {
            showSuccess('message', 'Registration successful! Redirecting to login...');
            setTimeout(() => {
                window.location.href = 'login.html';
            }, 2000);
        } else {
            showError('message', data.message || 'Registration failed');
        }
    } catch (error) {
        showError('message', 'Network error. Please try again.');
    }
}

async function login(event) {
    event.preventDefault();
    
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    
    try {
        const response = await fetch(`${API_URL}/auth/login`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ email, password })
        });
        
        const data = await response.json();
        
        if (response.ok) {
            localStorage.setItem('token', data.token);
            localStorage.setItem('email', data.email);
            localStorage.setItem('username', data.username);
            window.location.href = 'dashboard.html';
        } else {
            showError('message', data.message || 'Login failed');
        }
    } catch (error) {
        showError('message', 'Network error. Please try again.');
    }
}

async function logout() {
    const token = localStorage.getItem('token');
    
    try {
        await fetch(`${API_URL}/auth/logout`, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${token}`
            }
        });
    } catch (error) {
        console.error('Logout error:', error);
    }
    
    localStorage.removeItem('token');
    localStorage.removeItem('email');
    localStorage.removeItem('username');
    window.location.href = 'login.html';
}

function loadDashboard() {
    const token = checkAuth();
    const username = localStorage.getItem('username');
    
    document.getElementById('userEmail').textContent = username;
    loadActiveTasks();
    loadProfile();
}

function showTab(tabName) {
    document.querySelectorAll('.tab-btn').forEach(btn => btn.classList.remove('active'));
    document.querySelectorAll('.tab-content').forEach(content => content.classList.remove('active'));
    
    event.target.classList.add('active');
    document.getElementById(tabName + 'Tab').classList.add('active');
    
    if (tabName === 'active') {
        loadActiveTasks();
    } else if (tabName === 'completed') {
        loadCompletedTasks();
    } else if (tabName === 'profile') {
        loadProfile();
    }
}

async function createTask(event) {
    event.preventDefault();
    
    const token = localStorage.getItem('token');
    const title = document.getElementById('title').value;
    const description = document.getElementById('description').value;
    const status = document.getElementById('status').value;
    const reminderTime = document.getElementById('reminderTime').value;
    
    const taskData = { title, description, status };
    if (reminderTime) {
        taskData.reminderTime = reminderTime;
    }
    
    try {
        const response = await fetch(`${API_URL}/user/tasks`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify(taskData)
        });
        
        if (response.ok) {
            showSuccess('taskMessage', 'Task created successfully!');
            document.getElementById('taskForm').reset();
            loadActiveTasks();
        } else if (response.status === 401 || response.status === 403) {
            logout();
        } else {
            showError('taskMessage', 'Failed to create task');
        }
    } catch (error) {
        showError('taskMessage', 'Network error. Please try again.');
    }
}

async function loadActiveTasks() {
    const token = localStorage.getItem('token');
    
    try {
        const response = await fetch(`${API_URL}/user/tasks/active`, {
            headers: {
                'Authorization': `Bearer ${token}`
            }
        });
        
        if (response.ok) {
            const tasks = await response.json();
            displayActiveTasks(tasks);
        } else if (response.status === 401 || response.status === 403) {
            logout();
        }
    } catch (error) {
        console.error('Error loading tasks:', error);
    }
}

async function loadCompletedTasks() {
    const token = localStorage.getItem('token');
    
    try {
        const response = await fetch(`${API_URL}/user/tasks/completed`, {
            headers: {
                'Authorization': `Bearer ${token}`
            }
        });
        
        if (response.ok) {
            const tasks = await response.json();
            displayCompletedTasks(tasks);
        } else if (response.status === 401 || response.status === 403) {
            logout();
        }
    } catch (error) {
        console.error('Error loading tasks:', error);
    }
}

function displayActiveTasks(tasks) {
    const container = document.getElementById('activeTasksContainer');
    
    if (tasks.length === 0) {
        container.innerHTML = '<div class="no-tasks">No active tasks. Create your first task!</div>';
        return;
    }
    
    container.innerHTML = tasks.map(task => {
        const reminderText = task.reminderTime ? 
            `<div class="task-reminder">⏰ Reminder: ${new Date(task.reminderTime).toLocaleString()}</div>` : '';
        
        return `
            <div class="task-card">
                <div class="task-title">${task.title}</div>
                <div class="task-description">${task.description || 'No description'}</div>
                <span class="task-status status-${task.status}">${task.status}</span>
                ${reminderText}
                <div class="task-actions">
                    <button class="btn-complete" onclick="markComplete(${task.id})">Mark Complete</button>
                    <button class="btn-update" onclick="updateTaskPrompt(${task.id}, '${task.title}', '${task.description || ''}', '${task.status}')">Update</button>
                    <button class="btn-delete" onclick="deleteTask(${task.id})">Delete</button>
                </div>
            </div>
        `;
    }).join('');
}

function displayCompletedTasks(tasks) {
    const container = document.getElementById('completedTasksContainer');
    
    if (tasks.length === 0) {
        container.innerHTML = '<div class="no-tasks">No completed tasks yet.</div>';
        return;
    }
    
    container.innerHTML = tasks.map(task => {
        const completedText = task.completedAt ? 
            `<div class="task-reminder">✓ Completed: ${new Date(task.completedAt).toLocaleString()}</div>` : '';
        
        return `
            <div class="task-card">
                <div class="task-title">${task.title}</div>
                <div class="task-description">${task.description || 'No description'}</div>
                <span class="task-status status-COMPLETED">COMPLETED</span>
                ${completedText}
                <div class="task-actions">
                    <button class="btn-delete" onclick="deleteTask(${task.id})">Delete</button>
                </div>
            </div>
        `;
    }).join('');
}

async function markComplete(id) {
    const token = localStorage.getItem('token');
    
    try {
        const response = await fetch(`${API_URL}/user/tasks/${id}/complete`, {
            method: 'PUT',
            headers: {
                'Authorization': `Bearer ${token}`
            }
        });
        
        if (response.ok) {
            showSuccess('taskMessage', 'Task marked as complete!');
            loadActiveTasks();
        } else if (response.status === 401 || response.status === 403) {
            logout();
        } else {
            showError('taskMessage', 'Failed to mark task complete');
        }
    } catch (error) {
        showError('taskMessage', 'Network error. Please try again.');
    }
}

function updateTaskPrompt(id, title, description, status) {
    const newTitle = prompt('Enter new title:', title);
    if (!newTitle) return;
    
    const newDescription = prompt('Enter new description:', description);
    const newStatus = prompt('Enter status (PENDING, IN_PROGRESS, COMPLETED):', status);
    
    updateTask(id, newTitle, newDescription, newStatus);
}

async function updateTask(id, title, description, status) {
    const token = localStorage.getItem('token');
    
    try {
        const response = await fetch(`${API_URL}/user/tasks/${id}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify({ title, description, status })
        });
        
        if (response.ok) {
            showSuccess('taskMessage', 'Task updated successfully!');
            loadActiveTasks();
        } else if (response.status === 401 || response.status === 403) {
            logout();
        } else {
            showError('taskMessage', 'Failed to update task');
        }
    } catch (error) {
        showError('taskMessage', 'Network error. Please try again.');
    }
}

async function deleteTask(id) {
    if (!confirm('Are you sure you want to delete this task?')) return;
    
    const token = localStorage.getItem('token');
    
    try {
        const response = await fetch(`${API_URL}/user/tasks/${id}`, {
            method: 'DELETE',
            headers: {
                'Authorization': `Bearer ${token}`
            }
        });
        
        if (response.ok) {
            showSuccess('taskMessage', 'Task deleted successfully!');
            loadActiveTasks();
            loadCompletedTasks();
        } else if (response.status === 401 || response.status === 403) {
            logout();
        } else {
            showError('taskMessage', 'Failed to delete task');
        }
    } catch (error) {
        showError('taskMessage', 'Network error. Please try again.');
    }
}

async function loadProfile() {
    const token = localStorage.getItem('token');
    
    try {
        const response = await fetch(`${API_URL}/user/profile`, {
            headers: {
                'Authorization': `Bearer ${token}`
            }
        });
        
        if (response.ok) {
            const profile = await response.json();
            document.getElementById('profileUsername').textContent = profile.username;
            document.getElementById('profileEmail').textContent = profile.email;
            document.getElementById('profileRole').textContent = profile.role;
        } else if (response.status === 401 || response.status === 403) {
            logout();
        }
    } catch (error) {
        console.error('Error loading profile:', error);
    }
}
