package Fusion.Internship.Service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import Fusion.Internship.Entities.User;
import Fusion.Internship.Entities.UserMetaData;
import Fusion.Internship.Repository.UserRepository;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

@Override
public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException { //Called by spring security to automatically fetch user details (using email instead of username)
    Optional<User> userOpt = userRepository.findByUserInfoEmail(email);
    if (userOpt.isEmpty()) {
        throw new UsernameNotFoundException("Invalid username or password");
    }

    //Gets user and that users metadata and builds a UserDetails object from that info

    User user = userOpt.get();
    UserMetaData userInfo = user.getUserInfo();

    return org.springframework.security.core.userdetails.User.builder() 
            .username(userInfo.getEmail())
            .password(userInfo.getPassword())
            .authorities(new ArrayList<>())
            .build();
}
}