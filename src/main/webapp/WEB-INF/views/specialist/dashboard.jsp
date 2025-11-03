<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Specialist Dashboard - Medical Tele-Expertise</title>
    <style>
        /* Notion Dark Theme */
        :root {
            --bg-primary: #191919;
            --bg-secondary: #1f1f1f;
            --bg-tertiary: #252525;
            --text-primary: #f5f5f5;
            --text-secondary: #c7c7c7;
            --border-color: #333333;
            --accent: #2f80ed;
            --accent-hover: #3a8bfd;
            --radius: 8px;
            --transition: 0.2s ease-in-out;
            --font-sans: "Inter", "Segoe UI", system-ui, sans-serif;
        }
        
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }
        
        html, body {
            height: 100%;
            background-color: var(--bg-primary);
            color: var(--text-primary);
            font-family: var(--font-sans);
            line-height: 1.6;
            font-size: 16px;
            -webkit-font-smoothing: antialiased;
        }
        
        .container {
            width: 90%;
            max-width: 1200px;
            margin: 0 auto;
            padding: 2rem 0;
        }
        
        h1, h2, h3 {
            font-weight: 600;
            color: var(--text-primary);
            margin-bottom: 0.6em;
        }
        
        p {
            color: var(--text-secondary);
            margin-bottom: 1em;
        }
        
        button, .btn {
            background: var(--accent);
            color: #fff;
            border: none;
            padding: 0.6rem 1.2rem;
            border-radius: var(--radius);
            cursor: pointer;
            font-weight: 500;
            transition: background var(--transition), transform var(--transition);
        }
        
        button:hover, .btn:hover {
            background: var(--accent-hover);
            transform: translateY(-1px);
        }
        
        .card {
            background-color: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 1.5rem;
            margin-bottom: 1.5rem;
        }
        .dashboard-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 2rem;
            padding-bottom: 1rem;
            border-bottom: 1px solid var(--border-color);
        }
        
        .nav-header {
            background: var(--bg-secondary);
            border-bottom: 1px solid var(--border-color);
            padding: 1rem 0;
            margin-bottom: 1rem;
        }
        .header-right{
            display: flex;
            justify-content: center;
            align-items: center;
        }
        
        .nav-container {
            width: 90%;
            max-width: 1200px;
            margin: 0 auto;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        
        .nav-links {
            display: flex;
            gap: 2rem;
            list-style: none;
        }
        
        .nav-links a {
            color: var(--text-secondary);
            text-decoration: none;
            padding: 0.5rem 1rem;
            border-radius: var(--radius);
            transition: all var(--transition);
        }
        
        .nav-links a:hover,
        .nav-links a.active {
            color: var(--text-primary);
            background: var(--bg-tertiary);
        }
        
        .user-info {
            display: flex;
            align-items: center;
            gap: 1rem;
        }
        
        .user-avatar {
            width: 40px;
            height: 40px;
            background: var(--accent);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            font-weight: 600;
        }
        
        .logout-btn {
            background: var(--bg-tertiary);
            color: var(--text-secondary);
            border: 1px solid var(--border-color);
        }
        
        .logout-btn:hover {
            background: #e74c3c;
            color: white;
        }
        
        .dashboard-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 2rem;
            margin-bottom: 2rem;
        }
        
        .action-card {
            background: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 2rem;
            text-align: center;
            transition: all var(--transition);
            cursor: pointer;
        }
        
        .action-card:hover {
            border-color: var(--accent);
            transform: translateY(-2px);
        }
        
        .action-icon {
            width: 60px;
            height: 60px;
            background: var(--accent);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 1rem;
            font-size: 1.5rem;
            color: white;
        }
        
        .action-card h3 {
            margin-bottom: 0.5rem;
            color: var(--text-primary);
        }
        
        .action-card p {
            color: var(--text-secondary);
            font-size: 0.9rem;
        }
        
        .requests-section {
            margin-top: 2rem;
        }
        
        .request-card {
            background: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 1.5rem;
            margin-bottom: 1rem;
            transition: all var(--transition);
        }
        
        .request-card:hover {
            border-color: var(--accent);
        }
        
        .request-header {
            display: flex;
            justify-content: space-between;
            align-items: flex-start;
            margin-bottom: 1rem;
        }
        
        .patient-info {
            flex: 1;
        }
        
        .request-meta {
            display: flex;
            flex-direction: column;
            align-items: flex-end;
            gap: 0.5rem;
        }
        
        .priority-badge {
            padding: 0.25rem 0.75rem;
            border-radius: 12px;
            font-size: 0.8rem;
            font-weight: 500;
        }
        
        .priority-urgent {
            background: #e74c3c;
            color: white;
        }
        
        .priority-normal {
            background: #f39c12;
            color: white;
        }
        
        .priority-non-urgent {
            background: #27ae60;
            color: white;
        }
        
        .status-badge {
            padding: 0.25rem 0.75rem;
            border-radius: 12px;
            font-size: 0.8rem;
            font-weight: 500;
        }
        
        .status-pending {
            background: #3498db;
            color: white;
        }
        
        .status-completed {
            background: #27ae60;
            color: white;
        }
        
        .no-requests {
            text-align: center;
            padding: 3rem;
            color: var(--text-secondary);
        }
        
        .no-requests-icon {
            font-size: 3rem;
            margin-bottom: 1rem;
        }
    </style>
</head>
<body>
    <nav class="nav-header">
        <div class="nav-container">
            <div class="user-info">
                <div class="user-avatar">
                    ${user.firstName.charAt(0)}${user.lastName.charAt(0)}
                </div>
                <div>
                    <div style="color: var(--text-primary); font-weight: 500;">
                        Dr. ${user.firstName} ${user.lastName}
                    </div>
                    <div style="color: var(--text-secondary); font-size: 0.9rem;">
                        Specialist
                    </div>
                </div>
            </div>
            <div class="header-right">
                <ul class="nav-links">
                    <li><a href="${pageContext.request.contextPath}/specialist/dashboard" class="active">Requests</a></li>
                    <li><a href="${pageContext.request.contextPath}/specialist/profile">Profile</a></li>
                </ul>
                <form method="post" action="${pageContext.request.contextPath}/logout" style="margin-left: 1rem;">
                    <button type="submit" class="btn logout-btn">Logout</button>
                </form>
            </div>
        </div>
    </nav>
    
    <div class="container">
        <div class="requests-section">
            <h2>Expertise Requests</h2>
            <c:choose>
                <c:when test="${empty requests}">
                    <div class="no-requests">
                        <div class="no-requests-icon">📋</div>
                        <h3>No Expertise Requests</h3>
                        <p>You don't have any pending expertise requests at the moment.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="card">
                        <table style="width: 100%; border-collapse: collapse;">
                            <thead>
                                <tr style="border-bottom: 1px solid var(--border-color);">
                                    <th style="padding: 1rem; text-align: left; color: var(--text-secondary);">Patient</th>
                                    <th style="padding: 1rem; text-align: left; color: var(--text-secondary);">Generalist</th>
                                    <th style="padding: 1rem; text-align: left; color: var(--text-secondary);">Question</th>
                                    <th style="padding: 1rem; text-align: left; color: var(--text-secondary);">Priority</th>
                                    <th style="padding: 1rem; text-align: left; color: var(--text-secondary);">Status</th>
                                    <th style="padding: 1rem; text-align: left; color: var(--text-secondary);">Created</th>
                                    <th style="padding: 1rem; text-align: left; color: var(--text-secondary);">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="request" items="${requests}">
                                    <tr style="border-bottom: 1px solid var(--border-color);">
                                        <td style="padding: 1rem;">
                                            ${request.consultation.patient.firstName} ${request.consultation.patient.lastName}
                                        </td>
                                        <td style="padding: 1rem;">
                                            Dr. ${request.consultation.generalist.firstName} ${request.consultation.generalist.lastName}
                                        </td>
                                        <td style="padding: 1rem; max-width: 300px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;" title="${request.question}">
                                            ${request.question}
                                        </td>
                                        <td style="padding: 1rem;">
                                            <span class="priority-badge priority-${request.priority.name().toLowerCase().replace('_', '-')}">
                                                ${request.priority}
                                            </span>
                                        </td>
                                        <td style="padding: 1rem;">
                                            <c:choose>
                                                <c:when test="${request.status == 'PENDING'}">
                                                    <span class="status-badge status-pending">Pending</span>
                                                </c:when>
                                                <c:when test="${request.status == 'COMPLETED'}">
                                                    <span class="status-badge status-completed">Completed</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="status-badge status-pending">${request.status}</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td style="padding: 1rem;">
                                            ${request.createdAt.toLocalDate()}
                                        </td>
                                        <td style="padding: 1rem;">
                                            <c:choose>
                                                <c:when test="${request.status == 'PENDING'}">
                                                    <a href="${pageContext.request.contextPath}/specialist/response?requestId=${request.id}" class="btn" style="font-size: 0.8rem; padding: 0.4rem 0.8rem;">Respond</a>
                                                </c:when>
                                                <c:otherwise>
                                                    <a href="${pageContext.request.contextPath}/specialist/view?id=${request.id}" class="btn" style="font-size: 0.8rem; padding: 0.4rem 0.8rem; background: var(--bg-tertiary); color: var(--text-secondary);">View</a>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>