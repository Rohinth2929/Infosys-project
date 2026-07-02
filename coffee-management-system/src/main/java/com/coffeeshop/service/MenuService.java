package com.coffeeshop.service;

import com.coffeeshop.dto.MenuItemRequest;
import com.coffeeshop.entity.MenuItem;

import java.util.List;

public interface MenuService {
    List<MenuItem> getAllMenuItems();
    List<MenuItem> getAvailableMenuItems();
    List<MenuItem> getMenuItemsByCategory(MenuItem.Category category);
    MenuItem getMenuItemById(Long id);
    MenuItem createMenuItem(MenuItemRequest request);
    MenuItem updateMenuItem(Long id, MenuItemRequest request);
    void deleteMenuItem(Long id);
}

