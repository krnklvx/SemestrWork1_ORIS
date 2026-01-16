<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Регистрация - CakeShop</title>
    <link rel="stylesheet" href="css/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Cormorant+Garamond:wght@400;500;600&family=Montserrat:wght@300;400;500&display=swap" rel="stylesheet">
</head>
<body>
    <!-- ШАПКА САЙТА -->
    <header class="header">
        <div class="container">
            <a href="${contextPath}/" class="logo">🎂 CakeShop</a>
            <nav class="nav">
                <a href="${contextPath}/" class="nav-link">Главная</a>
                <a href="confectioners" class="nav-link">Кондитеры</a>
                <a href="login" class="nav-link">Вход</a>
                <a href="register" class="nav-link btn-nav">Регистрация</a>
            </nav>
        </div>
    </header>
    
    <main class="main">
        <!-- СЕКЦИЯ РЕГИСТРАЦИИ -->
        <section class="auth-section">
            <div class="container">
                <div class="auth-card">
                    <!-- Заголовок формы -->
                    <h1 class="auth-title">Регистрация</h1>
                    
                    <#if error??>
                        <div class="alert alert-error">${error}</div>
                    </#if>
                    
                    <!-- ФОРМА РЕГИСТРАЦИИ -->
                    <!-- action="register" - отправляет POST запрос на /register -->
                    <form action="register" method="post" class="auth-form">
                        
                        <!-- Группа полей: Имя пользователя (обязательное) -->
                        <div class="form-group">
                            <!-- * означает обязательное поле -->
                            <label for="username">Имя пользователя *</label>
                            <!-- type="text" - текстовое поле -->
                            <!-- required - обязательно для заполнения -->
                            <input type="text" id="username" name="username" required placeholder="Введите имя">
                        </div>
                        
                        <!-- Группа полей: Email (обязательное) -->
                        <div class="form-group">
                            <label for="email">Email *</label>
                            <!-- type="email" - браузер проверяет формат email -->
                            <input type="email" id="email" name="email" required placeholder="Введите email">
                        </div>
                        
                        <!-- Группа полей: Пароль (обязательное) -->
                        <div class="form-group">
                            <label for="password">Пароль *</label>
                            <!-- type="password" - скрывает введённый текст -->
                            <!-- minlength="6" - минимальная длина 6 символов  -->
                            <input type="password" id="password" name="password" required minlength="6" placeholder="Минимум 6 символов">
                        </div>
                        
                        <!-- Группа полей: Телефон (необязательное) -->
                        <div class="form-group">
                            <label for="phone">Телефон</label>
                            <!-- type="tel" - поле для телефона (на мобильных открывает числовую клавиатуру) -->
                            <!-- НЕТ required - поле необязательное -->
                            <input type="tel" id="phone" name="phone" placeholder="+7 (999) 123-45-67">
                        </div>
                        
                        <!-- Группа полей: Адрес доставки (необязательное) -->
                        <div class="form-group">
                            <label for="address">Адрес доставки</label>
                            <!-- type="text" - текстовое поле -->
                            <!-- НЕТ required - поле необязательное -->
                            <input type="text" id="address" name="address" placeholder="Город, улица, дом">
                        </div>
                        
                        <!-- Кнопка отправки формы -->
                        <button type="submit" class="btn btn-primary btn-full">Зарегистрироваться</button>
                    </form>
                    
                    <!-- Ссылка на страницу входа -->
                    <p class="auth-footer">Уже есть аккаунт? <a href="login">Войти</a></p>
                </div>
            </div>
        </section>
    </main>
</body>
</html>
