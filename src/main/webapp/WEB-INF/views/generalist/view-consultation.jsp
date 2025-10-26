<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Consultation</title>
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
        
        .btn {
            background: var(--accent);
            color: white;
            border: none;
            padding: 1rem;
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
        
        .card {
            background: var(--bg-secondary);
            border-radius: var(--radius);
            padding: 1.5rem;
            margin-bottom: 1.5rem;
            border: 1px solid var(--border-color);
        }
        
        .card h3 {
            margin-bottom: 1rem;
            color: var(--text-primary);
        }
        
        .info-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1rem;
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
        
        .status-badge {
            padding: 0.25rem 0.5rem;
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
        
        .procedures-list {
            display: flex;
            flex-direction: column;
            gap: 0.75rem;
        }
        
        .procedure-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 1rem;
            background: var(--bg-tertiary);
            border-radius: var(--radius);
            border: 1px solid var(--border-color);
        }
        
        .procedure-info {
            flex: 1;
        }
        
        .procedure-name {
            color: var(--text-primary);
            font-weight: 500;
            margin-bottom: 0.25rem;
        }
        
        .procedure-date {
            color: var(--text-secondary);
            font-size: 0.9rem;
        }
        
        .procedure-cost {
            color: var(--accent);
            font-weight: 600;
            font-size: 1rem;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h2>Consultation Details</h2>
        <a href="${pageContext.request.contextPath}/generalist/consultations" class="btn btn-secondary">Back to Consultations</a>
    </div>
    
    <div class="card">
        <h3>Patient Information</h3>
        <div class="info-grid">
            <div class="info-item">
                <div class="info-label">Full Name</div>
                <div class="info-value">${consultation.patient.firstName} ${consultation.patient.lastName}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Age</div>
                <div class="info-value">${consultation.patient.age} years</div>
            </div>
            <div class="info-item">
                <div class="info-label">Social Security Number</div>
                <div class="info-value">${consultation.patient.socialSecurityNumber}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Phone</div>
                <div class="info-value">${consultation.patient.phone}</div>
            </div>
        </div>
    </div>
    
    <div class="card">
        <h3>Consultation Information</h3>
        <div class="info-grid">
            <div class="info-item">
                <div class="info-label">Date</div>
                <div class="info-value">${consultation.consultationDate.toLocalDate()} at ${consultation.consultationDate.toLocalTime().toString().substring(0, 5)}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Status</div>
                <div class="info-value">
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
                </div>
            </div>
            <div class="info-item">
                <div class="info-label">Reason</div>
                <div class="info-value">${consultation.reason}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Total Cost</div>
                <div class="info-value">${consultation.totalCost} DH</div>
            </div>
        </div>
        
        <div class="info-item">
            <div class="info-label">Observations</div>
            <div class="info-value">${consultation.observations}</div>
        </div>
        
        <c:if test="${not empty consultation.diagnostic}">
            <div class="info-item">
                <div class="info-label">Diagnostic</div>
                <div class="info-value">${consultation.diagnostic}</div>
            </div>
        </c:if>
        
        <c:if test="${not empty consultation.treatment}">
            <div class="info-item">
                <div class="info-label">Treatment</div>
                <div class="info-value">${consultation.treatment}</div>
            </div>
        </c:if>
    </div>
    
    <c:if test="${not empty consultation.technicalProcedures}">
        <div class="card">
            <h3>Technical Procedures</h3>
            <div class="procedures-list">
                <c:forEach var="procedure" items="${consultation.technicalProcedures}">
                    <div class="procedure-item">
                        <div class="procedure-info">
                            <div class="procedure-name">${procedure.procedureType.displayName}</div>
                            <div class="procedure-date">Performed: ${procedure.performedAt.toLocalDate()} at ${procedure.performedAt.toLocalTime().toString().substring(0, 5)}</div>
                        </div>
                        <div class="procedure-cost">${procedure.cost} DH</div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </c:if>
</div>
</body>
</html>