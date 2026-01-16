<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Кондитеры - CakeShop</title>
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
    
    <main class="main">
        <!-- СЕКЦИЯ КОНДИТЕРОВ -->
        <section class="confectioners-section">
            <div class="container">
                <!-- Заголовок страницы -->
                <h1 class="page-title">Наши кондитеры</h1>
                
                <!-- Подзаголовок -->
                <p class="page-subtitle">Выберите мастера и посмотрите его торты</p>
                
                <div class="confectioners-grid">
                    <#list confectioners as confectioner>
                        <a href="catalog?confectionerId=${confectioner.id}" class="confectioner-card">
                            <div class="confectioner-image">
                                <img src="${confectioner.imageUrl}" alt="${confectioner.name}">
                            </div>
                            <div class="confectioner-info">
                                <h3>${confectioner.name}</h3>
                                <p class="confectioner-desc">${confectioner.description}</p>
                                <div class="confectioner-rating">
                                    <span class="stars">★★★★★</span>
                                    <span class="rating-value">${confectioner.rating}</span>
                                </div>
                            </div>
                        </a>
                    </#list>
                </div>
            </div>
        </section>
    </main>
</body>
</html>
