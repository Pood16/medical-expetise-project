<!-- html -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Expertise Request - Medical Tele-Expertise</title>
    <style>
        :root {
            --bg-primary: #191919;
            --bg-secondary: #111827;
            --bg-tertiary: #0b1220;
            --panel: #0f1726;
            --text-primary: #e6eef8;
            --text-secondary: #9fb0c8;
            --muted: #98a9bf;
            --border: #1f2a38;
            --accent: #2563eb;
            --accent-hover: #3b82f6;
            --success: #10b981;
            --danger: #ef4444;
            --radius: 10px;
            --glass: rgba(255,255,255,0.02);
            --gap: 1rem;
            --max-width: 900px;
        }

        * { box-sizing: border-box; }

        body {
            margin: 0;
            font-family: Inter, system-ui, -apple-system, "Segoe UI", Roboto, "Helvetica Neue", Arial;
            background: linear-gradient(180deg, var(--bg-primary), #071028);
            color: var(--text-primary);
            padding: 2rem;
            -webkit-font-smoothing: antialiased;
        }

        .container {
            max-width: var(--max-width);
            margin: 0 auto;
        }

        .header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 1rem;
            margin-bottom: 1.25rem;
        }

        h2 {
            font-size: 1.25rem;
            font-weight: 600;
            color: var(--text-primary);
            margin: 0;
        }

        .btn {
            display: inline-block;
            padding: 0.55rem 0.9rem;
            border-radius: 8px;
            background: var(--accent);
            color: white;
            text-decoration: none;
            border: none;
            cursor: pointer;
            font-weight: 600;
            transition: background 0.15s ease;
        }
        .btn:hover { background: var(--accent-hover); }
        .btn-secondary {
            background: transparent;
            border: 1px solid var(--border);
            color: var(--muted);
        }

        .card {
            background: linear-gradient(180deg, rgba(255,255,255,0.01), var(--panel));
            border: 1px solid var(--border);
            border-radius: 12px;
            padding: 1.25rem;
            box-shadow: 0 6px 18px rgba(2,6,23,0.6);
        }

        .info-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 1rem;
            margin-bottom: 1rem;
        }

        .info-item { margin-bottom: 0.6rem; }
        .info-label {
            color: var(--muted);
            font-size: 0.82rem;
            margin-bottom: 0.25rem;
        }
        .info-value {
            color: var(--text-primary);
            font-weight: 600;
            font-size: 0.95rem;
        }

        .priority-badge, .status-badge {
            display: inline-block;
            padding: 0.25rem 0.6rem;
            border-radius: 999px;
            font-size: 0.78rem;
            font-weight: 700;
            color: white;
        }
        .priority-urgent { background: var(--danger); }
        .priority-normal { background: #f59e0b; }
        .priority-non-urgent { background: var(--success); }

        .status-pending { background: var(--accent); }
        .status-completed { background: var(--success); }

        .question-section, .response-section {
            margin-top: 1rem;
        }

        .section-title {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 0.6rem;
        }
        .section-title h3 {
            margin: 0;
            font-size: 1rem;
            color: var(--text-primary);
        }

        .question-text, .response-display {
            background: var(--glass);
            padding: 1rem;
            border-radius: 10px;
            border: 1px solid var(--border);
            color: var(--text-primary);
            line-height: 1.45;
            white-space: pre-wrap;
        }

        form .form-row {
            margin-bottom: 0.75rem;
        }

        label.input-label {
            display: block;
            font-size: 0.85rem;
            color: var(--muted);
            margin-bottom: 0.35rem;
        }

        textarea.input, input.input {
            width: 100%;
            min-height: 56px;
            resize: vertical;
            padding: 0.65rem;
            border-radius: 8px;
            border: 1px solid var(--border);
            background: rgba(255,255,255,0.01);
            color: var(--text-primary);
            font-size: 0.95rem;
            outline: none;
        }

        textarea.input { min-height: 120px; }

        .form-actions {
            display: flex;
            gap: 0.5rem;
            margin-top: 0.5rem;
        }

        .meta {
            color: var(--muted);
            font-size: 0.82rem;
        }

        @media (max-width: 720px) {
            .info-grid { grid-template-columns: 1fr; }
            .header { flex-direction: column; align-items: flex-start; gap: 0.5rem; }
        }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h2>Expertise Request Details</h2>
        <div>
            <a href="${pageContext.request.contextPath}/specialist/dashboard" class="btn btn-secondary">Back to Dashboard</a>
        </div>
    </div>

    <div class="card">
        <div class="info-grid">
            <div>
                <div class="info-item">
                    <div class="info-label">Patient</div>
                    <div class="info-value">${targetRequest.consultation.patient.firstName} ${targetRequest.consultation.patient.lastName}</div>
                </div>

                <div class="info-item">
                    <div class="info-label">Generalist</div>
                    <div class="info-value">Dr. ${targetRequest.consultation.generalist.firstName} ${targetRequest.consultation.generalist.lastName}</div>
                </div>

                <div class="info-item">
                    <div class="info-label">Priority</div>
                    <div>
                        <span class="priority-badge priority-${targetRequest.priority.name().toLowerCase().replace('_', '-')}">
                            ${targetRequest.priority}
                        </span>
                    </div>
                </div>
            </div>

            <div>
                <div class="info-item">
                    <div class="info-label">Status</div>
                    <div>
                        <c:choose>
                            <c:when test="${targetRequest.status == 'PENDING'}">
                                <span class="status-badge status-pending">Pending</span>
                            </c:when>
                            <c:when test="${targetRequest.status == 'COMPLETED'}">
                                <span class="status-badge status-completed">Completed</span>
                            </c:when>
                            <c:otherwise>
                                <span class="status-badge status-pending">${targetRequest.status}</span>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>

                <div class="info-item">
                    <div class="info-label">Created Date</div>
                    <div class="info-value">${targetRequest.createdAt.toLocalDate()}</div>
                </div>

                <c:if test="${targetRequest.timeSlot != null}">
                    <div class="info-item">
                        <div class="info-label">Scheduled Time</div>
                        <div class="info-value">
                                ${targetRequest.timeSlot.formattedStartDate}<br>
                                ${targetRequest.timeSlot.formattedStartTime} - ${targetRequest.timeSlot.formattedEndTime}
                        </div>
                    </div>
                </c:if>
            </div>
        </div>

        <div class="question-section">
            <div class="section-title">
                <h3>Question</h3>
                <div class="meta">Asked on ${targetRequest.createdAt.toLocalDate()}</div>
            </div>
            <div class="question-text">${targetRequest.question}</div>
        </div>

        <div class="response-section">
            <div class="section-title">
                <h3>Response</h3>
                <div class="meta">
                    <c:choose>
                        <c:when test="${targetRequest.response != null}">
                            Responded on ${targetRequest.response.createdAt.toLocalDate()}
                        </c:when>
                        <c:otherwise>
                            No response yet
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

            <c:choose>
                <c:when test="${targetRequest.response == null}">
                    <form method="post" action="${pageContext.request.contextPath}/specialist/response">
                        <input type="hidden" name="requestId" value="${targetRequest.id}" />

                        <div class="form-row">
                            <label class="input-label" for="specialistOpinion">Specialist Opinion <span style="color:var(--danger)">*</span></label>
                            <textarea id="specialistOpinion" name="specialistOpinion" class="input" rows="8" required placeholder="Enter your detailed opinion for the generalist..."></textarea>
                        </div>

                        <div class="form-row">
                            <label class="input-label" for="specialistRecommendations">Specialist Recommendations (optional)</label>
                            <textarea id="specialistRecommendations" name="specialistRecommendations" class="input" rows="5" placeholder="Provide examinations, referrals or follow-up guidance if any..."></textarea>
                        </div>

                        <div class="form-actions">
                            <button type="submit" class="btn">Submit Response</button>
                            <a href="${pageContext.request.contextPath}/specialist/dashboard" class="btn btn-secondary">Cancel</a>
                        </div>
                    </form>
                </c:when>

                <c:otherwise>
                    <div style="display:flex; gap:1rem; flex-direction:column;">
                        <div>
                            <div class="info-label">Specialist Opinion</div>
                            <div class="response-display">${targetRequest.response.specialistOpinion}</div>
                        </div>

                        <div>
                            <div class="info-label" style="margin-top:0.5rem;">Specialist Recommendations</div>
                            <div class="response-display">${targetRequest.response.specialistRecommendations}</div>
                        </div>

                        <div class="meta" style="margin-top:0.6rem;">
                            Last updated: ${targetRequest.response.updatedAt.toLocalDate()} &nbsp;&middot;&nbsp; Created: ${targetRequest.response.createdAt.toLocalDate()}
                        </div>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>
</body>
</html>
