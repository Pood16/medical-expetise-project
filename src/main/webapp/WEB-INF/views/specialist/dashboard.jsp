<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Specialist Dashboard - Medical Tele-Expertise</title>
    <style>
        /* Notion Dark Theme */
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
            --transition: 0.2s ease-in-out;
            --font-sans: "Inter", "Segoe UI", system-ui, sans-serif;
        }
        
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }
        
        html, body {
            height: 100%;
            background-color: var(--bg-primary);
            color: var(--text-primary);
            font-family: var(--font-sans);
            line-height: 1.6;
            font-size: 16px;
            -webkit-font-smoothing: antialiased;
        }
        
        .container {
            width: 90%;
            max-width: 1200px;
            margin: 0 auto;
            padding: 2rem 0;
        }
        
        h1, h2, h3 {
            font-weight: 600;
            color: var(--text-primary);
            margin-bottom: 0.6em;
        }
        
        p {
            color: var(--text-secondary);
            margin-bottom: 1em;
        }
        
        button, .btn {
            background: var(--accent);
            color: #fff;
            border: none;
            padding: 0.6rem 1.2rem;
            border-radius: var(--radius);
            cursor: pointer;
            font-weight: 500;
            transition: background var(--transition), transform var(--transition);
        }
        
        button:hover, .btn:hover {
            background: var(--accent-hover);
            transform: translateY(-1px);
        }
        
        .card {
            background-color: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 1.5rem;
            margin-bottom: 1.5rem;
        }
        .dashboard-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 2rem;
            padding-bottom: 1rem;
            border-bottom: 1px solid var(--border-color);
        }
        
        .user-info {
            display: flex;
            align-items: center;
            gap: 1rem;
        }
        
        .user-avatar {
            width: 40px;
            height: 40px;
            background: var(--accent);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            font-weight: 600;
        }
        
        .logout-btn {
            background: var(--bg-tertiary);
            color: var(--text-secondary);
            border: 1px solid var(--border-color);
        }
        
        .logout-btn:hover {
            background: #e74c3c;
            color: white;
        }
        
        .dashboard-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 2rem;
            margin-bottom: 2rem;
        }
        
        .action-card {
            background: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 2rem;
            text-align: center;
            transition: all var(--transition);
            cursor: pointer;
        }
        
        .action-card:hover {
            border-color: var(--accent);
            transform: translateY(-2px);
        }
        
        .action-icon {
            width: 60px;
            height: 60px;
            background: var(--accent);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 1rem;
            font-size: 1.5rem;
            color: white;
        }
        
        .action-card h3 {
            margin-bottom: 0.5rem;
            color: var(--text-primary);
        }
        
        .action-card p {
            color: var(--text-secondary);
            font-size: 0.9rem;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="dashboard-header">
            <div>
                <h1>Specialist Dashboard</h1>
                <p>Expertise requests and schedule management</p>
            </div>
            
            <div class="user-info">
                <div class="user-avatar">
                    ${user.firstName.charAt(0)}${user.lastName.charAt(0)}
                </div>
                <div>
                    <div style="color: var(--text-primary); font-weight: 500;">
                        Dr. ${user.firstName} ${user.lastName}
                    </div>
                    <div style="color: var(--text-secondary); font-size: 0.9rem;">
                        Specialist
                    </div>
                </div>
                <form method="post" action="${pageContext.request.contextPath}/logout" style="margin-left: 1rem;">
                    <button type="submit" class="btn logout-btn">Logout</button>
                </form>
            </div>
        </div>
        
        <div class="dashboard-grid">
            <div class="action-card" onclick="location.href='${pageContext.request.contextPath}/specialist/profile'">
                <div class="action-icon">⚙️</div>
                <h3>Configure Profile</h3>
                <p>Set your consultation fee, specialty, and 30-minute consultation duration.</p>
            </div>
            
            <div class="action-card" onclick="location.href='${pageContext.request.contextPath}/specialist/time-slots'">
                <div class="action-icon">📅</div>
                <h3>Manage Time Slots</h3>
                <p>View and manage your 30-minute availability slots. System auto-updates past slots.</p>
            </div>
            
            <div class="action-card" onclick="location.href='${pageContext.request.contextPath}/specialist/expertise-requests'">
                <div class="action-icon">📨</div>
                <h3>Expertise Requests</h3>
                <p>View received requests filtered by status (PENDING/COMPLETED) and priority.</p>
            </div>
            
            <div class="action-card" onclick="location.href='${pageContext.request.contextPath}/specialist/respond-expertise'">
                <div class="action-icon">✍️</div>
                <h3>Respond to Expertise</h3>
                <p>Provide medical opinions and recommendations. Mark requests as completed.</p>
            </div>
        </div>
        
        <div class="card">
            <h3>Time Slot Schedule</h3>
            <p>Your predefined 30-minute consultation slots:</p>
            <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(150px, 1fr)); gap: 1rem; margin-top: 1rem;">
                <div style="color: var(--text-secondary); font-size: 0.9rem;">
                    <div>09:00–09:30 ✓ Available</div>
                    <div>09:30–10:00 ✓ Available</div>
                    <div>10:00–10:30 ✓ Available</div>
                </div>
                <div style="color: var(--text-secondary); font-size: 0.9rem;">
                    <div>10:30–11:00 ✗ Unavailable</div>
                    <div>11:00–11:30 ✓ Available</div>
                    <div>11:30–12:00 ✓ Available</div>
                </div>
            </div>
            <p style="margin-top: 1rem; font-size: 0.9rem;">
                <strong>Auto-updates:</strong> Reserved slots become unavailable, past slots are archived, cancellations become available again.
            </p>
        </div>
    </div>
</body>
</html>