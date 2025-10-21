<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Регистрация</title>
    <!--
    <style>
        body { font-family: Arial, sans-serif; background-color: #9b59b6; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .register-box { background: white; padding: 40px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0, 0, 0, 0.2); width: 300px; }
        .register-box h2 { text-align: center; color: #2c3e50; margin-bottom: 25px; }
        .register-box label { display: block; margin-bottom: 8px; font-weight: bold; color: #34495e; }
        .register-box input[type="text"], .register-box input[type="password"], .register-box input[type="email"] {
            width: 100%; padding: 10px; margin-bottom: 20px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;
        }
        .register-box button {
            width: 100%; background-color: #f1c40f; color: #2c3e50; padding: 12px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; font-weight: bold;
        }
        .register-box button:hover { background-color: #f39c12; }
        .login-link { text-align: center; margin-top: 15px; font-size: 0.9em; }
        .login-link a { color: #9b59b6; text-decoration: none; }
        .message { padding: 10px; margin-bottom: 15px; border-radius: 4px; text-align: center; }
        .error { background-color: #f9e3e3; color: #c0392b; border: 1px solid #c0392b; }
    </style>
    -->
</head>
<body>
    <div class="register-box">
        <h2>Регистрация</h2>

        <c:if test="${not empty requestScope.error}">
            <div class="message error">${requestScope.error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <label for="username">Логин:</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Пароль:</label>
            <input type="password" id="password" name="password" required>

            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>

            <button type="submit">Зарегистрироваться</button>
        </form>

        <div class="login-link">
            <p>Уже есть аккаунт? <a href="${pageContext.request.contextPath}/login">Войти</a></p>
        </div>
    </div>
</body>
</html>