<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>${status!'Error'} - Ошибка</title>
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/error.css">
</head>
<body>
<div class="error-container">
    <h1 class="error-code">${status!'Error'}</h1>
    <h2 class="error-title">Произошла ошибка</h2>
    <p class="error-message">
        Извините, но что-то пошло не так.
        <#if error??>
            ${error}
        <#else>
            Пожалуйста, попробуйте позже или обратитесь в службу поддержки.
        </#if>
    </p>
    
    <#if path?? || message?? || trace??>
        <div class="error-details">
            <#if path??>
                <pre>Запрошенный путь: ${path}</pre>
            </#if>
            <#if message??>
                <pre>Сообщение об ошибке: ${message}</pre>
            </#if>
            <#if trace??>
                <pre>Стек ошибки: ${trace}</pre>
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