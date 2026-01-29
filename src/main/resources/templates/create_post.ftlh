<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Create New Post</title>
    <link rel="stylesheet" href="/css/header.css">
    <link rel="stylesheet" href="/css/footer.css">
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/create-post.css">
</head>
<body>
<#include "parts/header.ftlh">
<main>
    <h1>Create New Post</h1>
    <form action="/posts" method="post" enctype="multipart/form-data">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        <div class="form-group">
            <label for="title">Title:</label>
            <input type="text" id="title" name="title" required>
        </div>
        <div class="form-group">
            <label for="content">Content:</label>
            <textarea id="content" name="content" rows="5" required></textarea>
        </div>

        <div class="form-group">
            <label for="visibility">Видимость поста:</label>
            <select id="visibility" name="visibility" required>
                <option value="PUBLIC">Публичный (видят все)</option>
                <option value="FRIENDS">Только друзья</option>
                <option value="BEST_FRIENDS">Только лучшие друзья</option>
            </select>
        </div>

        <div class="form-group">
            <label for="spentAmount">Потраченная сумма (в рублях):</label>
            <input type="number" step="0.01" id="spentAmount" name="spentAmount" placeholder="0.00">
        </div>

        <div class="form-group">
            <label for="hashtag">Хештеги (через запятую):</label>
            <input id="hashtag" type="text" name="hashtag" placeholder="#java #spring #webdev">
        </div>
        <div class="form-group">
            <label for="image">Image (optional):</label>
            <input type="file" id="image" name="image">
        </div>

        <div class="form-group">
            <label for="postDate">Date:</label>
            <input type="date" id="postDate" name="postDate" required
                   min="1950-01-01"
                   max="2050-12-31">
        </div>
        <button type="submit">Create Post</button>
    </form>
</main>
<#include "parts/footer.ftlh">
</body>
</html>