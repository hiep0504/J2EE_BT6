package com.example.demo.config;

import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.model.Role;
import com.example.demo.model.Account;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.AccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final RoleRepository roleRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(CategoryRepository categoryRepository,
                      ProductRepository productRepository,
                      RoleRepository roleRepository,
                      AccountRepository accountRepository,
                      PasswordEncoder passwordEncoder) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.roleRepository = roleRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Normalize stored passwords:
        // - If password has a prefix like {bcrypt}, remove the prefix and keep the raw bcrypt hash.
        // - If password is plaintext (not a bcrypt hash), encode it with BCrypt and save the raw hash (no prefix).
        accountRepository.findAll().forEach(acc -> {
            String pw = acc.getPassword();
            if (pw == null) return;

            // strip any {algo} prefix
            String cleaned = pw.replaceFirst("^\\{[^}]+\\}", "");

            // detect bcrypt raw hash (starts with $2a$ or $2b$ or $2y$ and length ~60)
            boolean isBcrypt = cleaned.matches("^\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}$");

            if (isBcrypt) {
                if (!pw.equals(cleaned)) {
                    logger.info("Normalizing password for user='{}' by removing prefix. before='{}' after='{}'", acc.getLoginName(), pw, cleaned);
                    acc.setPassword(cleaned);
                    accountRepository.save(acc);
                } else {
                    logger.debug("Password for user='{}' already raw bcrypt", acc.getLoginName());
                }
            } else {
                logger.info("Encoding plaintext password for user='{}' (will be replaced by bcrypt hash)", acc.getLoginName());
                String encoded = passwordEncoder.encode(cleaned);
                acc.setPassword(encoded);
                accountRepository.save(acc);
                logger.info("User='{}' password encoded to bcrypt hash='{}'", acc.getLoginName(), encoded);
            }
        });

        if (categoryRepository.count() == 0) {
            Category laptop = new Category();
            laptop.setName("Laptop");
            laptop = categoryRepository.save(laptop);
            Category phone = new Category();
            phone.setName("Điện thoại");
            phone = categoryRepository.save(phone);

            Product p1 = new Product();
            p1.setName("Lenovo ThinkPad T15 15.6\" Laptop Intel Core i7-10610U 512GB SSD 16GB RAM FHD");
            p1.setPrice(27000L);
            p1.setImage("https://images.unsplash.com/photo-1593642632559-0c6d3fc62b89?w=150");
            p1.setCategory(laptop);
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("iPhone 16 Pro Max 1TB");
            p2.setPrice(41990L);
            p2.setImage("https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=150");
            p2.setCategory(phone);
            productRepository.save(p2);
        }

        // Ensure required roles exist
        Role adminRole = roleRepository.findByName("ADMIN").orElseGet(() -> {
            Role r = new Role();
            r.setName("ADMIN");
            return roleRepository.save(r);
        });

        Role userRole = roleRepository.findByName("USER").orElseGet(() -> {
            Role r = new Role();
            r.setName("USER");
            return roleRepository.save(r);
        });

        // Ensure sample accounts exist and are assigned correct roles
        if (!accountRepository.findByLoginName("admin").isPresent()) {
            Account admin = new Account();
            admin.setLoginName("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.getRoles().add(adminRole);
            accountRepository.save(admin);
            logger.info("Created admin account");
        }

        if (!accountRepository.findByLoginName("user").isPresent()) {
            Account user = new Account();
            user.setLoginName("user");
            user.setPassword(passwordEncoder.encode("123456"));
            user.getRoles().add(userRole);
            accountRepository.save(user);
            logger.info("Created user account");
        }

        // Optional: create a second regular user for testing
        if (!accountRepository.findByLoginName("user1").isPresent()) {
            Account user1 = new Account();
            user1.setLoginName("user1");
            user1.setPassword(passwordEncoder.encode("password"));
            user1.getRoles().add(userRole);
            accountRepository.save(user1);
            logger.info("Created user1 account");
        }
    }
}
