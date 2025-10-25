<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medical Tele-Expertise - Login</title>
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
        
        input {
            background-color: var(--bg-tertiary);
            color: var(--text-primary);
            border: 1px solid var(--border-color);
            border-radius: var(--radius);
            padding: 0.6rem 0.8rem;
            width: 100%;
            transition: border var(--transition), background var(--transition);
        }
        
        input:focus {
            border-color: var(--accent);
            outline: none;
        }
        .login-container {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 2rem;
        }
        
        .login-card {
            background: var(--bg-secondary);
            border: 1px solid var(--border-color);
            border-radius: 12px;
            padding: 3rem;
            width: 100%;
            max-width: 900px;
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 4rem;
            align-items: center;
        }
        
        .login-form {
            display: flex;
            flex-direction: column;
        }
        
        .login-header {
            margin-bottom: 2rem;
        }
        
        .login-header h1 {
            font-size: 2.2rem;
            margin-bottom: 0.5rem;
            color: var(--text-primary);
        }
        
        .login-header p {
            color: var(--text-secondary);
            font-size: 1rem;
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
        
        .form-group input {
            padding: 0.8rem 1rem;
            font-size: 1rem;
            border-radius: var(--radius);
        }
        
        .login-btn {
            padding: 0.8rem 1.5rem;
            font-size: 1rem;
            font-weight: 600;
            margin-top: 1rem;
        }
        
        .error-message {
            background: #3d2222;
            color: #e74c3c;
            padding: 0.8rem 1rem;
            border-radius: var(--radius);
            margin-bottom: 1.5rem;
            border: 1px solid #5d3333;
        }
        
        .login-image {
            display: flex;
            align-items: center;
            justify-content: center;
        }
        
        .medical-svg {
            width: 100%;
            max-width: 400px;
            height: auto;
        }
        
        @media (max-width: 768px) {
            .login-card {
                grid-template-columns: 1fr;
                gap: 2rem;
                padding: 2rem;
            }
            
            .login-image {
                order: -1;
            }
            
            .medical-svg {
                max-width: 250px;
            }
        }
    </style>
</head>
<body>
    <div class="login-container">
        <div class="login-card">
            <div class="login-form">
                <div class="login-header">
                    <h1>Welcome Back</h1>
                    <p>Sign in to access the Medical Tele-Expertise System</p>
                </div>
                
                <c:if test="${not empty requestScope.error}">
                    <div class="error-message">
                        ${requestScope.error}
                    </div>
                </c:if>
                
                <form method="post" action="${pageContext.request.contextPath}/login">
                    <input type="hidden" name="csrfToken" value="${requestScope.csrfToken}">
                    
                    <div class="form-group">
                        <label for="email">Email Address</label>
                        <input type="email" id="email" name="email" required 
                               placeholder="Enter your email" value="${param.email}">
                    </div>
                    
                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" id="password" name="password" required 
                               placeholder="Enter your password">
                    </div>
                    
                    <button type="submit" class="btn login-btn">Sign In</button>
                </form>
            </div>
            
            <div class="login-image">
                <svg class="medical-svg" viewBox="0 0 400 400" fill="none" xmlns="http://www.w3.org/2000/svg">
                    <!-- Medical Cross Background -->
                    <circle cx="200" cy="200" r="180" fill="#252525" stroke="#333333" stroke-width="2"/>
                    
                    <!-- Medical Cross -->
                    <rect x="180" y="120" width="40" height="160" rx="8" fill="#2f80ed"/>
                    <rect x="120" y="180" width="160" height="40" rx="8" fill="#2f80ed"/>
                    
                    <!-- Stethoscope -->
                    <path d="M140 100 Q160 80 180 100 L180 140 Q180 160 160 160 Q140 160 140 140 Z" 
                          stroke="#c7c7c7" stroke-width="3" fill="none"/>
                    <circle cx="160" cy="170" r="8" fill="#c7c7c7"/>
                    <path d="M160 178 Q180 200 200 220" stroke="#c7c7c7" stroke-width="3" fill="none"/>
                    
                    <!-- Heart Monitor Line -->
                    <path d="M80 300 L120 300 L140 280 L160 320 L180 260 L200 300 L320 300" 
                          stroke="#2f80ed" stroke-width="2" fill="none"/>
                    
                    <!-- Medical Icons -->
                    <circle cx="320" cy="120" r="15" fill="#1f1f1f" stroke="#2f80ed" stroke-width="2"/>
                    <path d="M315 120 L325 120 M320 115 L320 125" stroke="#2f80ed" stroke-width="2"/>
                    
                    <circle cx="80" cy="120" r="15" fill="#1f1f1f" stroke="#2f80ed" stroke-width="2"/>
                    <path d="M75 120 L85 120 M80 115 L80 125" stroke="#2f80ed" stroke-width="2"/>
                    
                    <!-- Connecting Lines -->
                    <path d="M100 200 Q120 180 140 200" stroke="#333333" stroke-width="1" stroke-dasharray="5,5"/>
                    <path d="M260 200 Q280 180 300 200" stroke="#333333" stroke-width="1" stroke-dasharray="5,5"/>
                </svg>
            </div>
        </div>
    </div>
</body>
</html>