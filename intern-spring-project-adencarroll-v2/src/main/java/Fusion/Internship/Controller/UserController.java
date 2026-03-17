package Fusion.Internship.Controller;

import java.util.HashMap;

import java.util.Map;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Fusion.Internship.DTO.EditUserInfoRequest;
import Fusion.Internship.DTO.PasswordChangeRequestDTO;
import Fusion.Internship.Entities.User;
import Fusion.Internship.Service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController

@RequestMapping("/")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        Optional<User> user = userService.getUserById(id);

        if (user.isPresent()) {
        return ResponseEntity.ok(user.get()); 
        } 
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/user/updateInfo")
    public ResponseEntity<User> postMethodName(@RequestBody EditUserInfoRequest editUserInfoRequest) {
        Optional<User> userOpt = userService.updateUserInfo(editUserInfoRequest);
        
        if (userOpt.isPresent()) {
        return ResponseEntity.ok(userOpt.get()); 
        } 
        else {
            return ResponseEntity.status(401).build();
        }
    }

    @PostMapping("/user/updatePassword")
    public ResponseEntity<?> updatePassword(@RequestBody PasswordChangeRequestDTO passwordChangeRequestDTO) {
        Optional<User> userOpt = userService.updatePassword(passwordChangeRequestDTO);
        
        if (userOpt.isPresent()) {
        return ResponseEntity.ok(userOpt.get()); 
        } 
        else {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Incorrect current password.");
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }
    }
    

}
