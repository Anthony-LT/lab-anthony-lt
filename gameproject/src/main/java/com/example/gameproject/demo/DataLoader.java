package com.example.gameproject.demo;

import com.example.gameproject.model.Region;
import com.example.gameproject.model.Role;
import com.example.gameproject.model.User;
import com.example.gameproject.repository.RegionRepository;
import com.example.gameproject.service.RoleService;
import com.example.gameproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserService userService;
    private final RoleService roleService;

    @Override
    public void run(String... args) throws Exception {
        roleService.save(new Role(null, "ROLE_USER"));
        roleService.save(new Role(null, "ROLE_ADMIN"));

        userService.saveUser(new User(null, "Antoine Care", "antoine", "1234", null));
        userService.saveUser(new User(null, "Jean Willers", "jean", "1234", null));
        userService.saveUser(new User(null, "Philippe Myers", "philippe", "1234", null));
        userService.saveUser(new User(null, "Alma Anderson", "alma", "1234", null));

        roleService.addRoleToUser("antoine", "ROLE_USER");
        roleService.addRoleToUser("jean", "ROLE_ADMIN");
        roleService.addRoleToUser("philippe", "ROLE_USER");
        roleService.addRoleToUser("alma", "ROLE_ADMIN");
        roleService.addRoleToUser("alma", "ROLE_USER");
    }
    @Component
    @RequiredArgsConstructor
    public class RegionLoader implements CommandLineRunner {

        private final RegionRepository regionRepository;

        @Override
        public void run(String... args) {
            if (regionRepository.count() == 0) {
                regionRepository.save(new Region("Plaine"));
                regionRepository.save(new Region("Forêt"));
                regionRepository.save(new Region("Désert"));
                regionRepository.save(new Region("Montagne"));
            }
        }
    }
}
