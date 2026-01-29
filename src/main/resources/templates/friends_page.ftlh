<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Друзья</title>
    <link rel="stylesheet" href="/css/header.css">
    <link rel="stylesheet" href="/css/footer.css">
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/friends.css">
</head>
<body>
<#include "parts/header.ftlh">
<main>
    <h1>Друзья</h1>

    <#if isOwner>
        <div class="add-friend-form">
            <h2>Добавить друга</h2>
            <form method="post" action="/profile/${userId}/friend/add">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                <input type="text" name="username" placeholder="Имя пользователя" required>
                <button type="submit" class="button accept-button">Добавить</button>
            </form>
        </div>

        <#if pendingRequests?? && pendingRequests?size gt 0>
            <div class="friend-section">
                <h2>Входящие заявки в друзья</h2>
                <ul class="friend-list">
                    <#list pendingRequests as request>
                        <#if request.status == 'INCOMING'>
                            <li class="friend-item">
                                <div>
                                    <a href="/profile/${request.user.id}">${request.user.username}</a>
                                    (${request.user.firstName} ${request.user.lastName})
                                </div>
                                <div class="friend-actions">
                                    <form method="post" action="/profile/${userId}/friend/accept">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <input type="hidden" name="username" value="${request.user.username}"/>
                                        <button type="submit" class="button accept-button">Принять</button>
                                    </form>
                                    <form method="post" action="/profile/${userId}/friend/delete">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <input type="hidden" name="username" value="${request.user.username}"/>
                                        <button type="submit" class="button reject-button">Отклонить</button>
                                    </form>
                                </div>
                            </li>
                        </#if>
                    </#list>
                </ul>
            </div>
        </#if>
    </#if>

    <#if friends?? && friends?size gt 0>
        <div class="friend-section">
            <h2>Лучшие друзья</h2>
            <ul class="friend-list">
                <#list friends as friend>
                    <#if friend.type == 'BEST_FRIEND'>
                        <li class="friend-item">
                            <div>
                                <a href="/profile/${friend.user.id}">${friend.user.username}</a>
                                (${friend.user.firstName} ${friend.user.lastName})
                                <span class="friend-type-best">★ Лучший друг</span>
                            </div>
                            <#if isOwner>
                                <div class="friend-actions">
                                    <form method="post" action="/profile/${userId}/friend/type">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <input type="hidden" name="username" value="${friend.user.username}"/>
                                        <input type="hidden" name="isBestFriend" value="false"/>
                                        <button type="submit" class="button regular-friend-button">Сделать обычным другом</button>
                                    </form>
                                    <form method="post" action="/profile/${userId}/friend/delete">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <input type="hidden" name="username" value="${friend.user.username}"/>
                                        <button type="submit" class="button reject-button">Удалить из друзей</button>
                                    </form>
                                </div>
                            </#if>
                        </li>
                    </#if>
                </#list>
            </ul>
        </div>

        <div class="friend-section">
            <h2>Друзья</h2>
            <ul class="friend-list">
                <#list friends as friend>
                    <#if friend.type == 'FRIEND'>
                        <li class="friend-item">
                            <div>
                                <a href="/profile/${friend.user.id}">${friend.user.username}</a>
                                (${friend.user.firstName} ${friend.user.lastName})
                                <span class="friend-type-regular">Друг</span>
                            </div>
                            <#if isOwner>
                                <div class="friend-actions">
                                    <form method="post" action="/profile/${userId}/friend/type">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <input type="hidden" name="username" value="${friend.user.username}"/>
                                        <input type="hidden" name="isBestFriend" value="true"/>
                                        <button type="submit" class="button best-friend-button">Сделать лучшим другом</button>
                                    </form>
                                    <form method="post" action="/profile/${userId}/friend/delete">
                                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                        <input type="hidden" name="username" value="${friend.user.username}"/>
                                        <button type="submit" class="button reject-button">Удалить из друзей</button>
                                    </form>
                                </div>
                            </#if>
                        </li>
                    </#if>
                </#list>
            </ul>
        </div>
    <#else>
        <p>Список друзей пуст</p>
    </#if>

    <a href="/profile/${userId}" class="button back-button">Вернуться к профилю</a>
</main>
<#include "parts/footer.ftlh">
</body>
</html>