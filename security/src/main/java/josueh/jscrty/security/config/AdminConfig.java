package josueh.jscrty.security.config;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.transaction.Transactional;
import josueh.jscrty.security.repository.RoleRepository;
import josueh.jscrty.security.repository.UserRepository;

@Configuration
public class AdminConfig implements CommandLineRunner {

    private RoleRepository roleRepository;
    private UserRepository userRepository;
    private BCryptPasswordEncoder passwordEncoder;

    public AdminConfig(BCryptPasswordEncoder passwordEncoder, RoleRepository roleRepository, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        var roleAdmin = roleRepository.findByName(josueh.jscrty.security.entities.Role.Values.ADMIN.name());
        var userAdmin = userRepository.findByUsername("admin");

        userAdmin.ifPresentOrElse(
                () -> System.out.println("admin already exists!"),
                () -> {
                    var user = new josueh.jscrty.security.entities.User();
                    user.setUsername("admin");
                    user.setPassword(passwordEncoder.encode("lovemiagoth"));
                    user.setRoles(Set.of(roleAdmin));
                    userRepository.save(user);
                });
    }

}
