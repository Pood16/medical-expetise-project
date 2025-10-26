<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Select Time Slot - Medical Tele-Expertise</title>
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
        
        .timeslot-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1rem;
            margin-top: 1.5rem;
        }
        
        .timeslot-card {
            background: var(--bg-tertiary);
            border: 2px solid var(--success);
            border-radius: var(--radius);
            padding: 1.5rem;
            cursor: pointer;
            transition: all 0.2s;
            text-decoration: none;
            color: inherit;
            text-align: center;
        }
        
        .timeslot-card:hover {
            border-color: var(--accent);
            transform: translateY(-2px);
        }
        
        .timeslot-date {
            font-size: 0.9rem;
            color: var(--text-secondary);
            margin-bottom: 0.5rem;
        }
        
        .timeslot-time {
            font-size: 1.1rem;
            font-weight: 600;
            color: var(--text-primary);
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
        
        .no-slots {
            text-align: center;
            padding: 3rem;
            color: var(--text-secondary);
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="card">
            <h2>Select Available Time Slot</h2>
            <p style="color: var(--text-secondary); margin-bottom: 1.5rem;">
                Patient: <strong>${consultation.patient.firstName} ${consultation.patient.lastName}</strong> | 
                Consultation: ${consultation.reason}
            </p>
            
            <c:choose>
                <c:when test="${empty availableSlots}">
                    <div class="no-slots">
                        <h3>No available time slots</h3>
                        <p>The selected specialist has no available time slots at the moment.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="timeslot-grid">
                        <c:forEach var="slot" items="${availableSlots}">
                            <a href="${pageContext.request.contextPath}/generalist/expertise-form?consultationId=${consultation.id}&specialistId=${specialistId}&timeSlotId=${slot.id}" 
                               class="timeslot-card">
                                <div class="timeslot-date">${slot.formattedStartDate}</div>
                                <div class="timeslot-time">${slot.formattedStartTime} - ${slot.formattedEndTime}</div>
                            </a>
                        </c:forEach>
                    </div>
                </c:otherwise>
            </c:choose>
            
            <div style="margin-top: 2rem;">
                <a href="javascript:history.back()" class="btn btn-secondary">
                    ← Back to Specialists
                </a>
            </div>
        </div>
    </div>
</body>
</html>