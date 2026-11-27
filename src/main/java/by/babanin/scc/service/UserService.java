package by.babanin.scc.service;

import by.babanin.scc.domain.Apartment;
import by.babanin.scc.domain.Role;
import by.babanin.scc.domain.User;
import by.babanin.scc.repository.UserRepository;
import by.babanin.scc.service.exception.UserIdNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOptional = userRepository.findByUsername(username);
        return userOptional.orElseThrow(() -> new UsernameNotFoundException(username + " user isn't found"));
    }

    public boolean add(User user) {
        return add(user, Collections.singleton(Role.USER));
    }

    public boolean add(User user, Set<Role> roles) {
        if (existUsername(user.getUsername())) {
            return false;
        }
        user.setPassword(encodePassword(user.getPassword()));
        user.setRoles(roles);
        userRepository.save(user);
        return true;
    }

    private boolean existUsername(String username) {
        return userRepository.findByUsername(username).isPresent();
    }

    public boolean updateWithoutPasswordAndRole(User user) {
        User userFromDB = get(user.getId());
        if (!userFromDB.getUsername().equals(user.getUsername()) && existUsername(user.getUsername())) {
            return false;
        }
        if(user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword(get(user.getId()).getPassword());
        }
        if(user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(userFromDB.getRoles());
        }
        userRepository.save(user);
        return true;
    }

    public boolean updatePassword(Long id, String password) {
        User userFromDB = get(id);
        userFromDB.setPassword(encodePassword(password));
        userRepository.save(userFromDB);
        return true;
    }

    public User get(Long id) throws UserIdNotFoundException {
        Optional<User> userById = userRepository.findById(id);
        return userById.orElseThrow(() -> new UserIdNotFoundException(id));
    }

    public void delete(Long id) {
        userRepository.delete(get(id));
    }

    public List<User> allUsers() {
        return userRepository.findAll();
    }

    public String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

    public boolean matchesPassword(CharSequence rawPassword, Long id) {
        return passwordEncoder.matches(rawPassword, get(id).getPassword());
    }

    public Set<User> getCohabitantsByApartment(Apartment apartment) {
        return userRepository.findByApartments(apartment);
    }

    public Page<User> getCohabitantsByApartment(Apartment apartment, int number, int size, Sort.Direction direction, String fieldName) {
        PageRequest pageRequest = PageRequest.of(number - 1, size, direction, fieldName);
        return userRepository.findByApartments(apartment, pageRequest);
    }

    public Page<User> getUsersPage(String usernameOrEmail, int number, int size, Sort.Direction direction, String fieldName) {
        PageRequest pageRequest = PageRequest.of(number - 1, size, direction, fieldName);
        return userRepository.findByUsernameContainsOrEmailContains(usernameOrEmail, usernameOrEmail, pageRequest);
    }
}
