package com.example.userservice.service;

import com.example.userservice.model.User;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private final Map<Long, User> userMap = new ConcurrentHashMap<>();

    public UserService() {
        userMap.put(1L, new User(1L, "Афанасьев Карл Вилордович", "город Санкт-Питербург, ул.Красного Октября, д.123, кв.45", "8-988-888-12-34", "LeninIsAlive@yandex.ru"));
        userMap.put(2L, new User(2L, "Кривов Василий Поликарпович", "город Казань, ул.Железнодорожная д.77, кв.29", "8-905-882-22-00", "EchPochMack@yandex.ru"));
        userMap.put(3L, new User(3L, "Кривич Святослав Вернидубович", "город Смоленск, ул.Хранителей д.66, кв.11", "8-999-666-61-16", "YkyShuS@yandex.ru"));
    }

    public User getUserById(Long userId) {
        return userMap.get(userId);
    }

    public boolean isExists(Long userId) {
        return userMap.containsKey(userId);
    }
}
