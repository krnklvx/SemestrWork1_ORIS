package org.example.service;

import org.example.dao.CustomerDao;
import org.example.model.Customer;
import org.example.util.PasswordUtil;

public class CustomerService {
    
    private CustomerDao customerDao;
    
    public CustomerService() {
        this.customerDao = new CustomerDao();
    }

    public Customer register(String username, String email, String password, String phone, String address) {

        //обяз поля
        if (username == null || email == null || password == null) {
            return null;
        }
        
        // Нормализация данных
        email = email.trim().toLowerCase();
        username = username.trim();
        
        //уник email
        if (customerDao.findByEmail(email) != null) {
            return null; // Email занят регистрация невозможна
        }
        
        // уник username
        if (customerDao.findByUsername(username) != null) {
            return null; //
        }
        
        // Хеширование пароля
        String hashedPassword = PasswordUtil.hashPassword(password);
        
        // хеширование прошло успешно
        if (hashedPassword == null || hashedPassword.isEmpty()) {
            System.err.println("Ошибка: не удалось захешировать пароль");
            return null;
        }
        
        Customer customer = new Customer();
        customer.setUsername(username);
        customer.setEmail(email);
        customer.setPassword(hashedPassword);
        customer.setPhone(phone != null ? phone.trim() : null);
        customer.setAddress(address != null ? address.trim() : null);
        
        // Сохраняем
        Customer savedCustomer = customerDao.save(customer);
        
        // сохранение прошло успешно
        if (savedCustomer == null || savedCustomer.getId() == null) {
            System.err.println("Ошибка: не удалось сохранить пользователя в базу данных");
            return null;
        }
        
        return savedCustomer; //пользователя с ID
    }
    

    public Customer login(String email, String password) {
        if (email == null || password == null || password.isEmpty()) {
            System.err.println("Ошибка входа: пустой email или пароль");
            return null;
        }
        
        // Нормализация
        email = email.trim().toLowerCase();
        
        // по email в бд
        Customer customer = customerDao.findByEmail(email);
        
        //  не найден - вход невозможен
        if (customer == null) {
            System.err.println("Ошибка входа: пользователь с email " + email + " не найден");
            return null;
        }
        
        //  хеш пароля из бд
        String storedPassword = customer.getPassword();
        
        //  пароль есть в БД ?
        if (storedPassword == null || storedPassword.isEmpty()) {
            System.err.println("Ошибка входа: у пользователя нет пароля в базе");
            return null;
        }
        
        // сравниваем введённый пароль с хешем из БД
        // PasswordUtil.checkPassword() извлекает соль из хеша, добавляет к паролю,
        // хеширует и сравнивает с сохранённым хешем
        boolean passwordMatch = PasswordUtil.checkPassword(password, storedPassword);
        
        if (!passwordMatch) {
            // Пароль неверный
            System.err.println("Ошибка входа: неверный пароль для пользователя " + email);
            return null;
        }
        return customer;
    }
    
    /**
     * Обновляет профиль пользователя (телефон и адрес)
     */
    public Customer updateProfile(Long customerId, String phone, String address) {
        if (customerId == null) {
            System.err.println("CustomerService: Ошибка обновления: customerId не может быть null.");
            return null;
        }
        
        // Создаём объект с обновлёнными данными
        Customer customer = new Customer();
        customer.setId(customerId);
        customer.setPhone(phone != null ? phone.trim() : null);
        customer.setAddress(address != null ? address.trim() : null);
        
        // Обновляем в БД
        boolean updated = customerDao.update(customer);
        
        if (!updated) {
            System.err.println("CustomerService: Ошибка обновления: не удалось обновить профиль в БД.");
            return null;
        }
        
        // Получаем обновлённые данные из БД для возврата полного объекта
        Customer updatedCustomer = customerDao.findById(customerId);
        if (updatedCustomer == null) {
            System.err.println("CustomerService: Ошибка: не удалось получить обновлённые данные пользователя.");
            return null;
        }
        
        return updatedCustomer;
    }
    
    /**
     * Находит пользователя по ID
     * для получения полных данных после обновления
     */
    public Customer getById(Long id) {
        if (id == null) {
            return null;
        }
        return customerDao.findById(id);
    }
    
    /**
     * Удаляет аккаунт пользователя
     */
    public boolean deleteAccount(Long customerId) {
        if (customerId == null) {
            System.err.println("CustomerService: Ошибка удаления: customerId не может быть null.");
            return false;
        }
        return customerDao.deleteById(customerId);
    }
    
}

