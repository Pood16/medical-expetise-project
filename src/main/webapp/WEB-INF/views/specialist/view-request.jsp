<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Expertise Request - Medical Tele-Expertise</title>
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
            --success: #27ae60;
            --warning: #f39c12;
            --danger: #e74c3c;
            --radius: 8px;
        }
        
        * { box-sizing: border-box; margin: 0; padding: 0; }
        
        body {
            background: var(--bg-primary);
            color: var(--text-primary);
            font-family: "Inter", system-ui, sans-serif;
            padding: 2rem;
        }
        
        .container {
            max-width: 800px;
            margin: 0 auto;
        }
        
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 2rem;
            padding-bottom: 1rem;
            border-bottom: 1px solid var(--border-color);
        }
        
        .btn {
            background: var(--accent);
            color: white;
            border: none;
            padding: 0.75rem 1.5rem;
            border-radius: var(--radius);
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
            transition: background 0.2s;
        }
        
        .btn:hover { background: var(--accent-hover); }
        .btn-secondary { background: var(--bg-tertiary); color: var(--text-secondary); }
        
        .card {
            background: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 2rem;
            margin-bottom: 1.5rem;
        }
        
        .info-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 2rem;
            margin-bottom: 2rem;
        }
        
        .info-item {
            margin-bottom: 1rem;
        }
        
        .info-label {
            color: var(--text-secondary);
            font-size: 0.9rem;
            margin-bottom: 0.25rem;
        }
        
        .info-value {
            color: var(--text-primary);
            font-weight: 500;
        }
        
        .priority-badge {
            padding: 0.25rem 0.75rem;
            border-radius: 12px;
            font-size: 0.8rem;
            font-weight: 500;
        }
        
        .priority-urgent { background: var(--danger); color: white; }
        .priority-normal { background: var(--warning); color: white; }
        .priority-non-urgent { background: var(--success); color: white; }
        
        .status-badge {
            padding: 0.25rem 0.75rem;
            border-radius: 12px;
            font-size: 0.8rem;
            font-weight: 500;
        }
        
        .status-pending { background: var(--accent); color: white; }
        .status-completed { background: var(--success); color: white; }
        
        .question-section {
            margin-bottom: 2rem;
        }
        
        .question-text {
            background: var(--bg-tertiary);
            padding: 1.5rem;
            border-radius: var(--radius);
            border-left: 4px solid var(--accent);
        }
        
        .response-section {
            background: var(--bg-tertiary);
            padding: 1.5rem;
            border-radius: var(--radius);
            border-left: 4px solid var(--success);
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h2>Expertise Request Details</h2>
            <a href="${pageContext.request.contextPath}/specialist/dashboard" class="btn btn-secondary">Back to Dashboard</a>
        </div>
        
        <div class="card">
            <div class="info-grid">
                <div>
                    <div class="info-item">
                        <div class="info-label">Patient</div>
                        <div class="info-value">${expertiseRequest.consultation.patient.firstName} ${expertiseRequest.consultation.patient.lastName}</div>
                    </div>
                    <div class="info-item">
                        <div class="info-label">Generalist</div>
                        <div class="info-value">Dr. ${expertiseRequest.consultation.generalist.firstName} ${expertiseRequest.consultation.generalist.lastName}</div>
                    </div>
                    <div class="info-item">
                        <div class="info-label">Priority</div>
                        <div class="info-value">
                            <span class="priority-badge priority-${expertiseRequest.priority.name().toLowerCase().replace('_', '-')}">
                                ${expertiseRequest.priority}
                            </span>
                        </div>
                    </div>
                </div>
                <div>
                    <div class="info-item">
                        <div class="info-label">Status</div>
                        <div class="info-value">
                            <c:choose>
                                <c:when test="${expertiseRequest.status == 'PENDING'}">
                                    <span class="status-badge status-pending">Pending</span>
                                </c:when>
                                <c:when test="${expertiseRequest.status == 'COMPLETED'}">
                                    <span class="status-badge status-completed">Completed</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="status-badge status-pending">${expertiseRequest.status}</span>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                    <div class="info-item">
                        <div class="info-label">Created Date</div>
                        <div class="info-value">${expertiseRequest.createdAt.toLocalDate()}</div>
                    </div>
                    <c:if test="${expertiseRequest.timeSlot != null}">
                        <div class="info-item">
                            <div class="info-label">Scheduled Time</div>
                            <div class="info-value">
                                ${expertiseRequest.timeSlot.formattedStartDate}<br>
                                ${expertiseRequest.timeSlot.formattedStartTime} - ${expertiseRequest.timeSlot.formattedEndTime}
                            </div>
                        </div>
                    </c:if>
                </div>
            </div>
            
            <div class="question-section">
                <h3>Question</h3>
                <div class="question-text">
                    ${expertiseRequest.question}
                </div>
            </div>
            
            <c:if test="${expertiseRequest.response != null}">
                <div class="response-section">
                    <h3>Response</h3>
                    <p><strong>Response:</strong> ${expertiseRequest.response.specialistOpinion}</p>
                    <c:if test="${not empty expertiseRequest.response.specialistRecommendations}">
                        <p><strong>Recommendations:</strong> ${expertiseRequest.response.specialistRecommendations}</p>
                    </c:if>
<%--                    <p><strong>Responded on:</strong> ${expertiseRequest.response.createdAt}</p>--%>
                </div>
            </c:if>
        </div>
    </div>
</body>
</html>