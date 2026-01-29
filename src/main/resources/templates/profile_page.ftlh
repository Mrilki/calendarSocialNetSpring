<!DOCTYPE html>
<html>
<head>
    <title>Профиль</title>
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/header.css">
    <link rel="stylesheet" href="/css/footer.css">
    <link rel="stylesheet" href="/css/profile.css">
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
    <div class="profile-container">
        <div class="profile-header">
            <div class="profile-info">
                <h1>${user.username}</h1>
                <p>${user.firstName} ${user.lastName}</p>
                <p>Email: ${user.email}</p>
                <a href="/profile/${user.id}/friends">Друзья</a>
                <#if !isOwner>
                    <#if friendshipType??>
                        <#if friendshipType == 'BEST_FRIEND'>
                            <div class="friend-status friend-best">
                                ★ Ваш лучший друг
                            </div>
                        <#else>
                            <div class="friend-status friend-regular">
                                Ваш друг
                            </div>
                        </#if>
                    <#else>
                        <form method="post" action="/profile/${user.id}/friend/add">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                            <input type="hidden" name="username" value="${user.username}"/>
                            <button type="submit" class="add-friend-button">Добавить в друзья</button>
                        </form>
                    </#if>
                </#if>
                
                <#if isOwner>
                    <a href="/posts" class="add-friend-button">Создать пост</a>
                </#if>
            </div>

            <#if isOwner>
                <div class="profile-actions">
                    <#if user.role == "ADMIN">
                        <a href="/admin/report" class="admin-btn">
                            <i class="btn-icon">⚙️</i>
                            Админ панель
                        </a>
                    </#if>
                </div>
            </#if>
        </div>

        <#if userHashtags?? && userHashtags?size gt 0>
            <div class="hashtag-filter">
                <h3>Фильтр по хештегам:</h3>
                <div class="hashtag-list">
                    <a href="/profile/${user.id}" class="hashtag-link ${(!selectedHashtagId??)?then('selected', '')}">
                        Все посты
                    </a>
                    <#list userHashtags as hashtag>
                        <a href="/profile/${user.id}?hashtagId=${hashtag.id}" 
                           class="hashtag-link ${(selectedHashtagId?? && selectedHashtagId == hashtag.id)?then('selected', '')}">
                            #${hashtag.name}
                        </a>
                    </#list>
                </div>
            </div>
        </#if>

        <div class="currency-controls">
            <a href="/profile/${user.id}?${selectedHashtagId???then('hashtagId=' + selectedHashtagId + '&', '')}currency=RUB" 
               class="currency-btn ${(!selectedCurrency??)?then('active', '')}">RUB</a>
            <a href="/profile/${user.id}?${selectedHashtagId???then('hashtagId=' + selectedHashtagId + '&', '')}currency=USD" 
               class="currency-btn ${(selectedCurrency?? && selectedCurrency == 'USD')?then('active', '')}">USD</a>
            <a href="/profile/${user.id}?${selectedHashtagId???then('hashtagId=' + selectedHashtagId + '&', '')}currency=EUR" 
               class="currency-btn ${(selectedCurrency?? && selectedCurrency == 'EUR')?then('active', '')}">EUR</a>
        </div>
        
        <div class="posts-section">
            <h2>Посты пользователя</h2>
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
                                <span>Дата: ${post.date!'Не указана'}</span>
                                <#if post.spentAmount??>
                                    <div class="post-amount">
                                        Потрачено: 
                                        <#if selectedCurrency?? && exchangeRate??>
                                            ${(post.spentAmount * exchangeRate)?string("0.##")} ${selectedCurrency}
                                        <#else>
                                            ${post.spentAmount?string("0.##")} RUB
                                        </#if>
                                    </div>
                                </#if>
                                <#if currentUser == user.username>
                                    <span class="visibility-badge ${post.visibility?lower_case}">
                                        <#if post.visibility == 'PUBLIC'>
                                            🌍 Публичный
                                        <#elseif post.visibility == 'FRIENDS'>
                                            👥 Только друзья
                                        <#else>
                                            ⭐ Лучшие друзья
                                        </#if>
                                    </span>
                                </#if>
                                <div class="hashtags">
                                    <#if post.hashtags??>
                                        <#list post.hashtags as hashtag>
                                            <a href="/profile/${user.id}?hashtagId=${hashtag.id}" 
                                               class="hashtag-link post-hashtag ${(selectedHashtagId?? && selectedHashtagId == hashtag.id)?then('selected', '')}">
                                                #${hashtag.name}
                                            </a>
                                        </#list>
                                    </#if>
                                </div>
                            </div>

                            <div class="post-actions">
                                <#if currentUser != user.username>
                                    <a href="/report?postId=${post.id}" class="report-btn">Пожаловаться</a>
                                </#if>
                                <#if currentUser == user.username>
                                    <a href="/posts/${post.id}/edit" class="edit-btn" style="margin-right: 10px;">Редактировать</a>
                                    <form method="post" action="/posts/${post.id}/delete" 
                                          onsubmit="return confirm('Вы уверены, что хотите удалить этот пост?')" 
                                          style="display: inline;">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <button type="submit" class="delete-btn">Удалить пост</button>
                                    </form>
                                </#if>
                            </div>

                            <div class="comment-section">
                                <input type="text" id="text-${post.id}" placeholder="Комментарий">
                                <input type="hidden" id="csrf-${post.id}" name="${_csrf.parameterName}" value="${_csrf.token}">
                                <button onclick="sendComment(${post.id})">Отправить</button>
                                <div id="status-${post.id}" class="comment-status"
                                     style="display: none; color: green; margin-top: 5px;"></div>
                            </div>

                            <button onclick="toggleComments(${post.id})" type="button">Показать комментарии</button>
                            <div id="comments-${post.id}" class="comments-list"></div>
                        </div>
                    </#list>
                <#else>
                    <p>У пользователя пока нет постов.</p>
                </#if>
            </div>
        </div>
    </div>
</main>
<#include "parts/footer.ftlh">

<script src="/js/comment.js"></script>
</body>
</html>