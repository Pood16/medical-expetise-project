<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Specialist Profile - Medical Tele-Expertise</title>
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
        
        * { box-sizing: border-box; }
        
        body {
            background-color: var(--bg-primary);
            color: var(--text-primary);
            font-family: "Inter", sans-serif;
            margin: 0;
            padding: 0;
        }
        
        .nav-header {
            background: var(--bg-secondary);
            border-bottom: 1px solid var(--border-color);
            padding: 1rem 0;
            margin-bottom: 2rem;
        }
        
        .nav-container {
            width: 90%;
            max-width: 1200px;
            margin: 0 auto;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        
        .header-right {
            display: flex;
            justify-content: center;
            align-items: center;
        }
        
        .nav-links {
            display: flex;
            gap: 2rem;
            list-style: none;
            margin: 0;
            padding: 0;
        }
        
        .nav-links a {
            color: var(--text-secondary);
            text-decoration: none;
            padding: 0.5rem 1rem;
            border-radius: var(--radius);
            transition: all 0.2s;
        }
        
        .nav-links a:hover, .nav-links a.active {
            color: var(--text-primary);
            background: var(--bg-tertiary);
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
            background: var(--bg-tertiary) !important;
            color: var(--text-secondary) !important;
            border: 1px solid var(--border-color) !important;
        }
        
        .logout-btn:hover {
            background: #e74c3c !important;
            color: white !important;
            transform: translateY(-1px);
        }
        
        .container {
            width: 90%;
            max-width: 1200px;
            margin: 0 auto;
            padding: 2rem 0;
        }
        
        .grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 2rem;
        }
        
        .card {
            background-color: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 1.5rem;
        }
        
        .btn {
            background: var(--accent);
            color: white;
            border: none;
            padding: 0.75rem 1.5rem;
            border-radius: var(--radius);
            cursor: pointer;
            font-weight: 500;
            transition: background 0.2s;
        }

        
        .btn:hover { background: var(--accent-hover); }
        .btn:not(.logout-btn):hover { background: var(--accent-hover); }
        .btn-success { background: var(--success); }
        .btn-danger { background: var(--danger); }
        
        .modal {
            display: none;
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0,0,0,0.8);
            z-index: 1000;
        }
        
        .modal-content {
            background: var(--bg-secondary);
            margin: 5% auto;
            padding: 2rem;
            border-radius: var(--radius);
            width: 90%;
            max-width: 500px;
            border: 1px solid var(--border-color);
        }
        
        .close {
            float: right;
            font-size: 1.5rem;
            cursor: pointer;
            color: var(--text-secondary);
        }
        
        .form-group {
            margin-bottom: 1rem;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 0.5rem;
            color: var(--text-primary);
        }
        
        .form-group input, .form-group select {
            width: 100%;
            padding: 0.75rem;
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            background: var(--bg-tertiary);
            color: var(--text-primary);
        }
        
        .time-slot {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 1rem;
            margin-bottom: 0.5rem;
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            background: var(--bg-tertiary);
        }
        
        .status-available { border-left: 4px solid var(--success); }
        .status-reserved { border-left: 4px solid var(--warning); }
        .status-expired { border-left: 4px solid var(--danger); }
        
        .profile-info {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 1rem;
            margin-bottom: 1rem;
        }
        
        .info-item {
            padding: 1rem;
            background: var(--bg-tertiary);
            border-radius: var(--radius);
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
    </style>
</head>
<body>


<nav class="nav-header">
    <div class="nav-container">
        <div class="user-info">
            <div class="user-avatar">
                ${specialist.firstName.charAt(0)}${specialist.lastName.charAt(0)}
            </div>
            <div>
                <div style="color: var(--text-primary); font-weight: 500;">
                    Dr. ${specialist.firstName} ${specialist.lastName}
                </div>
                <div style="color: var(--text-secondary); font-size: 0.9rem;">
                    Specialist
                </div>
            </div>
        </div>
        <div class="header-right">
            <ul class="nav-links">
                <li><a href="${pageContext.request.contextPath}/specialist/dashboard">Requests</a></li>
                <li><a href="${pageContext.request.contextPath}/specialist/profile" class="active">Profile</a></li>
            </ul>
            <form method="post" action="${pageContext.request.contextPath}/logout" style="margin-left: 1rem;">
                <button type="submit" class="btn logout-btn">Logout</button>
            </form>
        </div>
    </div>
</nav>
    
    <div class="container">
        <h1>Profile & Time Management</h1>
        
        <div class="grid">
            <div class="card">
                <h3>Profile Configuration</h3>
                <div class="profile-info">
                    <div class="info-item">
                        <div class="info-label">Specialty</div>
                        <div class="info-value">${specialist.specialty != null ? specialist.specialty.displayName : 'Not Set'}</div>
                    </div>
                    <div class="info-item">
                        <div class="info-label">Consultation Fee</div>
                        <div class="info-value">${specialist.fee != null ? specialist.fee : 'Not Set'} DH</div>
                    </div>
                    <div class="info-item">
                        <div class="info-label">Duration</div>
                        <div class="info-value">30 minutes</div>
                    </div>
                    <div class="info-item">
                        <div class="info-label">Name</div>
                        <div class="info-value">Dr. ${specialist.firstName} ${specialist.lastName}</div>
                    </div>
                </div>
                <button class="btn" onclick="openModal('profileModal')">Update Profile</button>
            </div>
            
            <div class="card">
                <h3>Time Slots Management</h3>
                <p style="color: var(--text-secondary); margin-bottom: 1rem;">Manage your 30-minute consultation slots</p>
                <button class="btn btn-success" onclick="openModal('timeSlotModal')">Create New Slot</button>
            </div>
        </div>
        
        <div class="card" style="margin-top: 2rem;">
            <h3>Your Time Slots</h3>
            <c:choose>
                <c:when test="${empty timeSlots}">
                    <p style="color: var(--text-secondary); text-align: center; padding: 2rem;">No time slots created yet. Create your first slot above.</p>
                </c:when>
                <c:otherwise>
                    <c:forEach var="slot" items="${timeSlots}">
                        <div class="time-slot status-${slot.status.name().toLowerCase()}">
                            <div>
                                <strong>${slot.formattedStartDate} ${slot.formattedStartTime} - ${slot.formattedEndTime}</strong>
                                <div style="color: var(--text-secondary); font-size: 0.9rem;">
                                    Status: ${slot.status}
                                </div>
                            </div>
                            <div style="color: var(--text-secondary); font-size: 0.9rem;">
                                Created: ${slot.formattedCreatedAtDate}
                            </div>
                        </div>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
    
    <!-- Profile Update Modal -->
    <div id="profileModal" class="modal">
        <div class="modal-content">
            <span class="close" onclick="closeModal('profileModal')">&times;</span>
            <h3>Update Profile</h3>
            <form method="post">
                <input type="hidden" name="action" value="updateProfile">
                <div class="form-group">
                    <label>Specialty</label>
                    <select name="specialty" required>
                        <option value="">Select Specialty</option>
                        <c:forEach var="spec" items="${specialties}">
                            <option value="${spec}" ${specialist.specialty == spec ? 'selected' : ''}>
                                ${spec.displayName}
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <div class="form-group">
                    <label>Consultation Fee (DH)</label>
                    <input type="number" name="fee" step="0.01" min="0" value="${specialist.fee}" required>
                </div>
                <button type="submit" class="btn">Update Profile</button>
            </form>
        </div>
    </div>
    
    <!-- Time Slot Creation Modal -->
    <div id="timeSlotModal" class="modal">
        <div class="modal-content">
            <span class="close" onclick="closeModal('timeSlotModal')">&times;</span>
            <h3>Create Time Slot</h3>
            <form method="post">
                <input type="hidden" name="action" value="createTimeSlot">
                <div class="form-group">
                    <label>Date</label>
                    <input type="date" name="date" required>
                </div>
                <div class="form-group">
                    <label>Start Time</label>
                    <input type="time" name="startTime" required>
                </div>
                <div class="form-group">
                    <label>End Time</label>
                    <input type="time" name="endTime" required>
                </div>
                <button type="submit" class="btn btn-success">Create Slot</button>
            </form>
        </div>
    </div>
    
    <script>
        function openModal(modalId) {
            document.getElementById(modalId).style.display = 'block';
        }
        
        function closeModal(modalId) {
            document.getElementById(modalId).style.display = 'none';
        }
        
        window.onclick = function(event) {
            if (event.target.classList.contains('modal')) {
                event.target.style.display = 'none';
            }
        }
    </script>
</body>
</html>