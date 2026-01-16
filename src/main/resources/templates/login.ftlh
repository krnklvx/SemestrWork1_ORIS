<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Вход - CakeShop</title>
    <link rel="stylesheet" href="css/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Cormorant+Garamond:wght@400;500;600&family=Montserrat:wght@300;400;500&display=swap" rel="stylesheet">
</head>
<body>
    <!-- ШАПКА САЙТА  -->
    <header class="header">
        <div class="container">
            <a href="${contextPath}/" class="logo">🎂 CakeShop</a>
            <nav class="nav">
                <a href="${contextPath}/" class="nav-link">Главная</a>
                <a href="confectioners" class="nav-link">Кондитеры</a>
                <!-- На странице входа всегда показываем эти ссылки (пользователь ещё не залогинен) -->
                <a href="login" class="nav-link">Вход</a>
                <a href="register" class="nav-link btn-nav">Регистрация</a>
            </nav>
        </div>
    </header>
    
    <main class="main">
        <!-- СЕКЦИЯ АУТЕНТИФИКАЦИИ -->
        <!-- Белая карточка по центру страницы -->
        <section class="auth-section">
            <div class="container">
                <div class="auth-card">
                    <!-- Заголовок формы -->
                    <h1 class="auth-title">Вход в систему</h1>
                    
                    <#if error??>
                        <div class="alert alert-error">${error}</div>
                    </#if>
                    
                    <#if success??>
                        <div class="alert alert-success">${success}</div>
                    </#if>
                    
                    <!-- ФОРМА ВХОДА -->
                    <form action="login" method="post" class="auth-form">
                        
                        <!-- Группа полей: Email -->
                        <div class="form-group">
                            <!-- Подпись поля -->
                            <label for="email">Email</label>
                            <input type="email" id="email" name="email" required placeholder="Введите email">
                        </div>
                        
                        <!-- Группа полей: Пароль -->
                        <div class="form-group">
                            <label for="password">Пароль</label>
                            <!-- type="password" - скрывает введённый текст -->
                            <input type="password" id="password" name="password" required placeholder="Введите пароль">
                        </div>
                        
                        <!-- Кнопка отправки формы -->
                        <!-- type="submit" при нажатии отправляет форму -->
                        <!-- btn-full для кнопки на всю ширину -->
                        <button type="submit" class="btn btn-primary btn-full">Войти</button>
                    </form>
                    
                    <!-- Ссылка на регистрацию -->
                    <p class="auth-footer">Нет аккаунта? <a href="register">Зарегистрироваться</a></p>
                </div>
            </div>
        </section>
    </main>
</body>
</html>
