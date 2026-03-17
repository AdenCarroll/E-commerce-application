package Fusion.Internship.Service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Timestamp;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import Fusion.Internship.DTO.SignInRequestDTO;
import Fusion.Internship.DTO.SignUpRequestDTO;
import Fusion.Internship.Entities.User;
import Fusion.Internship.Entities.UserMetaData;
import Fusion.Internship.Repository.UserRepository;

public class AuthServiceTests {


    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void signUpTest() {
        SignUpRequestDTO dto = new SignUpRequestDTO();
        dto.setName("Alice");
        dto.setEmail("alice@example.com");
        dto.setPassword("plaintext");
        dto.setAge(30);
        dto.setSex("Female");
        dto.setRace("Asian");
        dto.setLastLogin(new Timestamp(System.currentTimeMillis()));
        dto.setGoogleId("google123");
        dto.setIsOauth2UserOnly(false);

        User expectedUser = new User();
        expectedUser.setUserInfo(new UserMetaData());
        when(passwordEncoder.encode("plaintext")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(expectedUser);

        User result = authService.signUp(dto);

        assertNotNull(result);
        verify(passwordEncoder).encode("plaintext");
        verify(userRepository).save(any(User.class));
    }

    
    @Test
    public void signInSuccessTest() {
        SignInRequestDTO dto = new SignInRequestDTO("alice@example.com", "plaintext");
        
        UserMetaData info = new UserMetaData(); 
        info.setEmail("alice@example.com");
        info.setPassword("encodedPassword");

        User user = new User();
        user.setUserInfo(info);

        when(userRepository.findByUserInfoEmail("alice@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("plaintext", "encodedPassword")).thenReturn(true);
        when(userRepository.save(user)).thenReturn(user);

        Optional<User> result = authService.signIn(dto);

        assertTrue(result.isPresent());
        verify(userRepository).save(user);
    }

    @Test
    public void signInFailPasswordTest() {
        SignInRequestDTO dto = new SignInRequestDTO("alice@example.com", "wrongPassword");

        UserMetaData meta = new UserMetaData();
        meta.setEmail("alice@example.com");
        meta.setPassword("encodedPassword");

        User user = new User();
        user.setUserInfo(meta);

        when(userRepository.findByUserInfoEmail("alice@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongPassword", "encodedPassword")).thenReturn(false);

        Optional<User> result = authService.signIn(dto);

        assertFalse(result.isPresent());
        verify(userRepository, never()).save(any());
    }

    @Test
    public void signInFailEmailTest() {
        SignInRequestDTO dto = new SignInRequestDTO("nonexistent@example.com", "any");

        when(userRepository.findByUserInfoEmail("nonexistent@example.com")).thenReturn(Optional.empty());

        Optional<User> result = authService.signIn(dto);

        assertFalse(result.isPresent());
        verify(userRepository, never()).save(any());
    }

}
