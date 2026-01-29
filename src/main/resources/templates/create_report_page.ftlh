<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Create Report</title>
    <link rel="stylesheet" href="/css/header.css">
    <link rel="stylesheet" href="/css/footer.css">
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/report.css">
</head>
<body>
<#include "parts/header.ftlh">
<main>
    <h1>Пожаловаться на пост</h1>

    <div class="post-preview">
        <#if post.image??>
            <img src="http://localhost:9080/image/${post.image.storageFileName}" alt="${post.title}" class="post-image">
        </#if>
        <h2 class="post-title">${post.title}</h2>
        <p class="post-content">${post.content}</p>
        <div class="post-meta">
            <span>Автор: ${post.author.username}</span>
            <span>Дата: ${post.date}</span>
        </div>
    </div>

    <form class="report-form" action="/report?postId=${post.id}" method="post">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        <div class="form-group">
            <label for="reason">Причина жалобы:</label>
            <textarea id="reason" name="reason" required placeholder="Опишите причину жалобы..."></textarea>
        </div>
        <button type="submit">Отправить жалобу</button>
    </form>
</main>
<#include "parts/footer.ftlh">
</body>
</html>