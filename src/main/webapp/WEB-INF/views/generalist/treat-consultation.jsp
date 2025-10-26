<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Treat Consultation</title>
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
            padding: 0.75rem 1.5rem;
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
        
        .form-group {
            margin-bottom: 1.5rem;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 0.5rem;
            color: var(--text-primary);
            font-weight: 500;
        }
        
        .form-group input, .form-group textarea {
            width: 100%;
            padding: 0.8rem;
            background: var(--bg-tertiary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            color: var(--text-primary);
        }
        
        .form-group input:focus, .form-group textarea:focus {
            border-color: var(--accent);
            outline: none;
        }
        
        .form-group textarea {
            min-height: 120px;
            resize: vertical;
        }
        
        .form-actions {
            display: flex;
            justify-content: flex-end;
            gap: 0.5rem;
            margin-top: 2rem;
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
        
        .procedures-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 0.75rem;
            margin-top: 0.5rem;
        }
        
        .procedure-item {
            display: flex;
            align-items: center;
            padding: 0.75rem;
            background: var(--bg-tertiary);
            border-radius: var(--radius);
            border: 1px solid var(--border-color);
        }
        
        .procedure-item input[type="checkbox"] {
            margin-right: 0.75rem;
            width: auto;
        }
        
        .procedure-label {
            display: flex;
            justify-content: space-between;
            align-items: center;
            width: 100%;
            margin: 0;
            cursor: pointer;
        }
        
        .procedure-cost {
            color: var(--accent);
            font-weight: 600;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h2>Complete Consultation</h2>
        <a href="${pageContext.request.contextPath}/generalist/consultations" class="btn btn-secondary">Back to Consultations</a>
    </div>
    
    <div class="card">
        <h3>Patient & Consultation Info</h3>
        <div class="info-grid">
            <div class="info-item">
                <div class="info-label">Patient</div>
                <div class="info-value">${consultation.patient.firstName} ${consultation.patient.lastName}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Date</div>
                <div class="info-value">${consultation.consultationDate.toLocalDate()}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Reason</div>
                <div class="info-value">${consultation.reason}</div>
            </div>
        </div>
        
        <div class="info-item">
            <div class="info-label">Current Observations</div>
            <div class="info-value">${consultation.observations}</div>
        </div>
    </div>
    
    <div class="card">
        <h3>Complete Treatment</h3>
        <form method="post" action="${pageContext.request.contextPath}/generalist/consultation/treat">
            <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
            <input type="hidden" name="consultationId" value="${consultation.id}">
            
            <div class="form-group">
                <label for="diagnostic">Diagnostic *</label>
                <textarea id="diagnostic" name="diagnostic" required 
                          placeholder="Enter your diagnostic based on examination and observations..."></textarea>
            </div>
            
            <div class="form-group">
                <label for="treatment">Treatment Plan *</label>
                <textarea id="treatment" name="treatment" required 
                          placeholder="Describe the treatment plan, medications, follow-up instructions..."></textarea>
            </div>
            
            <div class="form-group">
                <label>Technical Procedures</label>
                <div class="procedures-grid">
                    <c:forEach var="procedureType" items="${procedureTypes}">
                        <div class="procedure-item">
                            <input type="checkbox" id="proc_${procedureType}" name="procedures" value="${procedureType}">
                            <label for="proc_${procedureType}" class="procedure-label">
                                ${procedureType.displayName}
                                <span class="procedure-cost">${procedureType.defaultCost} DH</span>
                            </label>
                        </div>
                    </c:forEach>
                </div>
            </div>
            
            <div class="form-actions">
                <a href="${pageContext.request.contextPath}/generalist/consultations" class="btn btn-secondary">Cancel</a>
                <button type="submit" class="btn btn-success">Complete Consultation</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>