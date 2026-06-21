package com.example.orderservice.service;

import com.example.orderservice.model.Order;
import com.example.orderservice.model.OrderLine;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {
    private Map<Long, Order> orderMap = new ConcurrentHashMap<>();

    public OrderService() {
        orderMap.put(1L, new Order(1L, 1L, 20000.0, "RUB",
                List.of(
                        new OrderLine(1L, "Виски 'Забористый Ежик'", 2, 3500.0),
                        new OrderLine(2L, "Сырок 'Янтарь'", 1, 70.0),
                        new OrderLine(3L, "Сигареты 'Святой Петр'", 1, 270.00)
                )
        ));
        orderMap.put(2L, new Order(2L, 2L, 10000.0, "EUR",
                List.of(new OrderLine(1L, "Гитара 'Fender Telecaster'", 1, 3000.0),
                        new OrderLine(2L, "Набор юный гитарист(Струны, веревка, мыло, медиаторы)", 1, 1579.50)
                )));
        orderMap.put(3L, new Order(3L, 3L, 60000.0, "RUB",
                List.of(
                        new OrderLine(1L, "Клыки вставные керамические", 1, 25225.00),
                        new OrderLine(2L, "Спрей от комаров 'АнтиСос'", 3, 625.25),
                        new OrderLine(3L, "Диск виниловый 'Русские народные песни'", 1, 1500.25)
                )));
    }

    public List<Order> getOrderByUserId(Long userId) {
        if (userId == null) {
            return Collections.emptyList();
        }
        return orderMap.values().stream().filter(order ->
                userId.equals(order.getUserId())
        ).toList();
    }
}
