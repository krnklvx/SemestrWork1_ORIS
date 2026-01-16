<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Каталог тортов - CakeShop</title>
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
        <!-- КАТАЛОГ ТОРТОВ -->
        <section class="catalog-section">
            <div class="container">
                <!-- Заголовок каталога -->
                <div class="catalog-header">
                    <!-- Ссылка "Назад" - возвращает на страницу кондитеров -->
                    <a href="confectioners" class="back-link">← Назад к кондитерам</a>
                    
                    <!-- Заголовок с именем кондитера -->
                    <!-- ${confectioner.name} - имя кондитера из CatalogServlet -->
                    <h1>Торты от ${confectioner.name}</h1>
                    
                    <!-- Телефон кондитера -->
                    <p class="confectioner-phone">Телефон: ${confectioner.phone}</p>
                </div>
                
                <#if errorOrder??>
                    <div class="alert alert-error">Ошибка при создании заказа</div>
                </#if>
                
                <#if cakes??>
                    <#if cakes?size gt 0>
                        <div class="cakes-grid">
                            <#list cakes as cake>
                                <div class="cake-card">
                                    <div class="cake-image">
                                        <img src="${cake.imageUrl}" alt="${cake.name}">
                                    </div>
                                    <div class="cake-info">
                                        <h3 class="cake-name">${cake.name}</h3>
                                        <p class="cake-sku">SKU: ${cake.sku}</p>
                                        <div class="cake-price">
                                            <span class="price-current">${cake.price} руб.</span>
                                        </div>
                                        <form action="order" method="post">
                                            <input type="hidden" name="cakeId" value="${cake.id}">
                                            <input type="hidden" name="confectionerId" value="${confectioner.id}">
                                            <button type="submit" class="btn btn-order">Заказать</button>
                                        </form>
                                    </div>
                                </div>
                            </#list>
                        </div>
                    <#else>
                        <p class="no-cakes">У этого кондитера пока нет тортов в каталоге</p>
                    </#if>
                <#else>
                    <p class="no-cakes">У этого кондитера пока нет тортов в каталоге</p>
                </#if>
            </div>
        </section>
    </main>
</body>
</html>
