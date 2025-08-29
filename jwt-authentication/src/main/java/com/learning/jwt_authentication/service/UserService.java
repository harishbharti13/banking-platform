package com.learning.jwt_authentication.service;

import com.learning.jwt_authentication.entity.Role;
import com.learning.jwt_authentication.entity.User;
import com.learning.jwt_authentication.repository.RoleRepository;
import com.learning.jwt_authentication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    public User registerNewUser(User user){
        return userRepository.save(user);
    }

    public void initRolesAndUser(){
        Role adminRole = new Role();
        adminRole.setRoleName("ROLE_Admin");
        adminRole.setRoleDescription("Admin Role");
        roleRepository.save(adminRole);

        Role userRole = new Role();
        userRole.setRoleName("ROLE_User");
        userRole.setRoleDescription("Default Role for new created record");
        roleRepository.save(userRole);

        User adminUser = new User();
        adminUser.setUserFirstName("admin");
        adminUser.setUserLastName("admin");
        adminUser.setUserName("admin123");
        adminUser.setEmail("admin@gmail.com");
        adminUser.setPassword(passwordEncoder.encode("admin@pass"));
        Set<Role> adminRoles = new HashSet<>();
        adminRoles.add(adminRole);
        adminUser.setRole(adminRoles);
        userRepository.save(adminUser);

        User user = new User();
        user.setUserFirstName("harish");
        user.setUserLastName("bharti");
        user.setUserName("harish123");
        user.setEmail("harish@gmail.com");
        user.setPassword(passwordEncoder.encode("harish@pass"));
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(userRole);
        user.setRole(userRoles);
        userRepository.save(user);
    }


    public Page<User> getAllUser(Pageable pageable){
        return userRepository.findAll(pageable);
    }

    public User getUserByUserName(String userName) {
        return userRepository.findById(userName)
                .orElseThrow(() -> new RuntimeException("User not found with userName: " + userName));
    }

    public User updateUser(String userName, User updatedUser) {
        User existingUser = getUserByUserName(userName); // Fetch user
        existingUser.setUserFirstName(updatedUser.getUserFirstName());
        existingUser.setUserLastName(updatedUser.getUserLastName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPassword(updatedUser.getPassword()); // Optional: Hash it
        existingUser.setRole(updatedUser.getRole());
        return userRepository.save(existingUser);
    }

    public void softDeleteUser(String userName) {
        User existingUser = getUserByUserName(userName); // Fetch user
        userRepository.delete(existingUser); // Perform soft delete or mark inactive
    }
}
