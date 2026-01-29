<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>500 - Внутренняя ошибка сервера</title>
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/error.css">
</head>
<body>
<div class="error-container">
    <h1 class="error-code">500</h1>
    <h2 class="error-title">Внутренняя ошибка сервера</h2>
    <p class="error-message">
        Извините, но на сервере произошла ошибка.
        Мы уже работаем над её устранением. Пожалуйста, попробуйте позже.
    </p>
    
    <#if path?? || message??>
        <div class="error-details">
            <#if path??>
                <pre>Запрошенный путь: ${path}</pre>
            </#if>
            <#if message??>
                <pre>Сообщение об ошибке: ${message}</pre>
            </#if>
        </div>
    </#if>
    
    <div class="error-actions">
        <a href="/" class="error-button">На главную</a>
        <a href="javascript:history.back()" class="error-button secondary">Назад</a>
    </div>
</div>
</body>
</html> 