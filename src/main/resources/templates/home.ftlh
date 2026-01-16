<!DOCTYPE html>
<html lang="ru">

<head>
    <meta charset="UTF-8">
    
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    
    <title>CakeShop - Главная</title>
    
    <!-- Подключение CSS файла со стилями -->
    <link rel="stylesheet" href="css/style.css">
    
    <link href="https://fonts.googleapis.com/css2?family=Cormorant+Garamond:wght@400;500;600&family=Montserrat:wght@300;400;500&display=swap" rel="stylesheet">
</head>

<body>
    <!-- ШАПКА САЙТА -->
    <header class="header">
        <div class="container">
            <!-- ЛОГОТИП ссылка на главную страницу -->
            <a href="${contextPath}/" class="logo">🎂 CakeShop</a>
            
            <!-- НАВИГАЦИОННОЕ МЕНЮ -->
            <nav class="nav">
                <!-- Ссылка на главную -->
                <a href="${contextPath}/" class="nav-link">Главная</a>
                
                <!-- Ссылка на страницу кондитеров -->
                <a href="confectioners" class="nav-link">Кондитеры</a>
                
                <#if Session.user??>
                    <a href="profile" class="nav-link">Профиль</a>
                    <a href="logout" class="nav-link">Выход</a>
                <#else>
                    <a href="login" class="nav-link">Вход</a>
                    <a href="register" class="nav-link btn-nav">Регистрация</a>
                </#if>
            </nav>
        </div>
    </header>

    <!-- ОСНОВНОЕ СОДЕРЖИМОЕ СТРАНИЦЫ -->
    <main class="main">
        <#if accountDeleted??>
            <div class="alert alert-success" style="margin: 20px auto; max-width: 1200px;">Аккаунт успешно удалён</div>
        </#if>
        
        <!-- ГЛАВНАЯ СЕКЦИЯ (HERO) -->
        <!-- Большой заголовок с градиентным фоном -->
        <section class="hero">
            <div class="container">
                <h1 class="hero-title">Изысканные торты<br>на заказ</h1>
                
                <!-- Подзаголовок -->
                <p class="hero-subtitle">Выберите кондитера и закажите торт своей мечты</p>
                
                <!-- Кнопка-ссылка на страницу кондитеров -->
                <a href="confectioners" class="btn btn-primary">Выбрать кондитера</a>
            </div>
        </section>
        
        <!-- СЕКЦИЯ ПРЕИМУЩЕСТВ -->
        <section class="features">
            <div class="container">
                <!-- Заголовок секции -->
                <h2 class="section-title">Почему выбирают нас</h2>
                
                <!-- Сетка карточек (3 колонки) -->
                <div class="features-grid">
                    
                    <!-- Карточка преимущества 1 -->
                    <div class="feature-card">
                        <!-- Иконка -->
                        <div class="feature-icon">👨‍🍳</div>
                        <!-- Заголовок карточки -->
                        <h3>Лучшие кондитеры</h3>
                        <!-- Описание -->
                        <p>Только проверенные мастера своего дела</p>
                    </div>
                    
                    <!-- Карточка преимущества 2 -->
                    <div class="feature-card">
                        <div class="feature-icon">🎂</div>
                        <h3>Уникальные торты</h3>
                        <p>Авторские рецепты и индивидуальный подход</p>
                    </div>
                    
                    <!-- Карточка преимущества 3 -->
                    <div class="feature-card">
                        <div class="feature-icon">🚚</div>
                        <h3>Быстрая доставка</h3>
                        <p>Доставим ваш заказ в лучшем виде</p>
                    </div>
                    
                </div>
            </div>
        </section>
    </main>
</body>
</html>
