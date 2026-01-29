<header class="main-header">
    <div class="header-content">
        <a href="/" class="logo">
            <span class="logo-text">SocialOris Media</span>
        </a>
        
        <nav class="main-nav">
            <a href="/" class="nav-link">
                <i class="nav-icon">🏠</i>
                Главная
            </a>


                <a href="/profile/${currentUserId}" class="nav-link">
                    <i class="nav-icon">👤</i>
                    Мой профиль
                </a>
                
                <a href="/profile/${currentUserId}/friends" class="nav-link">
                    <i class="nav-icon">👥</i>
                    Друзья
                </a>
                
                <a href="/posts" class="nav-link create-post">
                    <i class="nav-icon">✏️</i>
                    Создать пост
                </a>
                
                <form action="/logout" method="post" class="logout-form">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                    <button type="submit" class="nav-link logout">
                        <i class="nav-icon">🚪</i>
                        Выйти
                    </button>
                </form>


        </nav>
    </div>
</header>