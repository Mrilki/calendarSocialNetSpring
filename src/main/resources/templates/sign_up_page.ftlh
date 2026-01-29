<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Sign up</title>
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/auth.css">
</head>
<body>
<div class="auth-container">
    <div class="auth-header">
        <h1>Регистрация</h1>
        <p>Создайте новый аккаунт</p>
    </div>

    <#if error??>
        <div class="error-message">
            ${error}
        </div>
    </#if>

    <form class="auth-form" action="/signUp" method="post">
        <div class="form-group">
            <label for="email">Email</label>
            <input id="email" name="email" type="email" placeholder="Введите email" required>
        </div>

        <div class="form-group">
            <label for="username">Имя пользователя</label>
            <input id="username" name="username" type="text" placeholder="Введите имя пользователя" required>
        </div>

        <div class="form-group">
            <label for="firstName">Имя</label>
            <input id="firstName" name="firstName" type="text" placeholder="Введите имя" required>
        </div>

        <div class="form-group">
            <label for="lastName">Фамилия</label>
            <input id="lastName" name="lastName" type="text" placeholder="Введите фамилию" required>
        </div>

        <div class="form-group">
            <label for="password">Пароль</label>
            <input id="password" name="password" type="password" placeholder="Введите пароль" required>
        </div>

        <input type="submit" value="Зарегистрироваться">
    </form>

    <a href="/signIn" class="switch-auth">Уже есть аккаунт? Войти</a>
</div>

<style>
.error-message {
    background-color: #ffebee;
    color: #c62828;
    padding: 10px;
    border-radius: 4px;
    margin-bottom: 20px;
    text-align: center;
    border: 1px solid #ef9a9a;
}
</style>

</body>
</html>