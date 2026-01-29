function sendComment(postId) {
    let text = $('#text-' + postId).val();
    let csrf = $('#csrf-' + postId).val();

    if (!text.trim()) {
        alert("Введите текст комментария");
        return;
    }

    $.ajax({
        type: "POST",
        url: "/api/comments/" + postId,
        data: JSON.stringify({ "text": text }),
        headers: { "X-CSRF-TOKEN": csrf },
        dataType: "json",
        contentType: "application/json",
        success: function(response) {
            $('#text-' + postId).val('');
            var statusBox = $('#status-' + postId);
            statusBox.text('✅ Комментарий успешно отправлен').show().fadeOut(3000);
            loadComments(postId);
        },
        error: function(xhr, status, error) {
            alert("Ошибка при отправке комментария.");
            console.error(error);
        }
    });
}

function toggleComments(postId) {
    const commentBox = $('#comments-' + postId);
    const toggleBtn = $(`button[onclick="toggleComments(${postId})"]`);
    const isOpen = commentBox.hasClass('open');

    if (isOpen) {
        commentBox.removeClass('open');
        toggleBtn.text('Показать комментарии');
    } else {
        commentBox.addClass('open');
        toggleBtn.text('Скрыть комментарии');
        if (!commentBox.data('loaded')) {
            loadComments(postId);
        }
    }
}

function loadComments(postId) {
    const commentBox = $('#comments-' + postId);

    if (commentBox.data('loading')) return;
    commentBox.data('loaded', false);
    commentBox.data('loading', true);

    $.ajax({
        url: '/api/comments/post/' + postId,
        method: 'GET',
        dataType: 'json',
        success: function(comments) {
            commentBox.empty();
            commentBox.data('loaded', true);

            if (!comments || comments.length === 0) {
                commentBox.append('<p>💭 Комментариев пока нет. Будьте первым!</p>');
                return;
            }

            const currentUser = $('#current-user').val();

            comments.forEach(comment => {
                const author = comment.author || 'Аноним';
                const isOwner = currentUser && author === currentUser;

                const container = document.createElement("div");
                container.className = "comment-item";

                const header = document.createElement("div");
                header.className = "comment-header";
                
                const authorElement = document.createElement("strong");
                authorElement.textContent = author;
                
                const dateElement = document.createElement("small");
                dateElement.textContent = `🕒 ${comment.createdAt}`;

                header.appendChild(authorElement);
                header.appendChild(dateElement);

                const content = document.createElement("div");
                content.className = "comment-content";
                content.textContent = comment.text;

                const buttonsContainer = document.createElement("div");
                buttonsContainer.className = "comment-buttons";

                function enableEditMode() {
                    const input = document.createElement("input");
                    input.type = "text";
                    input.value = comment.text;
                    input.className = "comment-edit-input";
                    input.placeholder = "Введите новый текст комментария";

                    content.innerHTML = "";
                    content.appendChild(input);

                    buttonsContainer.innerHTML = "";

                    const saveBtn = document.createElement("button");
                    saveBtn.className = "comment-save-btn";
                    saveBtn.innerHTML = "✅ Сохранить";

                    const cancelBtn = document.createElement("button");
                    cancelBtn.className = "comment-delete-btn";
                    cancelBtn.innerHTML = "❌ Отмена";
                    
                    cancelBtn.onclick = () => loadComments(postId);

                    saveBtn.onclick = () => {
                        const newText = input.value.trim();
                        if (!newText) {
                            alert("Текст не может быть пустым");
                            return;
                        }

                        $.ajax({
                            url: '/api/comments/' + comment.id,
                            method: 'PUT',
                            headers: { "X-CSRF-TOKEN": $('#csrf-' + postId).val() },
                            contentType: "application/json",
                            data: JSON.stringify({ text: newText }),
                            success: () => {
                                loadComments(postId);
                            },
                            error: (xhr, status, error) => {
                                alert("Ошибка при сохранении.");
                                console.error(error);
                            }
                        });
                    };

                    buttonsContainer.appendChild(saveBtn);
                    buttonsContainer.appendChild(cancelBtn);
                }

                if (isOwner) {
                    const editBtn = document.createElement("button");
                    editBtn.className = "comment-edit-btn";
                    editBtn.innerHTML = "✏️ Редактировать";
                    editBtn.onclick = enableEditMode;

                    const deleteBtn = document.createElement("button");
                    deleteBtn.className = "comment-delete-btn";
                    deleteBtn.innerHTML = "🗑️ Удалить";
                    deleteBtn.onclick = () => deleteComment(postId, comment.id);

                    buttonsContainer.appendChild(editBtn);
                    buttonsContainer.appendChild(deleteBtn);
                }

                container.appendChild(header);
                container.appendChild(content);
                container.appendChild(buttonsContainer);

                commentBox.append(container);
            });
        },
        error: function(xhr, status, error) {
            console.error("Ошибка при загрузке комментариев:", error);
            commentBox.append('<p>😕 Не удалось загрузить комментарии.</p>');
        },
        complete: function () {
            commentBox.data('loading', false);
        }
    });
}

function deleteComment(postId, commentId) {
    let csrf = $('#csrf-' + postId).val();
    if (!confirm("Вы уверены, что хотите удалить комментарий?")) {
        return;
    }

    $.ajax({
        url: '/api/comments/' + commentId,
        method: 'DELETE',
        headers: { "X-CSRF-TOKEN": csrf },
        success: function () {
            loadComments(postId);
        },
        error: function (xhr, status, error) {
            alert("Ошибка при удалении комментария.");
            console.error(error);
        }
    });
}