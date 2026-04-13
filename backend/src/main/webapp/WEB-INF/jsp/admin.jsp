<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Task Manager - Admin</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; padding: 20px; margin: 0;}
        .header { display: flex; justify-content: space-between; align-items: center; background: #fff; padding: 10px 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin-bottom:20px;}
        .logout-btn { background: #dc3545; color: white; padding: 8px 15px; border-radius: 4px; text-decoration:none; }
        table { width: 100%; border-collapse: collapse; background: white; margin-top: 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.05);}
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #f8f9fa; }
        .back-btn { color: #007bff; text-decoration: none; margin-bottom:10px; display:inline-block;}
        .input-form { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.05); margin-bottom: 20px;}
        .input-form label { font-weight: bold; margin-top: 10px; display: block; }
        .input-form input, .input-form select { width: 100%; padding: 8px; margin: 8px 0; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        .submit-btn { background-color: #28a745; color: white; border: none; padding: 10px; border-radius: 4px; cursor: pointer; width: 100%; margin-top:10px;}
        .msg {font-weight:bold; margin-bottom:10px;}
    </style>
</head>
<body>
    <div class="header">
        <div style="font-weight:bold; font-size:18px;">Admin - User Management</div>
        <a href="/logout" class="logout-btn">Logout</a>
    </div>

    <a href="/dashboard" class="back-btn">&larr; Back to Dashboard</a>
    
    <div class="input-form">
        <h3>Create User</h3>
        <% if(request.getAttribute("error") != null) { %> <div class="msg" style="color:red;"><%= request.getAttribute("error") %></div> <% } %>
        <% if(request.getAttribute("success") != null) { %> <div class="msg" style="color:green;"><%= request.getAttribute("success") %></div> <% } %>
        <form action="/admin/users/save" method="post">
            <label>Username</label>
            <input type="text" name="username" required>
            
            <label>Password</label>
            <input type="password" name="password" required>
            
            <label>Role</label>
            <select name="role">
                <option value="TEAM_MEMBER">Team Member</option>
                <option value="MANAGER">Manager</option>
                <option value="ADMIN">Admin</option>
            </select>
            
            <button type="submit" class="submit-btn">Save User</button>
        </form>
    </div>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Username</th>
                <th>Role</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="u" items="${users}">
                <tr>
                    <td>${u.id}</td>
                    <td>${u.username}</td>
                    <td>${u.role}</td>
                    <td>
                        <a href="/admin/users/delete/${u.id}" style="color:red; text-decoration:none;">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
