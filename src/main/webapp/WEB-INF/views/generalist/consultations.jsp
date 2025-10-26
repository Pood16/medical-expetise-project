<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Generalist Consultations list</title>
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

        .alert {
            padding: 1rem;
            border-radius: var(--radius);
            margin-bottom: 1rem;
            border: 1px solid;
        }

        .alert-success {
            background: #263d2b;
            color: var(--success);
            border-color: var(--success);
        }

        .alert-error {
            background: #3d2222;
            color: var(--error);
            border-color: var(--error);
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: var(--bg-secondary);
            border-radius: var(--radius);
            overflow: hidden;

        }

        th, td {
            padding: 1rem;
            text-align: center;
            border-bottom: 1px solid var(--border-color);
        }

        th {
            background: var(--bg-tertiary);
            color: var(--text-secondary);
            font-weight: 500;
        }

        tr:hover { background: var(--bg-tertiary); }

        .status-badge {
            padding: 0.5rem 2rem;
            border-radius: 4px;
            font-size: 0.8rem;
            font-weight: 500;
        }

        .status-pending {
            background: rgba(209, 160, 0, 0.2);
            color: var(--warning);
        }

        .status-completed {
            background: rgba(46, 204, 113, 0.2);
            color: var(--success);
        }

        .status-pending-opinion {
            background: rgba(47, 128, 237, 0.2);
            color: var(--accent);
        }

        .empty-state {
            text-align: center;
            padding: 3rem;
            color: var(--text-secondary);
        }

        .empty-state h3 {
            margin-bottom: 1rem;
            color: var(--text-primary);
        }

        .actions {
            display: flex;
            gap: 0.5rem;
        }
    </style>
</head>
<body>
<div class="container">
<c:if test="${not empty sessionScope.success}">
    <div class="alert alert-success" id="successAlert">
            ${sessionScope.success}
    </div>
    <c:remove var="success" scope="session" />
</c:if>

<c:if test="${not empty sessionScope.error}">
    <div class="alert alert-error" id="errorAlert">
            ${sessionScope.error}
    </div>
    <c:remove var="error" scope="session" />
</c:if>

<div class="header">
    <h2>Dr. ${sessionScope.user.firstName} ${sessionScope.user.lastName} - Generalist</h2>
    <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Logout</a>
</div>

<div class="nav-tabs">
    <div class="nav-tabs">
        <button class="nav-tab">
            <a href="${pageContext.request.contextPath}/generalist/patients">Patients</a>
        </button>
        <button class="nav-tab active">
            <a href="${pageContext.request.contextPath}/generalist/consultations">Consultations</a>
        </button>
        <button class="nav-tab">
            <a href="${pageContext.request.contextPath}/generalist/requests">Expertise Requests</a>
        </button>
    </div>
</div>

<%--   Consultations  --%>
<div id="consultations" class="tab-content active">
    <h3 style="margin-bottom: 1rem;">My Consultations</h3>
    <c:choose>
        <c:when test="${empty consultations}">
            <div class="empty-state">
                <h3>No Consultations</h3>
                <p>Start your first consultation from the Patients tab</p>
            </div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Patient</th>
                    <th>Date</th>
                    <th>Status</th>
                    <th>Total Cost</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="consultation" items="${consultations}">
                    <tr>
                        <td>${consultation.patient.firstName} ${consultation.patient.lastName}</td>
                        <td>${consultation.consultationDate.toLocalDate()} / ${consultation.consultationDate.toLocalTime().toString().substring(0, 5)}</td>
                        <td>
                            <c:choose>
                                <c:when test="${consultation.status == 'PENDING'}">
                                    <span class="status-badge status-pending">Pending</span>
                                </c:when>
                                <c:when test="${consultation.status == 'AWAITING_SPECIALIST_APPROVE'}">
                                    <span class="status-badge status-pending-opinion">Awaiting Approval</span>
                                </c:when>
                                <c:when test="${consultation.status == 'SPECIALIST_IN_PROGRESS'}">
                                    <span class="status-badge status-pending-opinion">In Progress</span>
                                </c:when>
                                <c:when test="${consultation.status == 'COMPLETED'}">
                                    <span class="status-badge status-completed">Completed</span>
                                </c:when>
                                <c:when test="${consultation.status == 'TERMINATED'}">
                                    <span class="status-badge status-completed">Terminated</span>
                                </c:when>
                                <c:when test="${consultation.status == 'CANCELLED'}">
                                    <span class="status-badge status-error">Cancelled</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="status-badge status-pending">${consultation.status}</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>${consultation.totalCost} DH</td>
                        <td>
                            <div class="actions">
                                <a href="${pageContext.request.contextPath}/generalist/consultation/view?id=${consultation.id}"
                                   class="btn btn-secondary btn-small">View</a>
                                <c:if test="${consultation.status == 'PENDING'}">
                                    <a href="${pageContext.request.contextPath}/generalist/consultation/treat?id=${consultation.id}"
                                       class="btn btn-success btn-small">Treat</a>
                                    <a href="${pageContext.request.contextPath}/generalist/request-expertise?consultationId=${consultation.id}"
                                       class="btn btn-warning btn-small">Request Specialist Opinion</a>
                                </c:if>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>

</div>
</body>
</html>