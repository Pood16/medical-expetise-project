<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nurse Dashboard</title>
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
        
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 1.5rem;
            padding-bottom: 1rem;
            border-bottom: 1px solid var(--border-color);
        }
        
        .header h2 { color: var(--text-primary); }
        
        .header-actions {
            display: flex;
            gap: 0.5rem;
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
        
        .alert-error {
            background: #3d2222;
            color: var(--error);
            border-color: var(--error);
        }
        
        .empty-state {
            text-align: center;
            padding: 3rem;
            color: var(--text-secondary);
        }
        
        .empty-state h3 {
            margin-bottom: 1rem;
            color: var(--text-primary);
        }
        
        table {
            width: 80%;
            border-collapse: collapse;
            background: var(--bg-secondary);
            border-radius: var(--radius);
            overflow: hidden;
            margin: 0 auto;
        }
        
        th, td {
            padding: 1rem;
            text-align: left;
            border-bottom: 1px solid var(--border-color);
        }
        
        th {
            background: var(--bg-tertiary);
            color: var(--text-secondary);
            font-weight: 500;
        }
        
        tr:hover { background: var(--bg-tertiary); }
        
        .status-badge {
            padding: 0.25rem 0.5rem;
            border-radius: 4px;
            font-size: 0.8rem;
            font-weight: 500;
        }
        
        .status-waiting {
            background: rgba(209, 160, 0, 0.2);
            color: var(--warning);
        }
        
        .status-in-consultation {
            background: rgba(47, 128, 237, 0.2);
            color: var(--accent);
        }
        
        .status-completed {
            background: rgba(46, 204, 113, 0.2);
            color: var(--success);
        }
        
        .status-not-in-queue {
            background: rgba(231, 76, 60, 0.2);
            color: var(--error);
        }
        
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
            max-width: 600px;
            max-height: 80vh;
            overflow-y: auto;
        }
        
        .modal-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 1.5rem;
            padding-bottom: 1rem;
            border-bottom: 1px solid var(--border-color);
        }
        
        .close {
            background: none;
            border: none;
            color: var(--text-secondary);
            font-size: 1.5rem;
            cursor: pointer;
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
        
        .form-group input, .form-group select {
            width: 100%;
            padding: 0.8rem;
            background: var(--bg-tertiary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            color: var(--text-primary);
        }
        
        .form-group input:focus, .form-group select:focus {
            border-color: var(--accent);
            outline: none;
        }
        
        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 1rem;
        }
        
        .patient-info {
            display: grid;
            grid-template-columns: 1fr 1fr;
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
        
        .modal-actions {
            display: flex;
            justify-content: flex-end;
            gap: 0.5rem;
            margin-top: 1.5rem;
        }
    </style>
</head>
<body>
    <c:if test="${not empty sessionScope.success}">
        <div class="alert alert-success" id="successAlert">
            ${sessionScope.success}
        </div>
        <c:remove var="success" scope="session" />
    </c:if>
    
    <c:if test="${not empty sessionScope.error}">
        <div class="alert alert-error" id="errorAlert">
            ${sessionScope.error}
        </div>
        <c:remove var="error" scope="session" />
    </c:if>
    
    <div class="header">
        <h2>${sessionScope.user.firstName} ${sessionScope.user.lastName} - ${sessionScope.userRole}</h2>
        <div class="header-actions">
            <button class="btn" onclick="openSearchModal()">Search Patient</button>
            <c:if test="${not empty patients}">
                <button class="btn btn-success" onclick="openCreatePatientModal()">Add New Patient</button>
            </c:if>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Logout</a>
        </div>
    </div>
    
    <c:choose>
        <c:when test="${empty patients}">
            <div class="empty-state">
                <h3>No Patients Registered</h3>
                <p>Start by registering your first patient</p>
                <button class="btn btn-success" onclick="openCreatePatientModal()" style="margin-top: 1rem;">Create Patient</button>
            </div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Name</th>
                        <th>SSN</th>
                        <th>Age</th>
                        <th>Registered At</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="patient" items="${patients}">
                        <tr>
                            <td>#${patient.id}</td>
                            <td>${patient.firstName} ${patient.lastName}</td>
                            <td>${patient.socialSecurityNumber}</td>
                            <td>${patient.age}</td>
                            <td>${patient.registeredAt}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${patient.queueEntry == null}">
                                        <span class="status-badge status-not-in-queue">Not in Queue</span>
                                    </c:when>
                                    <c:when test="${patient.queueEntry.status == 'WAITING'}">
                                        <span class="status-badge status-waiting">Waiting</span>
                                    </c:when>
                                    <c:when test="${patient.queueEntry.status == 'IN_CONSULTATION'}">
                                        <span class="status-badge status-in-consultation">In Consultation</span>
                                    </c:when>
                                    <c:when test="${patient.queueEntry.status == 'COMPLETED'}">
                                        <span class="status-badge status-completed">Completed</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="status-badge status-not-in-queue">Unknown</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <button class="btn" onclick="openVitalSignsModal('${patient.id}', '${patient.firstName}', '${patient.lastName}', '${patient.socialSecurityNumber}')">Add Vital Signs</button>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <!-- Search Patient Modal -->
    <div id="searchModal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h3>Search Patient</h3>
                <button class="close" onclick="closeModal('searchModal')">&times;</button>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/nurse/patient-search">
                <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                <div class="form-group">
                    <label for="searchSSN">Social Security Number</label>
                    <input type="text" id="searchSSN" name="ssn" required placeholder="Enter patient's SSN">
                </div>
                <div class="modal-actions">
                    <button type="button" class="btn btn-secondary" onclick="closeModal('searchModal')">Cancel</button>
                    <button type="submit" class="btn">Search</button>
                </div>
            </form>
        </div>
    </div>
    
    <!-- Add Vital Signs Modal -->
    <div id="vitalSignsModal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h3>Add Vital Signs</h3>
                <button class="close" onclick="closeModal('vitalSignsModal')">&times;</button>
            </div>
            <div id="patientBasicInfo" class="patient-info" style="margin-bottom: 1.5rem; padding-bottom: 1rem; border-bottom: 1px solid var(--border-color);"></div>
            <form method="post" action="${pageContext.request.contextPath}/nurse/vital-signs">
                <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                <input type="hidden" id="patientId" name="patientId">
                <div class="form-row">
                    <div class="form-group">
                        <label for="temperature">Temperature (°C)</label>
                        <input type="number" id="temperature" name="temperature" step="0.1" required>
                    </div>
                    <div class="form-group">
                        <label for="bloodPressure">Blood Pressure</label>
                        <input type="text" id="bloodPressure" name="bloodPressure" required placeholder="120/80">
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="heartRate">Heart Rate (bpm)</label>
                        <input type="number" id="heartRate" name="heartRate" required>
                    </div>
                    <div class="form-group">
                        <label for="respiratoryRate">Respiratory Rate</label>
                        <input type="number" id="respiratoryRate" name="respiratoryRate" required>
                    </div>
                </div>
                <div class="modal-actions">
                    <button type="button" class="btn btn-secondary" onclick="closeModal('vitalSignsModal')">Cancel</button>
                    <button type="submit" class="btn">Save Vital Signs</button>
                </div>
            </form>
        </div>
    </div>
    
    <!-- Create Patient Modal -->
    <div id="createPatientModal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h3>Create New Patient</h3>
                <button class="close" onclick="closeModal('createPatientModal')">&times;</button>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/nurse/create-patient">
                <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
                <div class="form-row">
                    <div class="form-group">
                        <label for="firstName">First Name</label>
                        <input type="text" id="firstName" name="firstName" required>
                    </div>
                    <div class="form-group">
                        <label for="lastName">Last Name</label>
                        <input type="text" id="lastName" name="lastName" required>
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="ssn">Social Security Number</label>
                        <input type="text" id="ssn" name="socialSecurityNumber" required>
                    </div>
                    <div class="form-group">
                        <label for="age">Age</label>
                        <input type="number" id="age" name="age" required min="1" max="120">
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="gender">Gender</label>
                        <select id="gender" name="gender" required>
                            <option value="">Select Gender</option>
                            <option value="MALE">Male</option>
                            <option value="FEMALE">Female</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label for="phoneNumber">Phone Number</label>
                        <input type="tel" id="phoneNumber" name="phoneNumber" required>
                    </div>
                </div>
                <div class="form-group">
                    <label for="address">Address</label>
                    <input type="text" id="address" name="address" required>
                </div>
                <div class="form-group">
                    <label for="healthInsurance">Health Insurance</label>
                    <input type="text" id="healthInsurance" name="healthInsurance">
                </div>
                <div class="form-group">
                    <label for="allergies">Allergies</label>
                    <input type="text" id="allergies" name="allergies" placeholder="List any known allergies">
                </div>
                <div class="form-group">
                    <label for="medicalHistory">Medical History</label>
                    <input type="text" id="medicalHistory" name="medicalHistory" placeholder="Brief medical history">
                </div>
                <div class="form-group">
                    <label for="currentTreatment">Current Treatment</label>
                    <input type="text" id="currentTreatment" name="currentTreatment" placeholder="Current medications or treatments">
                </div>
                
                <h4 style="margin: 1.5rem 0 1rem 0; color: var(--text-primary); border-top: 1px solid var(--border-color); padding-top: 1rem;">Vital Signs</h4>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="temperature">Temperature (°C)</label>
                        <input type="number" id="temperature" name="temperature" step="0.1" required>
                    </div>
                    <div class="form-group">
                        <label for="bloodPressure">Blood Pressure</label>
                        <input type="text" id="bloodPressure" name="bloodPressure" required placeholder="120/80">
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="heartRate">Heart Rate (bpm)</label>
                        <input type="number" id="heartRate" name="heartRate" required>
                    </div>
                    <div class="form-group">
                        <label for="respiratoryRate">Respiratory Rate</label>
                        <input type="number" id="respiratoryRate" name="respiratoryRate" required>
                    </div>
                </div>
                
                <div class="modal-actions">
                    <button type="button" class="btn btn-secondary" onclick="closeModal('createPatientModal')">Cancel</button>
                    <button type="submit" class="btn btn-success">Create Patient</button>
                </div>
            </form>
        </div>
    </div>
    
    <script>
        function openSearchModal() {
            document.getElementById('searchModal').style.display = 'block';
        }
        
        function openCreatePatientModal() {
            document.getElementById('createPatientModal').style.display = 'block';
        }

        function openVitalSignsModal(id, firstName, lastName, ssn) {
            document.getElementById('patientBasicInfo').innerHTML = 
                '<div class="info-item"><div class="info-label">Patient</div><div class="info-value">' + firstName + ' ' + lastName + '</div></div>' +
                '<div class="info-item"><div class="info-label">SSN</div><div class="info-value">' + ssn + '</div></div>';
            document.getElementById('patientId').value = id;
            document.getElementById('vitalSignsModal').style.display = 'block';
        }
        
        function closeModal(modalId) {
            document.getElementById(modalId).style.display = 'none';
        }
        
        window.onclick = function(event) {
            if (event.target.classList.contains('modal')) {
                event.target.style.display = 'none';
            }
        }
        
        // Auto-hide session messages after 5 seconds
        setTimeout(function() {
           let successAlert = document.getElementById('successAlert');
           let errorAlert = document.getElementById('errorAlert');
            if (successAlert) successAlert.style.display = 'none';
            if (errorAlert) errorAlert.style.display = 'none';
        }, 5000);
    </script>
</body>
</html>