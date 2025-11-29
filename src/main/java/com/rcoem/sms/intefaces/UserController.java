package com.rcoem.sms.intefaces;

import com.rcoem.sms.application.dto.UserDetails;
import com.rcoem.sms.application.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    UserService userService;

    // ======================
    // REGISTER USER
    // ======================
    @PostMapping
    public ResponseEntity<UserDetails> addUser(@RequestBody UserDetails userDetails) {

        try {
            UserDetails createdUser = userService.registerUser(userDetails);
            return ResponseEntity.ok(createdUser);   // <-- return FULL user object
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    UserDetails.builder()
                            .email("ERROR: " + e.getMessage())
                            .build()
            );
        }
    }

    // ======================
    // LOGIN USER
    // ======================
    @PostMapping("/sign-in")
    public ResponseEntity<?> signInUser(@RequestBody UserDetails userDetails) {

        try {
            UserDetails loggedUser =
                    userService.signInUser(userDetails.getEmail(), userDetails.getPassword());

            return ResponseEntity.ok(loggedUser);

        } catch (RuntimeException ex) {

            if (ex.getMessage().equalsIgnoreCase("User Not found")) {
                return ResponseEntity.status(404).body("USER_NOT_FOUND");
            }
            if (ex.getMessage().equalsIgnoreCase("invalid credentials")) {
                return ResponseEntity.status(400).body("INVALID_PASSWORD");
            }

            return ResponseEntity.status(500).body("SERVER_ERROR: " + ex.getMessage());
        }
    }
}
