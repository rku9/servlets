<%@page import="java.util.List, com.servlet.Models.Query, java.time.format.DateTimeFormatter" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Query List</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: whitesmoke;
        color: #222;
        margin: 24px;
    }
    .container {
        max-width: 1000px;
        margin: 40px auto;
        background-color: white;
        border: 1px solid lightgray;
        padding: 18px;
        border-radius: 4px;
    }
    h1 {
        font-size: 22px;
        margin: 0 0 12px;
        color: dimgray;
    }
    h3 {
        margin: 20px 0 12px;
        color: dimgray;
        font-size: 18px;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-bottom: 24px;
    }
    th {
        text-align: left;
        padding: 10px;
        border-bottom: 1px solid lightgray;
        background-color: dodgerblue;
        color: white;
        font-weight: normal;
        border-radius: 2px 2px 0 0;
    }
    td {
        padding: 10px;
        border-bottom: 1px solid #e6e6e6;
    }
    tr:hover td {
        background-color: #f1faff;
    }
    .action-form {
        display: inline-block;
        margin: 0;
    }
    input[type="submit"] {
        padding: 6px 10px;
        border: none;
        border-radius: 3px;
        background-color: dodgerblue;
        color: white;
        cursor: pointer;
        font-size: 13px;
    }
    input[type="submit"]:hover {
        background-color: deepskyblue;
    }
    .empty {
        text-align: center;
        color: gray;
        font-style: italic;
        padding: 10px 0;
    }
    .timestamp {
        font-size: 12px;
        color: #666;
       
    }
    .date {
        font-weight: 500;
    }
    .time {
        color: #888;
    }
    .logout-btn {
        float: right;
        display: inline-block;
        margin: 0;
        padding: 6px 12px;
        background-color: dodgerblue;
        color: white;
        text-decoration: none;
        border-radius: 3px;
        font-size: 14px;
        line-height: 24px;
    }
    .logout-btn:hover {
        background-color: deepskyblue;
    }
</style>
</head>
<body>

<div class="container">
	<h1></h1>
    <h1>Query List</h1>
	<a class="logout-btn" href="<%= request.getContextPath() %>/logout">Logout</a>
    <h3>Active Queries</h3>
    <%
        List<Query> queries = (List<Query>)request.getAttribute("queries");
        boolean hasActive = false;
        if (queries != null) {
    %>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Message</th>
                <th>Submitted</th>
                <th>Action</th>
            </tr>
            <%
                for (Query query : queries) {
                    if (!query.getIsArchived()) {
                        hasActive = true;
            %>
            <tr>
                <td><%= query.getId() %></td>
                <td><%= query.getName() %></td>
                <td><%= query.getEmail() %></td>
                <td><%= query.getMessage() %></td>
                <td class="timestamp">
                    <%
                        if (query.getCreatedAt() != null) {
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy");
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");
                            String formattedDate = query.getCreatedAt().format(dateFormatter);
                            String formattedTime = query.getCreatedAt().format(timeFormatter);
                    %>
                        <div class="date"><%= formattedDate %></div>
                        <div class="time"><%= formattedTime %></div>
                    <%
                        } else {
                    %>
                        <div class="time">-</div>
                    <%
                        }
                    %>
                </td>
                <td>
                    <form action="<%= request.getContextPath() %>/admin/archive" method="post" class="action-form">
                        <input type="hidden" name="queryId" value="<%= query.getId() %>">
                        <input type="hidden" name="toBeArchived" value="true">
                        <input type="submit" value="Archive">
                    </form>
                </td>
            </tr>
            <%
                    }
                }
                if (!hasActive) {
            %>
            <tr>
                <td colspan="6" class="empty">No active queries</td>
            </tr>
            <%
                }
            %>
        </table>
    <%
        }
    %>

    <h3>Archived Queries</h3>
    <%
        boolean hasArchived = false;
        if (queries != null) {
    %>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Message</th>
                <th>Submitted</th>
                <th>Action</th>
            </tr>
            <%
                for (Query query : queries) {
                    if (query.getIsArchived()) {
                        hasArchived = true;
            %>
            <tr>
                <td><%= query.getId() %></td>
                <td><%= query.getName() %></td>
                <td><%= query.getEmail() %></td>
                <td><%= query.getMessage() %></td>
                <td class="timestamp">
                    <%
                        if (query.getCreatedAt() != null) {
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy");
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");
                            String formattedDate = query.getCreatedAt().format(dateFormatter);
                            String formattedTime = query.getCreatedAt().format(timeFormatter);
                    %>
                        <div class="date"><%= formattedDate %></div>
                        <div class="time"><%= formattedTime %></div>
                    <%
                        } else {
                    %>
                        <div class="time">-</div>
                    <%
                        }
                    %>
                </td>
                <td>
                    <form action="<%= request.getContextPath() %>/admin/archive" method="post" class="action-form">
                        <input type="hidden" name="queryId" value="<%= query.getId() %>">
                        <input type="hidden" name="toBeArchived" value="false">
                        <input type="submit" value="Unarchive" color="grey">
                    </form>
                </td>
            </tr>
            <%
                    }
                }
                if (!hasArchived) {
            %>
            <tr>
                <td colspan="6" class="empty">No archived queries</td>
            </tr>
            <%
                }
            %>
        </table>
    <%
        }
    %>
</div>

</body>
</html>