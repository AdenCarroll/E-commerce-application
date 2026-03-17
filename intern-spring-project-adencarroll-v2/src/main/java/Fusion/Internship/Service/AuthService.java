package Fusion.Internship.Service;

import java.sql.Timestamp;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import Fusion.Internship.DTO.SignInRequestDTO;
import Fusion.Internship.DTO.SignUpRequestDTO;
import Fusion.Internship.Entities.User;
import Fusion.Internship.Entities.UserMetaData;
import Fusion.Internship.Repository.UserRepository;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private GoogleTokenVerifier googleTokenVerifier;

    //Creates a new UserMetadata object and populates it basedf on the received DTO
    public User signUp(SignUpRequestDTO signUpRequestDTO){
        UserMetaData userMetaData = new UserMetaData();
        userMetaData.setName(signUpRequestDTO.getName());
        userMetaData.setEmail(signUpRequestDTO.getEmail());
        //encodes the password to store in databse when user populated and saved
        userMetaData.setPassword(passwordEncoder.encode(signUpRequestDTO.getPassword()));
        userMetaData.setAge(signUpRequestDTO.getAge());
        userMetaData.setSex(signUpRequestDTO.getSex());
        userMetaData.setRace(signUpRequestDTO.getRace());
        userMetaData.setLastLogin(signUpRequestDTO.getLastLogin());
        userMetaData.setGoogleId(signUpRequestDTO.getGoogleId());
        userMetaData.setIsOauth2UserOnly(signUpRequestDTO.getIsOauth2UserOnly());

        //creates user object and sets the UserMetadata field object and saves it to the database
        User user = new User();
        user.setUserInfo(userMetaData);


        return userRepository.save(user);
    }

    //verifying credentials and updating last login
    public Optional<User> signIn(SignInRequestDTO signInRequestDTO) {
        //finds user by email in the database
        Optional<User> userOpt = userRepository.findByUserInfoEmail(signInRequestDTO.getEmail());

        //if email is found checks the password provided against the one saved in the database
        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (passwordEncoder.matches(signInRequestDTO.getPassword(), user.getUserInfo().getPassword())) { //if password matches updats last login
                user.getUserInfo().setLastLogin(new Timestamp(System.currentTimeMillis()));
                userRepository.save(user);
                return Optional.of(user);
            } else {
                System.out.println("Invalid email or password: " + signInRequestDTO.getEmail());
            }
        } else {
            System.out.println("Invalid email or password: " + signInRequestDTO.getEmail());
        }

        return Optional.empty();
    }

    public Optional<User> googleSignIn(String tokenString){
        try{

            GoogleIdToken idToken = googleTokenVerifier.verify(tokenString);

            if(idToken == null){
                return Optional.empty();
            }

            GoogleIdToken.Payload payload = idToken.getPayload();
            String email = payload.getEmail();
            String googleId = payload.getSubject();
            String name = (String) payload.get("name");

            Optional<User> userOpt = userRepository.findByUserInfoEmail(email);

            User user;
        if (userOpt.isEmpty()) {
            //Create a new user if email isnt found
            UserMetaData metadata = new UserMetaData();
            metadata.setEmail(email);
            metadata.setName(name);
            metadata.setPassword(passwordEncoder.encode("oauth2-" + email));
            metadata.setGoogleId(googleId);
            metadata.setIsOauth2UserOnly(true);
            metadata.setLastLogin(new Timestamp(System.currentTimeMillis()));

            user = new User();
            user.setUserInfo(metadata);

        } else {
            user = userOpt.get();
            UserMetaData userInfo = user.getUserInfo();

            // If user has no googleId but email already exist in DB just set googleId
            if (userInfo.getGoogleId() == null || userInfo.getGoogleId().isBlank()) {
                userInfo.setGoogleId(googleId);
                
            } else {
                //just make sure
                userInfo.setGoogleId(googleId);
                userInfo.setIsOauth2UserOnly(true);
            }
            //just make sure again
            if (userInfo.getName() == null || userInfo.getName().isBlank()) {
                userInfo.setName(name);
            }

            userInfo.setLastLogin(new Timestamp(System.currentTimeMillis()));
        }

        userRepository.saveAndFlush(user);

        return Optional.of(user);

        } catch (Exception e) {
            return Optional.empty();
        }

        
    }

}