<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Task Manager - Task List</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; padding: 20px; margin: 0;}
        .header { display: flex; justify-content: space-between; align-items: center; background: #fff; padding: 10px 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin-bottom:20px;}
        .logout-btn { background: #dc3545; color: white; border: none; padding: 8px 15px; border-radius: 4px; text-decoration:none; }
        table { width: 100%; border-collapse: collapse; background: white; margin-top: 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.05);}
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #f8f9fa; }
        .back-btn { color: #007bff; text-decoration: none; margin-bottom:10px; display:inline-block;}
    </style>
</head>
<body>
    <div class="header">
        <div style="font-weight:bold; font-size:18px;">All Tasks</div>
        <a href="/logout" class="logout-btn">Logout</a>
    </div>

    <a href="/dashboard" class="back-btn">&larr; Back to Dashboard</a>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Task Name</th>
                <th>Description</th>
                <th>Due Date</th>
                <th>Priority</th>
                <th>Assignee</th>
                <th>Status</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="t" items="${tasks}">
                <tr>
                    <td>${t.id}</td>
                    <td>${t.name}</td>
                    <td>${t.description}</td>
                    <td>${t.dueDate}</td>
                    <td><b>${t.priority}</b></td>
                    <td>${t.assignee != null ? t.assignee.username : 'Unassigned'}</td>
                    <td>${t.status}</td>
                </tr>
            </c:forEach>
            <c:if test="${empty tasks}">
                <tr><td colspan="7">No tasks found.</td></tr>
            </c:if>
        </tbody>
    </table>
</body>
</html>
