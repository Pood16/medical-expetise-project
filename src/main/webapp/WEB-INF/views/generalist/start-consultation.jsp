<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Start Consultation</title>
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
        
        .consultation-form {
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
            min-height: 100px;
            resize: vertical;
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
    <div class="header">
        <h2>Start Consultation</h2>
        <a href="${pageContext.request.contextPath}/generalist/dashboard" class="btn btn-secondary">Back to Dashboard</a>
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
            <div class="info-item">
                <div class="info-label">Phone</div>
                <div class="info-value">${patient.phone}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Address</div>
                <div class="info-value">${patient.address}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Health Insurance</div>
                <div class="info-value">${patient.healthInsurance}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Allergies</div>
                <div class="info-value">${patient.allergies}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Medical History</div>
                <div class="info-value">${patient.medicalHistory}</div>
            </div>
            <div class="info-item">
                <div class="info-label">Current Treatment</div>
                <div class="info-value">${patient.currentTreatment}</div>
            </div>
        </div>
        
        <c:if test="${not empty patient.latestVitalSign}">
            <h4 style="margin: 1.5rem 0 1rem 0; color: var(--text-primary);">Latest Vital Signs</h4>
            <div class="patient-info">
                <div class="info-item">
                    <div class="info-label">Blood Pressure</div>
                    <div class="info-value">${patient.latestVitalSign.bloodPressure}</div>
                </div>
                <div class="info-item">
                    <div class="info-label">Heart Rate</div>
                    <div class="info-value">${patient.latestVitalSign.heartRate} bpm</div>
                </div>
                <div class="info-item">
                    <div class="info-label">Temperature</div>
                    <div class="info-value">${patient.latestVitalSign.temperature}°C</div>
                </div>
                <div class="info-item">
                    <div class="info-label">Respiratory Rate</div>
                    <div class="info-value">${patient.latestVitalSign.respiratoryRate}</div>
                </div>
            </div>
        </c:if>
    </div>
    
    <div class="consultation-form">
        <h3 style="margin-bottom: 1rem; color: var(--text-primary);">Consultation Details</h3>
        <form method="post" action="${pageContext.request.contextPath}/generalist/consultation">
            <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
            <input type="hidden" name="patientId" value="${patient.id}">
            
            <div class="form-group">
                <label for="purpose">Purpose of Consultation</label>
                <input type="text" id="purpose" name="purpose" required placeholder="Brief description of consultation purpose">
            </div>
            
            <div class="form-group">
                <label for="observations">Clinical Observations</label>
                <textarea id="observations" name="observations" required placeholder="Enter your clinical observations, symptoms analysis, and examination findings..."></textarea>
            </div>
            
            <div class="form-actions">
                <a href="${pageContext.request.contextPath}/generalist/dashboard" class="btn btn-secondary">Cancel</a>
                <button type="submit" class="btn btn-success">Start Consultation</button>
            </div>
        </form>
    </div>
</body>
</html>