<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Task Manager - Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; padding: 20px; margin: 0;}
        .header { display: flex; justify-content: space-between; align-items: center; background: #fff; padding: 10px 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .greeting { font-size: 18px; font-weight: bold; }
        .logout-btn { background: #dc3545; color: white; border: none; padding: 8px 15px; border-radius: 4px; cursor: pointer; text-decoration:none; }
        .container { margin-top: 20px; padding: 20px; background: white; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.05);}
        .action-btn { background: #007bff; color: white; padding: 10px 15px; border: none; border-radius: 4px; cursor: pointer; text-decoration: none; display: inline-block; margin-right: 10px;}
        .action-btn:hover { background: #0056b3; }
        .nav-links { margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class="header">
        <div class="greeting">Welcome, ${user.username}!</div>
        <a href="/logout" class="logout-btn">Logout</a>
    </div>

    <div class="container">
        <h2>Dashboard Actions</h2>
        <div class="nav-links">
            <a href="/tasks/list" class="action-btn">View All Tasks</a>
            <a href="/tasks/create" class="action-btn">Create New Task</a>
            <a href="/tasks/update-status" class="action-btn">Update Task Status</a>
            <a href="/admin/users" class="action-btn" style="background:#28a745;">Admin Panel</a>
        </div>
    </div>
</body>
</html>
