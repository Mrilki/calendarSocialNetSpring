<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>404 - Страница не найдена</title>
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/error.css">
</head>
<body>
<div class="error-container">
    <h1 class="error-code">404</h1>
    <h2 class="error-title">Страница не найдена</h2>
    <p class="error-message">
        Извините, но страница, которую вы ищете, не существует или была перемещена.
        Возможно, вы перешли по устаревшей ссылке или неправильно ввели адрес.
    </p>
    
    <#if path??>
        <div class="error-details">
            <pre>Запрошенный путь: ${path}</pre>
        </div>
    </#if>
    
    <div class="error-actions">
        <a href="/" class="error-button">На главную</a>
        <a href="javascript:history.back()" class="error-button secondary">Назад</a>
    </div>
</div>
</body>
</html> 