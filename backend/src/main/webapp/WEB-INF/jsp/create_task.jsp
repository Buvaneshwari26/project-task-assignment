<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Task Manager - Create Task</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; padding: 20px; margin: 0;}
        .header { display: flex; justify-content: space-between; align-items: center; background: #fff; padding: 10px 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin-bottom:20px;}
        .logout-btn { background: #dc3545; color: white; padding: 8px 15px; border-radius: 4px; text-decoration:none; }
        .input-form { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.05); max-width: 500px; margin: 0 auto;}
        .input-form label { font-weight: bold; margin-top: 10px; display: block; }
        .input-form input, .input-form select, .input-form textarea { width: 100%; padding: 8px; margin: 8px 0; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        .submit-btn { background-color: #28a745; color: white; border: none; padding: 10px; border-radius: 4px; cursor: pointer; width: 100%; margin-top:10px;}
        .back-btn { color: #007bff; text-decoration: none; margin-bottom:10px; display:block; text-align:center;}
        .msg {text-align:center; font-weight:bold; margin-bottom:10px;}
    </style>
</head>
<body>
    <div class="header">
        <div style="font-weight:bold; font-size:18px;">Create Task</div>
        <a href="/logout" class="logout-btn">Logout</a>
    </div>

    <div class="input-form">
        <a href="/dashboard" class="back-btn">&larr; Back to Dashboard</a>
        <% if(request.getAttribute("error") != null) { %> <div class="msg" style="color:red;"><%= request.getAttribute("error") %></div> <% } %>
        <% if(request.getAttribute("success") != null) { %> <div class="msg" style="color:green;"><%= request.getAttribute("success") %></div> <% } %>
        
        <form action="/tasks/create" method="post">
            <label>Name</label>
            <input type="text" name="name" required/>
            
            <label>Description</label>
            <textarea name="description"></textarea>
            
            <label>Due Date</label>
            <input type="date" name="dueDate" required/>
            
            <label>Priority</label>
            <select name="priority">
                <option value="Low">Low</option>
                <option value="Medium">Medium</option>
                <option value="High">High</option>
            </select>
            
            <label>Status</label>
            <select name="status">
                <option value="Pending">Pending</option>
                <option value="In Progress">In Progress</option>
                <option value="Completed">Completed</option>
            </select>
            
            <label>Assignee</label>
            <select name="assignee">
                <c:forEach var="u" items="${users}">
                    <option value="${u.id}">${u.username}</option>
                </c:forEach>
            </select>
            
            <button type="submit" class="submit-btn">Create Task</button>
        </form>
    </div>
</body>
</html>
