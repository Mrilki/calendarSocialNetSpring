<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Редактировать пост</title>
    <link rel="stylesheet" href="/css/header.css">
    <link rel="stylesheet" href="/css/footer.css">
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/edit-post.css">
</head>
<body>
<#include "parts/header.ftlh">
<main>
    <h1>Редактировать пост</h1>
    <form action="/posts/${post.id}/edit" method="post" enctype="multipart/form-data">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        <div class="form-group">
            <label for="title">Заголовок:</label>
            <input type="text" id="title" name="title" value="${post.title!''}" required>
        </div>
        <div class="form-group">
            <label for="content">Содержание:</label>
            <textarea id="content" name="content" rows="5" required>${post.content!''}</textarea>
        </div>

        <div class="form-group">
            <label for="visibility">Видимость поста:</label>
            <select id="visibility" name="visibility" required>
                <option value="PUBLIC" ${(post.visibility == 'PUBLIC')?then('selected', '')}>Публичный (видят все)</option>
                <option value="FRIENDS" ${(post.visibility == 'FRIENDS')?then('selected', '')}>Только друзья</option>
                <option value="BEST_FRIENDS" ${(post.visibility == 'BEST_FRIENDS')?then('selected', '')}>Только лучшие друзья</option>
            </select>
        </div>

        <div class="form-group">
            <label for="spentAmount">Потраченная сумма (в рублях):</label>
            <input type="number" step="0.01" id="spentAmount" name="spentAmount" value="${post.spentAmount!''}" placeholder="0.00">
        </div>

        <div class="form-group">
            <label for="hashtag">Хештеги (через запятую):</label>
            <input id="hashtag" type="text" name="hashtag" value="<#if post.hashtags??><#list post.hashtags as hashtag>#${hashtag.name}<#sep>, </#list></#if>" placeholder="#java #spring #webdev">
        </div>

        <div class="form-group">
            <label for="image">Изображение:</label>
            <#if post.image?? && post.image.storageFileName??>
                <div class="current-image">
                    <p>Текущее изображение:</p>
                    <img src="http://localhost:9080/image/${post.image.storageFileName}" alt="${post.title!''}">
                </div>
            </#if>
            <input type="file" id="image" name="image">
            <small>Оставьте пустым, если не хотите менять изображение</small>
        </div>

        <div class="form-group">
            <label for="postDate">Дата:</label>
            <input type="date" id="postDate" name="postDate" value="${post.date!''}" required
                   min="1950-01-01"
                   max="2050-12-31">
        </div>
        <button type="submit">Сохранить изменения</button>
    </form>
    <a href="/profile/${post.author.id}" class="back-link">← Вернуться к профилю</a>
</main>
<#include "parts/footer.ftlh">
</body>
</html> 