<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Главная страница</title>
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/header.css">
    <link rel="stylesheet" href="/css/footer.css">
    <link rel="stylesheet" href="/css/post.css">
    <link rel="stylesheet" href="/css/comments.css">

    <script src="https://code.jquery.com/jquery-3.6.0.js"
            integrity="sha256-H+K7U5CnXl1h5ywQfKtSj8PCmoN9aaq30gDh27Xc0jk="
            crossorigin="anonymous"></script>
</head>
<body>

<input type="hidden" id="current-user" value="${currentUser}">

<#include "parts/header.ftlh">
<main>
    <div class="page-header">
        <div class="page-header-content">
            <h1>Последние посты</h1>
            <div class="filter-controls">
                <a href="/" class="show-all-btn ${(!selectedHashtagId??)?then('selected', '')}">
                    Показать все посты
                </a>
                <#if selectedHashtagId??>
                    <span class="filter-info">
                        Показаны посты с выбранным хештегом
                    </span>
                </#if>
            </div>
            
            <div class="currency-controls">
                <a href="?${selectedHashtagId???then('hashtagId=' + selectedHashtagId + '&', '')}currency=RUB" 
                   class="currency-btn ${(!selectedCurrency??)?then('active', '')}">RUB</a>
                <a href="?${selectedHashtagId???then('hashtagId=' + selectedHashtagId + '&', '')}currency=USD" 
                   class="currency-btn ${(selectedCurrency?? && selectedCurrency == 'USD')?then('active', '')}">USD</a>
                <a href="?${selectedHashtagId???then('hashtagId=' + selectedHashtagId + '&', '')}currency=EUR" 
                   class="currency-btn ${(selectedCurrency?? && selectedCurrency == 'EUR')?then('active', '')}">EUR</a>
            </div>
        </div>
    </div>

    <div class="post-list">
        <#if posts??>
            <#list posts as post>
                <div class="post-card">
                    <#if post.image?? && post.image.originalName?has_content>
                        <div class="post-image-container">
                            <img src="http://localhost:9080/image/${post.image.storageFileName}"
                                 alt="${post.title!'Без названия'}" class="post-image">
                        </div>
                    </#if>
                    <h2 class="post-title">${post.title!'Без заголовка'}</h2>
                    <p class="post-content">${post.content!'Контент отсутствует'}</p>
                    <div class="post-meta">
                        <span class="post-date">📅 ${post.date!'Не указана'}</span>
                        <span>Автор: <a href="/profile/${post.author.id}" class="author-link">${post.author.username!'Аноним'}</a></span>
                        <#if post.spentAmount??>
                            <div class="post-amount">
                                💰 Потрачено: 
                                <#if selectedCurrency?? && exchangeRate??>
                                    ${(post.spentAmount * exchangeRate)?string("0.##")} ${selectedCurrency}
                                <#else>
                                    ${post.spentAmount?string("0.##")} RUB
                                </#if>
                            </div>
                        </#if>
                    </div>

                    <#if post.hashtags??>
                        <div class="hashtags">
                            <#list post.hashtags as hashtag>
                                <a href="/?hashtagId=${hashtag.id}" 
                                   class="hashtag-link ${(selectedHashtagId?? && selectedHashtagId == hashtag.id)?then('selected', '')}">
                                    #${hashtag.name}
                                </a>
                            </#list>
                        </div>
                    </#if>

                    <div class="post-actions">
                        <#if currentUser != post.author.username>
                            <a href="/report?postId=${post.id}" class="report-btn">⚠️ Пожаловаться</a>
                        </#if>
                    </div>

                    <div class="comment-section">
                        <input type="text" id="text-${post.id}" placeholder="Написать комментарий...">
                        <input type="hidden" id="csrf-${post.id}" name="${_csrf.parameterName}" value="${_csrf.token}">
                        <button onclick="sendComment(${post.id})">Отправить</button>
                        <div id="status-${post.id}" class="comment-status"></div>
                    </div>

                    <button onclick="toggleComments(${post.id})" type="button" class="toggle-comments-btn">
                        Показать комментарии
                    </button>
                    <div id="comments-${post.id}" class="comments-list"></div>
                </div>
            </#list>
        <#else>
            <p class="no-posts">Нет доступных постов.</p>
        </#if>
    </div>
</main>
<#include "parts/footer.ftlh">

<script src="/js/comment.js"></script>

</body>
</html>