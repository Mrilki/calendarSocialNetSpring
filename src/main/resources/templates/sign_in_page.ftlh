<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Sign in</title>
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/auth.css">
</head>
<body>
<div class="auth-container">
    <div class="auth-header">
        <h1>Вход</h1>
        <p>Войдите в свой аккаунт</p>
    </div>

    <form class="auth-form" action="/signIn" method="post">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        
        <div class="form-group">
            <label for="username">Имя пользователя</label>
            <input id="username" name="username" type="text" placeholder="Введите имя пользователя" required>
        </div>

        <div class="form-group">
            <label for="password">Пароль</label>
            <input id="password" name="password" type="password" placeholder="Введите пароль" required>
        </div>

        <input type="submit" value="Войти">
    </form>

    <a href="/signUp" class="switch-auth">Нет аккаунта? Зарегистрироваться</a>
</div>
</body>
</html>