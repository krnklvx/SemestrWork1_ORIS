// Подтверждение удаления заказа

// DOMContentLoaded событие срабатывающее когда HTML полностью загружен
document.addEventListener('DOMContentLoaded', function() {
    // querySelectorAll() находит все элементы с классом delete-form возвращает массив всех найденных элементов
    var forms = document.querySelectorAll('.delete-form');
    
    // по каждому элементу массива
    forms.forEach(function(form) {
        // addEventListener('submit') - добавляет обработчик события submit
        // Событие submit срабатывает при отправке формы (когда нажата кнопка submit)
        form.addEventListener('submit', function(e) { //показывает форму для подтверждения

            // Возвращает true если пользователь нажал "OK" false если "Отмена"
            if (!confirm('Удалить заказ?')) {
                // e.preventDefault() - отменяет отправку формы
                e.preventDefault();
            }
            // Если пользователь нажал OK форма отправиться
        });
    });
});
