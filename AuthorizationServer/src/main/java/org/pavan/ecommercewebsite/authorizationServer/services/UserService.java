package org.pavan.ecommercewebsite.authorizationServer.services;

import lombok.extern.slf4j.Slf4j;
import org.pavan.ecommercewebsite.authorizationServer.entities.User;
import org.pavan.ecommercewebsite.authorizationServer.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<List<User>> users = Optional.ofNullable(userRepository.findAllByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found: " + username)));
        if(users.isEmpty()){
          return null;
        }
        else if(!users.get().isEmpty()){
               User user =users.get().getFirst();
               log.info("user found: {}", user.toString());
        return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
                .password(user.getPasswordHash())
                .authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(!user.isEnabled())
                .build();
        }
        else
            return null;
    }
    @Transactional
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User registerUser(String username, String password, String roles) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists: " + username);
        }

        User user = new User();
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole(roles);
        return saveUser(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public boolean existsByUsername(String username) {
        return userRepository.findByUsername(username).isPresent();
    }
}
