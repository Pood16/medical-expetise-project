<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Vital Signs</title>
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
            --radius: 8px;
            --transition: 0.2s ease-in-out;
        }
        
        * { box-sizing: border-box; margin: 0; padding: 0; }
        
        body {
            background: var(--bg-primary);
            color: var(--text-primary);
            font-family: "Inter", system-ui, sans-serif;
            padding: 1rem;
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
        
        .patient-card {
            background: var(--bg-secondary);
            border-radius: var(--radius);
            padding: 1.5rem;
            margin-bottom: 2rem;
        }
        
        .patient-info {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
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
        
        .vital-signs-form {
            background: var(--bg-secondary);
            border-radius: var(--radius);
            padding: 1.5rem;
        }
        
        .form-group {
            margin-bottom: 1rem;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 0.5rem;
            color: var(--text-primary);
            font-weight: 500;
        }
        
        .form-group input {
            width: 100%;
            padding: 0.8rem;
            background: var(--bg-tertiary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            color: var(--text-primary);
        }
        
        .form-group input:focus {
            border-color: var(--accent);
            outline: none;
        }
        
        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 1rem;
        }
        
        .form-actions {
            display: flex;
            justify-content: flex-end;
            gap: 0.5rem;
            margin-top: 1.5rem;
        }
    </style>
</head>
<body>
    <c:if test="${not empty sessionScope.success}">
        <div class="alert alert-success">
            ${sessionScope.success}
        </div>
        <c:remove var="success" scope="session" />
    </c:if>
    
    <div class="header">
        <h2>Add Vital Signs</h2>
        <a href="${pageContext.request.contextPath}/nurse/dashboard" class="btn btn-secondary">Back to Dashboard</a>
    </div>
    
    <div class="patient-card">
        <h3 style="margin-bottom: 1rem; color: var(--text-primary);">Patient Information</h3>
        <div class="patient-info">
            <div class="info-item">
                <div class="info-label">Full Name</div>
                <div class="info-value">${patient.firstName} ${patient.lastName}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Social Security Number</div>
                <div class="info-value">${patient.socialSecurityNumber}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Age</div>
                <div class="info-value">${patient.age}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Gender</div>
                <div class="info-value">${patient.gender}</div>
            </div>
        </div>
    </div>
    
    <div class="vital-signs-form">
        <h3 style="margin-bottom: 1rem; color: var(--text-primary);">Vital Signs</h3>
        <form method="post" action="${pageContext.request.contextPath}/nurse/vital-signs">
            <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
            <input type="hidden" name="patientId" value="${patient.id}">
            
            <div class="form-row">
                <div class="form-group">
                    <label for="temperature">Temperature (°C)</label>
                    <input type="number" id="temperature" name="temperature" step="0.1" required placeholder="36.5">
                </div>
                <div class="form-group">
                    <label for="bloodPressure">Blood Pressure</label>
                    <input type="text" id="bloodPressure" name="bloodPressure" required placeholder="120/80">
                </div>
            </div>
            
            <div class="form-row">
                <div class="form-group">
                    <label for="heartRate">Heart Rate (bpm)</label>
                    <input type="number" id="heartRate" name="heartRate" required placeholder="72">
                </div>
                <div class="form-group">
                    <label for="respiratoryRate">Respiratory Rate (breaths/min)</label>
                    <input type="number" id="respiratoryRate" name="respiratoryRate" required placeholder="16">
                </div>
            </div>
            
            <div class="form-actions">
                <a href="${pageContext.request.contextPath}/nurse/dashboard" class="btn btn-secondary">Cancel</a>
                <button type="submit" class="btn">Save Vital Signs</button>
            </div>
        </form>
    </div>
</body>
</html>