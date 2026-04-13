<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Task Manager - Update Status</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; padding: 20px; margin: 0;}
        .header { display: flex; justify-content: space-between; align-items: center; background: #fff; padding: 10px 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin-bottom:20px;}
        .logout-btn { background: #dc3545; color: white; padding: 8px 15px; border-radius: 4px; text-decoration:none; }
        .input-form { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.05); max-width: 500px; margin: 0 auto;}
        .input-form label { font-weight: bold; margin-top: 10px; display: block; }
        .input-form input, .input-form select, .input-form textarea { width: 100%; padding: 8px; margin: 8px 0; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        .submit-btn { background-color: #007bff; color: white; border: none; padding: 10px; border-radius: 4px; cursor: pointer; width: 100%; margin-top:10px;}
        .back-btn { color: #007bff; text-decoration: none; margin-bottom:10px; display:block; text-align:center;}
        .msg {text-align:center; font-weight:bold; margin-bottom:10px;}
    </style>
</head>
<body>
    <div class="header">
        <div style="font-weight:bold; font-size:18px;">Update Task Status</div>
        <a href="/logout" class="logout-btn">Logout</a>
    </div>

    <div class="input-form">
        <a href="/dashboard" class="back-btn">&larr; Back to Dashboard</a>
        <% if(request.getAttribute("error") != null) { %> <div class="msg" style="color:red;"><%= request.getAttribute("error") %></div> <% } %>
        <% if(request.getAttribute("success") != null) { %> <div class="msg" style="color:green;"><%= request.getAttribute("success") %></div> <% } %>
        
        <form action="/tasks/update-status" method="post">
            <label>Select Task</label>
            <select name="taskId" required>
                <c:forEach var="t" items="${tasks}">
                    <option value="${t.id}">${t.name} (Current: ${t.status})</option>
                </c:forEach>
            </select>
            
            <label>New Status</label>
            <select name="status" required>
                <option value="Pending">Pending</option>
                <option value="In Progress">In Progress</option>
                <option value="Completed">Completed</option>
            </select>
            
            <button type="submit" class="submit-btn" style="background-color:#17a2b8;">Update Status</button>
        </form>
    </div>
</body>
</html>
