<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Профиль - CakeShop</title>
    <link rel="stylesheet" href="css/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Cormorant+Garamond:wght@400;500;600&family=Montserrat:wght@300;400;500&display=swap" rel="stylesheet">
    <!-- Подключаем JavaScript для подтверждения удаления -->
    <script src="js/main.js"></script>
</head>
<body>
    <!-- ШАПКА САЙТА -->
    <!-- На странице профиля пользователь всегда залогинен -->
    <header class="header">
        <div class="container">
            <a href="${contextPath}/" class="logo">🎂 CakeShop</a>
            <nav class="nav">
                <a href="${contextPath}/" class="nav-link">Главная</a>
                <a href="confectioners" class="nav-link">Кондитеры</a>
                <a href="profile" class="nav-link">Профиль</a>
                <a href="logout" class="nav-link">Выход</a>
            </nav>
        </div>
    </header>
    
    <main class="main">
        <!-- СЕКЦИЯ ПРОФИЛЯ -->
        <section class="profile-section">
            <div class="container">
                <!-- Заголовок страницы -->
                <h1>Мой профиль</h1>
                
                <!-- Сетка профиля: 2 колонки (информация слева, заказы справа) -->
                <div class="profile-grid">
                    
                    <!-- ЛЕВАЯ КОЛОНКА: Информация о пользователе -->
                    <div class="profile-info">
                        <h2>Информация</h2>
                        
                        <#if profileUpdated??>
                            <div class="alert alert-success">Профиль успешно обновлён!</div>
                        </#if>
                        
                        <#if errorProfile??>
                            <div class="alert alert-error">Не удалось обновить профиль</div>
                        </#if>
                        
                        <#if errorDeleteAccount??>
                            <div class="alert alert-error">Не удалось удалить аккаунт. Подтвердите удаление.</div>
                        </#if>
                        
                        <!-- Карточка с данными пользователя -->
                        <div class="info-card">
                            <!-- Freemarker выводим данные из сессии -->
                            <p><strong>Имя:</strong> ${Session.user.username}</p>
                            <p><strong>Email:</strong> ${Session.user.email}</p>
                            <p><strong>Телефон:</strong> ${(Session.user.phone)!'Не указан'}</p>
                            <p><strong>Адрес:</strong> ${(Session.user.address)!'Не указан'}</p>
                        </div>
                        
                        <!-- Форма для редактирования профиля -->
                        <div class="info-card">
                            <h3 style="margin-bottom: 15px; font-size: 18px;">Редактировать профиль</h3>
                            <form action="profile" method="post" class="auth-form" style="gap: 15px;">
                                <div class="form-group">
                                    <label for="phone">Телефон</label>
                                    <input type="tel" id="phone" name="phone" value="${(Session.user.phone)!''}" placeholder="+7 (999) 123-45-67">
                                </div>
                                <div class="form-group">
                                    <label for="address">Адрес доставки</label>
                                    <input type="text" id="address" name="address" value="${(Session.user.address)!''}" placeholder="Город, улица, дом">
                                </div>
                                <button type="submit" class="btn btn-primary btn-full">Сохранить изменения</button>
                            </form>
                        </div>
                        
                        <!-- Кнопка для создания нового заказа -->
                        <a href="confectioners" class="btn btn-primary">Заказать торт</a>
                        
                        <!-- Форма для удаления аккаунта -->
                        <div class="info-card" style="margin-top: 20px; border: 2px solid var(--danger);">
                            <h3 style="margin-bottom: 15px; font-size: 18px; color: var(--danger);">Удалить аккаунт</h3>
                            <p style="margin-bottom: 15px; color: var(--gray); font-size: 14px;">Внимание! Это действие необратимо. Все ваши заказы будут удалены.</p>
                            <form action="deleteProfile" method="post" class="delete-form">
                                <input type="hidden" name="confirm" value="true">
                                <button type="submit" class="btn btn-danger btn-full" onclick="return confirm('Вы уверены? Это действие удалит ваш аккаунт и все заказы без возможности восстановления!')">Удалить аккаунт</button>
                            </form>
                        </div>
                    </div>
                    
                    <!-- ПРАВАЯ КОЛОНКА: Список заказов -->
                    <div class="profile-orders">
                        <h2>Мои заказы</h2>
                        
                        <#if orderCreated??>
                            <div class="alert alert-success">Заказ успешно создан!</div>
                        </#if>
                        
                        <#if deleted??>
                            <div class="alert alert-success">Заказ удалён!</div>
                        </#if>
                        
                        <#if errorDelete??>
                            <div class="alert alert-error">Не удалось удалить заказ</div>
                        </#if>
                        
                        <#if orders??>
                            <#if orders?size gt 0>
                                <div class="orders-list">
                                    <#list orders as order>
                                        <div class="order-card">
                                            <div class="order-image">
                                                <img src="${order.cakeImageUrl}" alt="${order.cakeName}">
                                            </div>
                                            <div class="order-details">
                                                <h3>${order.cakeName}</h3>
                                                <p class="order-confectioner">Кондитер: ${order.confectionerName}</p>
                                                <p class="order-price">${order.totalPrice} руб.</p>
                                                <p class="order-status">Статус: <span class="status-badge">${order.status}</span></p>
                                            </div>
                                            <div class="order-actions">
                                                <form action="deleteOrder" method="post" class="delete-form">
                                                    <input type="hidden" name="orderId" value="${order.id}">
                                                    <button type="submit" class="btn btn-danger btn-small">Удалить</button>
                                                </form>
                                            </div>
                                        </div>
                                    </#list>
                                </div>
                            <#else>
                                <p class="no-orders">У вас пока нет заказов</p>
                            </#if>
                        <#else>
                            <p class="no-orders">У вас пока нет заказов</p>
                        </#if>
                    </div>
                </div>
            </div>
        </section>
    </main>
</body>
</html>
