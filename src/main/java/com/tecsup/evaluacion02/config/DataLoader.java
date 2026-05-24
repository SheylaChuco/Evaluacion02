package com.tecsup.evaluacion02.config;
import com.tecsup.evaluacion02.model.Role;
import com.tecsup.evaluacion02.model.User;
import com.tecsup.evaluacion02.repository.RoleRepository;
import com.tecsup.evaluacion02.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // Crear roles solo si no existen
        if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
            roleRepository.save(new Role("ROLE_ADMIN"));
        }

        if (roleRepository.findByName("ROLE_USER").isEmpty()) {
            roleRepository.save(new Role("ROLE_USER"));
        }

        // Crear usuario admin solo si no existe
        if (userRepository.findByUsername("admin").isEmpty()) {
            Role roleAdmin = roleRepository.findByName("ROLE_ADMIN").get();
            User admin = new User(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    Set.of(roleAdmin)
            );
            userRepository.save(admin);
            System.out.println("✔ Usuario admin creado correctamente");
        }

        // Crear usuario user solo si no existe
        if (userRepository.findByUsername("user").isEmpty()) {
            Role roleUser = roleRepository.findByName("ROLE_USER").get();
            User user = new User(
                    "user",
                    passwordEncoder.encode("user123"),
                    Set.of(roleUser)
            );
            userRepository.save(user);
            System.out.println("✔ Usuario user creado correctamente");
        }
    }

}
