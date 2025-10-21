<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Вход</title>
    <!--
    <style>
        body { font-family: Arial, sans-serif; background-color: #3498db; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .login-box { background: white; padding: 40px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2); width: 300px; }
        .login-box h2 { text-align: center; color: #2c3e50; margin-bottom: 25px; }
        .login-box label { display: block; margin-bottom: 8px; font-weight: bold; color: #34495e; }
        .login-box input[type="text"], .login-box input[type="password"] {
            width: 100%; padding: 10px; margin-bottom: 20px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;
        }
        .login-box button {
            width: 100%; background-color: #2ecc71; color: white; padding: 12px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px;
        }
        .login-box button:hover { background-color: #27ae60; }
        .register-link { text-align: center; margin-top: 15px; font-size: 0.9em; }
        .register-link a { color: #3498db; text-decoration: none; }
        .message { padding: 10px; margin-bottom: 15px; border-radius: 4px; text-align: center; }
        .error { background-color: #f9e3e3; color: #c0392b; border: 1px solid #c0392b; }
        .success { background-color: #e3f9e3; color: #27ae60; border: 1px solid #27ae60; }
    </style>
    -->
</head>
<body>
    <div class="login-box">
        <h2>Вход в систему</h2>

        <c:if test="${not empty requestScope.error}">
            <div class="message error">${requestScope.error}</div>
        </c:if>

        <c:if test="${param.success == 'true'}">
            <div class="message success">Регистрация прошла успешно! Войдите.</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <label for="username">Логин:</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Пароль:</label>
            <input type="password" id="password" name="password" required>

            <button type="submit">Войти</button>
        </form>

        <div class="register-link">
            <p>Нет аккаунта? <a href="${pageContext.request.contextPath}/register">Зарегистрироваться</a></p>
        </div>
    </div>
</body>
</html>