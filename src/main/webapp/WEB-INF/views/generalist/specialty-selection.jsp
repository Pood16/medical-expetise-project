<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Select Specialty - Medical Tele-Expertise</title>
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
            max-width: 800px;
            margin: 0 auto;
        }
        
        .card {
            background: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 2rem;
            margin-bottom: 2rem;
        }
        
        .specialty-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 1rem;
            margin-top: 1.5rem;
        }
        
        .specialty-card {
            background: var(--bg-tertiary);
            border: 2px solid var(--border-color);
            border-radius: var(--radius);
            padding: 1.5rem;
            cursor: pointer;
            transition: all 0.2s;
            text-decoration: none;
            color: inherit;
        }
        
        .specialty-card:hover {
            border-color: var(--accent);
            transform: translateY(-2px);
        }
        
        .specialty-name {
            font-size: 1.1rem;
            font-weight: 600;
            margin-bottom: 0.5rem;
            color: var(--text-primary);
        }
        
        .specialty-desc {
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
    </style>
</head>
<body>
    <div class="container">
        <div class="card">
            <h2>Select Required Specialty</h2>
            <p style="color: var(--text-secondary); margin-bottom: 1rem;">
                Patient: <strong>${consultation.patient.firstName} ${consultation.patient.lastName}</strong> | 
                Consultation: ${consultation.reason}
            </p>
            
            <div class="specialty-grid">
                <c:forEach var="specialty" items="${specialties}">
                    <a href="${pageContext.request.contextPath}/generalist/select-specialist?consultationId=${consultation.id}&specialty=${specialty}" 
                       class="specialty-card">
                        <div class="specialty-name">${specialty.displayName}</div>
                        <div class="specialty-desc">
                            <c:choose>
                                <c:when test="${specialty == 'CARDIOLOGY'}">Heart and cardiovascular system</c:when>
                                <c:when test="${specialty == 'PULMONOLOGY'}">Lungs and respiratory system</c:when>
                                <c:when test="${specialty == 'DERMATOLOGY'}">Skin conditions and diseases</c:when>
                                <c:when test="${specialty == 'NEUROLOGY'}">Brain and nervous system</c:when>
                                <c:when test="${specialty == 'ENDOCRINOLOGY'}">Hormones and metabolism</c:when>
                                <c:when test="${specialty == 'ORTHOPEDICS'}">Bones, joints, and muscles</c:when>
                                <c:when test="${specialty == 'PSYCHIATRY'}">Mental health and behavior</c:when>
                                <c:otherwise>Specialized medical care</c:otherwise>
                            </c:choose>
                        </div>
                    </a>
                </c:forEach>
            </div>
            
            <div style="margin-top: 2rem;">
                <a href="${pageContext.request.contextPath}/generalist/consultation/treat?id=${consultation.id}" class="btn btn-secondary">
                    ← Back to Consultation
                </a>
            </div>
        </div>
    </div>
</body>
</html>