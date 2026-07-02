package com.coffeeshop.config;

import com.coffeeshop.entity.CoffeeTable;
import com.coffeeshop.entity.MenuItem;
import com.coffeeshop.entity.User;
import com.coffeeshop.repository.MenuRepository;
import com.coffeeshop.repository.TableRepository;
import com.coffeeshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MenuRepository menuRepository;
    private final TableRepository tableRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            log.info("Initializing default users...");
            initializeUsers();
        }
        
        if (menuRepository.count() == 0) {
            log.info("Initializing menu items...");
            initializeMenuItems();
        }
        
        if (tableRepository.count() == 0) {
            log.info("Initializing tables...");
            initializeTables();
        }
        
        log.info("Data initialization complete!");
    }

    private void initializeUsers() {
        List<User> users = List.of(
            User.builder()
                .name("Admin User")
                .email("admin@coffee.com")
                .password(passwordEncoder.encode("Password123!"))
                .role(User.Role.ADMIN)
                .phone("1234567890")
                .isActive(true)
                .build(),
            User.builder()
                .name("John Customer")
                .email("john@customer.com")
                .password(passwordEncoder.encode("Password123!"))
                .role(User.Role.CUSTOMER)
                .phone("9876543210")
                .isActive(true)
                .build(),
            User.builder()
                .name("Mike Waiter")
                .email("mike@waiter.com")
                .password(passwordEncoder.encode("Password123!"))
                .role(User.Role.WAITER)
                .phone("5551234567")
                .isActive(true)
                .build(),
            User.builder()
                .name("Chef Gordon")
                .email("gordon@chef.com")
                .password(passwordEncoder.encode("Password123!"))
                .role(User.Role.CHEF)
                .phone("5559876543")
                .isActive(true)
                .build()
        );
        
        userRepository.saveAll(users);
        log.info("Created {} default users", users.size());
    }

    private void initializeMenuItems() {
        List<MenuItem> menuItems = List.of(
            MenuItem.builder().name("Espresso").category(MenuItem.Category.COFFEE).price(new BigDecimal("120.00")).description("Strong and bold single shot").isAvailable(true).build(),
            MenuItem.builder().name("Cappuccino").category(MenuItem.Category.COFFEE).price(new BigDecimal("150.00")).description("Classic Italian coffee with steamed milk foam").isAvailable(true).build(),
            MenuItem.builder().name("Latte").category(MenuItem.Category.COFFEE).price(new BigDecimal("160.00")).description("Smooth espresso with steamed milk").isAvailable(true).build(),
            MenuItem.builder().name("Americano").category(MenuItem.Category.COFFEE).price(new BigDecimal("130.00")).description("Espresso with hot water").isAvailable(true).build(),
            MenuItem.builder().name("Mocha").category(MenuItem.Category.COFFEE).price(new BigDecimal("180.00")).description("Chocolate and coffee delight").isAvailable(true).build(),
            MenuItem.builder().name("Flat White").category(MenuItem.Category.COFFEE).price(new BigDecimal("155.00")).description("Velvety microfoam on espresso").isAvailable(true).build(),
            MenuItem.builder().name("Cold Brew").category(MenuItem.Category.COFFEE).price(new BigDecimal("175.00")).description("Smooth slow-steeped cold coffee").isAvailable(true).build(),
            MenuItem.builder().name("Irish Coffee").category(MenuItem.Category.COFFEE).price(new BigDecimal("220.00")).description("Coffee with whiskey and cream").isAvailable(true).build(),
            MenuItem.builder().name("Masala Chai").category(MenuItem.Category.TEA).price(new BigDecimal("80.00")).description("Traditional spiced Indian tea").isAvailable(true).build(),
            MenuItem.builder().name("Green Tea").category(MenuItem.Category.TEA).price(new BigDecimal("90.00")).description("Healthy antioxidant-rich tea").isAvailable(true).build(),
            MenuItem.builder().name("Fresh Lime Soda").category(MenuItem.Category.BEVERAGES).price(new BigDecimal("100.00")).description("Tangy lime with soda water").isAvailable(true).build(),
            MenuItem.builder().name("Mango Smoothie").category(MenuItem.Category.BEVERAGES).price(new BigDecimal("150.00")).description("Tropical mango blended drink").isAvailable(true).build(),
            MenuItem.builder().name("Butter Croissant").category(MenuItem.Category.PASTRIES).price(new BigDecimal("120.00")).description("Flaky French pastry").isAvailable(true).build(),
            MenuItem.builder().name("Blueberry Muffin").category(MenuItem.Category.PASTRIES).price(new BigDecimal("100.00")).description("Moist muffin with blueberries").isAvailable(true).build(),
            MenuItem.builder().name("Grilled Cheese Sandwich").category(MenuItem.Category.SNACKS).price(new BigDecimal("200.00")).description("Crispy bread with melted cheese").isAvailable(true).build(),
            MenuItem.builder().name("French Fries").category(MenuItem.Category.SNACKS).price(new BigDecimal("120.00")).description("Crispy golden fries").isAvailable(true).build(),
            MenuItem.builder().name("Tiramisu").category(MenuItem.Category.DESSERTS).price(new BigDecimal("250.00")).description("Italian coffee-flavored dessert").isAvailable(true).build(),
            MenuItem.builder().name("Chocolate Lava Cake").category(MenuItem.Category.DESSERTS).price(new BigDecimal("280.00")).description("Warm chocolate cake with molten center").isAvailable(true).build()
        );
        
        menuRepository.saveAll(menuItems);
        log.info("Created {} menu items", menuItems.size());
    }

    private void initializeTables() {
        List<CoffeeTable> tables = List.of(
            CoffeeTable.builder().tableNumber("T1").capacity(2).status(CoffeeTable.TableStatus.AVAILABLE).location("Window").build(),
            CoffeeTable.builder().tableNumber("T2").capacity(2).status(CoffeeTable.TableStatus.AVAILABLE).location("Window").build(),
            CoffeeTable.builder().tableNumber("T3").capacity(4).status(CoffeeTable.TableStatus.AVAILABLE).location("Main Hall").build(),
            CoffeeTable.builder().tableNumber("T4").capacity(4).status(CoffeeTable.TableStatus.AVAILABLE).location("Main Hall").build(),
            CoffeeTable.builder().tableNumber("T5").capacity(6).status(CoffeeTable.TableStatus.AVAILABLE).location("Main Hall").build(),
            CoffeeTable.builder().tableNumber("T6").capacity(6).status(CoffeeTable.TableStatus.AVAILABLE).location("VIP Area").build(),
            CoffeeTable.builder().tableNumber("T7").capacity(8).status(CoffeeTable.TableStatus.AVAILABLE).location("VIP Area").build(),
            CoffeeTable.builder().tableNumber("T8").capacity(4).status(CoffeeTable.TableStatus.AVAILABLE).location("Patio").build(),
            CoffeeTable.builder().tableNumber("T9").capacity(2).status(CoffeeTable.TableStatus.AVAILABLE).location("Patio").build(),
            CoffeeTable.builder().tableNumber("T10").capacity(4).status(CoffeeTable.TableStatus.AVAILABLE).location("Bar").build()
        );
        
        tableRepository.saveAll(tables);
        log.info("Created {} tables", tables.size());
    }
}
