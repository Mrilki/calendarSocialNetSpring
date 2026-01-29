<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Admin report</title>
    <link rel="stylesheet" href="/css/header.css">
    <link rel="stylesheet" href="/css/footer.css">
    <link rel="stylesheet" href="/css/common.css">
    <link rel="stylesheet" href="/css/admin.css">
</head>
<body>
<#include "parts/header.ftlh">
<main class="admin-container">
    <h1>Жалобы на посты</h1>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Пост</th>
            <th>Автор поста</th>
            <th>Жалоба от</th>
            <th>Причина</th>
            <th>Статус</th>
            <th>Дата</th>
            <th>Действия</th>
        </tr>
        </thead>
        <tbody>
        <#list reports as report>
            <tr class="${report.status.name()?lower_case}">
                <td>${report.id}</td>
                <td>
                    <#if report.post.image??>
                        <img src="http://localhost:9080/image/${report.post.image.storageFileName}" alt="${report.post.title}" class="post-image">
                    </#if>
                    ${report.post.title}
                </td>
                <td>${report.post.author.username}</td>
                <td>${report.reporter.username}</td>
                <td>${report.reason}</td>
                <td>${report.status.name()}</td>
                <td>${report.createdAt}</td>
                <td>
                    <#if report.status.name() == "PENDING">
                        <form action="/admin/report/${report.id}/accept" method="post">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                            <button type="submit">Принять</button>
                        </form>
                        <form action="/admin/report/${report.id}/reject" method="post">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                            <button type="submit">Отклонить</button>
                        </form>
                    </#if>
                </td>
            </tr>
        </#list>
        </tbody>
    </table>
</main>
<#include "parts/footer.ftlh">
</body>
</html>