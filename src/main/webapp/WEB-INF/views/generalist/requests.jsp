<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Expertise Requests - Medical Tele-Expertise</title>
    <style>
        :root {
            --bg-primary: #191919;
            --bg-secondary: #1f1f1f;
            --bg-tertiary: #252525;
            --text-primary: #f5f5f5;
            --text-secondary: #c7c7c7;
            --border-color: #333333;
            --accent: #2f80ed;
            --accent-hover: #3a8bfd;
            --success: #2ecc71;
            --error: #e74c3c;
            --warning: #d1a000;
            --radius: 4px;
            --transition: 0.2s ease-in-out;
        }

        * { box-sizing: border-box; margin: 0; padding: 0; }

        body {
            background: var(--bg-primary);
            color: var(--text-primary);
            font-family: "Inter", system-ui, sans-serif;
            padding: 1rem;
        }

        .container {
            width: 90%;
            margin: 0 auto;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 1.5rem;
            padding-bottom: 1rem;
            border-bottom: 1px solid var(--border-color);
        }

        .header h2 { color: var(--text-primary); }

        .nav-tabs {
            display: flex;
            gap: 0.5rem;
            margin-bottom: 1.5rem;
        }

        .nav-tab {
            background: var(--bg-tertiary);
            color: var(--text-secondary);
            border: none;
            padding: 0.75rem 1.5rem;
            border-radius: var(--radius);
            cursor: pointer;
            font-size: 0.9rem;
            transition: all var(--transition);
        }

        .nav-tab.active {
            background: var(--accent);
            color: white;
        }

        .nav-tab:hover:not(.active) {
            background: #444;
        }

        .nav-tab a {
            text-decoration: none;
            color: inherit;
        }

        .tab-content {
            display: none;
        }

        .tab-content.active {
            display: block;
        }
        .btn {
            background: var(--accent);
            color: white;
            border: none;
            padding: 0.5rem 1rem;
            border-radius: var(--radius);
            cursor: pointer;
            font-size: 0.9rem;
            transition: background var(--transition);
            text-decoration: none;
            display: inline-block;
        }
        .btn:hover { background: var(--accent-hover); }
        .btn-secondary { background: var(--bg-tertiary); color: var(--text-secondary); }
        .btn-secondary:hover { background: #444; }
        .btn-success { background: var(--success); }
        .btn-success:hover { background: #27ae60; }
        .btn-warning { background: var(--warning); }
        .btn-warning:hover { background: #b8860b; }
        .btn-small { padding: 0.25rem 0.5rem; font-size: 0.8rem; }
        
        table {
            width: 100%;
            border-collapse: collapse;
            background: var(--bg-secondary);
            border-radius: var(--radius);
            overflow: hidden;
        }
        
        th, td {
            padding: 1rem;
            text-align: left;
            border-bottom: 1px solid var(--border-color);
        }
        
        th {
            background: var(--bg-tertiary);
            color: var(--text-secondary);
            font-weight: 500;
        }
        
        tr:hover { background: var(--bg-tertiary); }
        
        .status-badge {
            padding: 0.25rem 0.75rem;
            border-radius: 12px;
            font-size: 0.8rem;
            font-weight: 500;
        }
        
        .status-pending {
            background: var(--accent);
            color: white;
        }
        
        .status-completed {
            background: var(--success);
            color: white;
        }
        
        .priority-badge {
            padding: 0.25rem 0.75rem;
            border-radius: 12px;
            font-size: 0.8rem;
            font-weight: 500;
        }
        
        .priority-urgent {
            background: var(--danger);
            color: white;
        }
        
        .priority-normal {
            background: var(--warning);
            color: white;
        }
        
        .priority-non-urgent {
            background: var(--success);
            color: white;
        }
        
        .no-requests {
            text-align: center;
            padding: 3rem;
            color: var(--text-secondary);
        }
        
        .question-cell {
            max-width: 300px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h2>Dr. ${sessionScope.user.firstName} ${sessionScope.user.lastName} - Generalist</h2>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Logout</a>
        </div>
        
        <div class="nav-tabs">
            <button class="nav-tab">
                <a href="${pageContext.request.contextPath}/generalist/patients">Patients</a>
            </button>
            <button class="nav-tab">
                <a href="${pageContext.request.contextPath}/generalist/consultations">Consultations</a>
            </button>
            <button class="nav-tab active">
                <a href="${pageContext.request.contextPath}/generalist/requests">Expertise Requests</a>
            </button>
        </div>
        
        <c:choose>
            <c:when test="${empty requests}">
                <div class="no-requests">
                    <h3>No Expertise Requests</h3>
                    <p>You haven't submitted any expertise requests yet.</p>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>Patient</th>
                            <th>Specialist</th>
                            <th>Question</th>
                            <th>Priority</th>
                            <th>Status</th>
                            <th>Created</th>
                            <th>Time Slot</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="request" items="${requests}">
                            <tr>
                                <td>${request.consultation.patient.firstName} ${request.consultation.patient.lastName}</td>
                                <td>Dr. ${request.specialist.firstName} ${request.specialist.lastName}</td>
                                <td class="question-cell" title="${request.question}">${request.question}</td>
                                <td>
                                    <span class="priority-badge priority-${request.priority.name().toLowerCase().replace('_', '-')}">
                                        ${request.priority}
                                    </span>
                                </td>
                                <td>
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
                                <td>${request.createdAt.toLocalDate()}</td>
                                <td>
                                    <c:if test="${request.timeSlot != null}">
                                        ${request.timeSlot.formattedStartDate}<br>
                                        ${request.timeSlot.formattedStartTime} - ${request.timeSlot.formattedEndTime}
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>