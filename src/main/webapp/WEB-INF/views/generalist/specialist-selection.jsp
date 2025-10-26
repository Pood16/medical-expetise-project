<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Select Specialist - Medical Tele-Expertise</title>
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
            max-width: 900px;
            margin: 0 auto;
        }
        
        .card {
            background: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 2rem;
            margin-bottom: 2rem;
        }
        
        .specialist-card {
            background: var(--bg-tertiary);
            border: 2px solid var(--border-color);
            border-radius: var(--radius);
            padding: 1.5rem;
            margin-bottom: 1rem;
            cursor: pointer;
            transition: all 0.2s;
            text-decoration: none;
            color: inherit;
            display: block;
        }
        
        .specialist-card:hover {
            border-color: var(--accent);
            transform: translateY(-2px);
        }
        
        .specialist-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 0.5rem;
        }
        
        .specialist-name {
            font-size: 1.1rem;
            font-weight: 600;
            color: var(--text-primary);
        }
        
        .specialist-fee {
            color: var(--accent);
            font-weight: 600;
            font-size: 1rem;
        }
        
        .specialist-info {
            color: var(--text-secondary);
            font-size: 0.9rem;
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
        
        .no-specialists {
            text-align: center;
            padding: 3rem;
            color: var(--text-secondary);
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="card">
            <h2>Select Specialist - ${specialty.displayName}</h2>
            <p style="color: var(--text-secondary); margin-bottom: 1.5rem;">
                Patient: <strong>${consultation.patient.firstName} ${consultation.patient.lastName}</strong> | 
                Consultation: ${consultation.reason}
            </p>
            
            <c:choose>
                <c:when test="${empty specialists}">
                    <div class="no-specialists">
                        <h3>No specialists available</h3>
                        <p>No specialists found for ${specialty.displayName} with configured fees.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <c:forEach var="specialist" items="${specialists}">
                        <a href="${pageContext.request.contextPath}/generalist/select-timeslot?consultationId=${consultation.id}&specialistId=${specialist.id}" 
                           class="specialist-card">
                            <div class="specialist-header">
                                <div class="specialist-name">Dr. ${specialist.firstName} ${specialist.lastName}</div>
                                <div class="specialist-fee">${specialist.fee} DH</div>
                            </div>
                            <div class="specialist-info">
                                ${specialty.displayName} • 30 min consultation
                            </div>
                        </a>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
            
            <div style="margin-top: 2rem;">
                <a href="${pageContext.request.contextPath}/generalist/request-expertise?consultationId=${consultation.id}" class="btn btn-secondary">
                    ← Back to Specialties
                </a>
            </div>
        </div>
    </div>
</body>
</html>